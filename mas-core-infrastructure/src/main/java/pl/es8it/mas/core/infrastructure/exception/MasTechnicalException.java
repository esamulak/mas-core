package pl.es8it.mas.core.infrastructure.exception;

import pl.es8it.mas.core.domain.exception.MasException;
import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;

public abstract class MasTechnicalException extends MasException {

    protected MasTechnicalException(MasTechnicalError error) {
        super(error);
    }

    protected MasTechnicalException(MasTechnicalError error, String errorMessage) {
        super(error.getErrorCode(), errorMessage);
    }
}
