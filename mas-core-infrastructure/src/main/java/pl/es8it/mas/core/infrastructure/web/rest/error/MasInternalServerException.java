package pl.es8it.mas.core.infrastructure.web.rest.error;

import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;
import pl.es8it.mas.core.infrastructure.exception.MasTechnicalException;

public final class MasInternalServerException extends MasTechnicalException {

    private static final MasTechnicalError ERROR = MasTechnicalError.INTERNAL_SERVER_ERROR;

    public MasInternalServerException() {
        super(ERROR);
    }

    public MasInternalServerException(String errorMessage) {
        super(ERROR, errorMessage);
    }
}
