package pl.es8it.mas.core.infrastructure.web.rest.error;

import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;
import pl.es8it.mas.core.infrastructure.exception.MasTechnicalException;

public final class MasInvalidDataException extends MasTechnicalException {

    private static final MasTechnicalError ERROR = MasTechnicalError.INVALID_DATA_ERROR;

    public MasInvalidDataException() {
        super(ERROR);
    }

    public MasInvalidDataException(String errorMessage) {
        super(ERROR, errorMessage);
    }
}
