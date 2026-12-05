package pl.es8it.mas.core.infrastructure.web.rest.error;

import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;
import pl.es8it.mas.core.infrastructure.exception.MasTechnicalException;

public final class MasUnprocessableContentException extends MasTechnicalException {

    private static final MasTechnicalError ERROR = MasTechnicalError.UNPROCESSABLE_CONTENT_ERROR;

    public MasUnprocessableContentException() {
        super(ERROR);
    }

    public MasUnprocessableContentException(String errorMessage) {
        super(ERROR, errorMessage);
    }
}
