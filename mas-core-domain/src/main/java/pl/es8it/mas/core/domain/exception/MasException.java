package pl.es8it.mas.core.domain.exception;

import pl.es8it.mas.core.domain.error.MasError;

public abstract class MasException extends RuntimeException {
    private final String errorCode;
    private final String errorMessage;

    protected MasException(MasError error) {
        this(error.getErrorCode(), error.getDefaultErrorMessage());
    }

    protected MasException(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
