package pl.es8it.mas.core.domain.exception;

import pl.es8it.mas.core.domain.error.MasBusinessError;

public abstract class MasBusinessException extends MasException {

    protected MasBusinessException(MasBusinessError error) {
        super(error);
    }

    protected MasBusinessException(MasBusinessError error, String errorMessage) {
        super(error.getErrorCode(), errorMessage);
    }
}
