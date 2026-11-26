package pl.es8it.mas.core.infrastructure.web.rest.error;

import pl.es8it.mas.core.domain.exception.MasException;
import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;

public class MasInternalServerException extends MasException {

    private static final MasTechnicalError ERROR = MasTechnicalError.INTERNAL_SERVER_ERROR;

    public MasInternalServerException() {
        super(ERROR);
    }

    public MasInternalServerException(String errorMessage) {
        super(ERROR.getErrorCode(), errorMessage);
    }
}
