package pl.es8it.mas.core.infrastructure.web.rest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.RestClient;
import pl.es8it.mas.core.domain.exception.MasException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasInternalServerException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasInvalidDataException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasResourceNotFoundException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasServiceTimeoutException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasServiceUnavailableException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasUnprocessableContentException;

import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.http.HttpTimeoutException;

@Configuration
public class RestClientConfiguration {

    @Bean
    public RestClient restClient(RestClient.Builder builder) {
        return builder
                .requestInterceptor((request, body, execution) -> {
                    try {
                        return execution.execute(request, body);
                    } catch (SocketTimeoutException | HttpTimeoutException ex) {
                        throw new MasServiceTimeoutException();
                    } catch (ConnectException | UnknownHostException | NoRouteToHostException ex) {
                        throw new MasServiceUnavailableException();
                    }
                })
                .defaultStatusHandler(HttpStatusCode::isError, (request, response) -> {
                    throw toMasException(response.getStatusCode());
                })
                .build();
    }

    private static MasException toMasException(HttpStatusCode status) {
        return switch (status.value()) {
            case 400 -> new MasInvalidDataException();
            case 404 -> new MasResourceNotFoundException();
            case 422 -> new MasUnprocessableContentException();
            case 503 -> new MasServiceUnavailableException();
            case 408, 504 -> new MasServiceTimeoutException();
            default -> new MasInternalServerException();
        };
    }
}
