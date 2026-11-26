package pl.es8it.mas.core.domain.exception;

import pl.es8it.mas.core.domain.error.MasBusinessError;

public class MasInvalidDataException extends MasException {

    private static final MasBusinessError ERROR = MasBusinessError.INVALID_DATA;

    public MasInvalidDataException() {
        super(ERROR);
    }

    public MasInvalidDataException(String errorMessage) {
        super(ERROR.getErrorCode(), errorMessage);
    }
}
