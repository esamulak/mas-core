package pl.es8it.mas.core.infrastructure.web.rest.error;

import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;
import pl.es8it.mas.core.infrastructure.exception.MasTechnicalException;

public final class MasServiceUnavailableException extends MasTechnicalException {

    private static final MasTechnicalError ERROR = MasTechnicalError.SERVICE_UNAVAILABLE_ERROR;

    public MasServiceUnavailableException() {
        super(ERROR);
    }

    public MasServiceUnavailableException(String errorMessage) {
        super(ERROR, errorMessage);
    }
}
