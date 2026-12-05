package pl.es8it.mas.core.infrastructure.web.rest.error;

import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;
import pl.es8it.mas.core.infrastructure.exception.MasTechnicalException;

public final class MasServiceTimeoutException extends MasTechnicalException {

    private static final MasTechnicalError ERROR = MasTechnicalError.SERVICE_TIMEOUT_ERROR;

    public MasServiceTimeoutException() {
        super(ERROR);
    }

    public MasServiceTimeoutException(String errorMessage) {
        super(ERROR, errorMessage);
    }
}
