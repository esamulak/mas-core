package pl.es8it.mas.core.infrastructure.error;

import pl.es8it.mas.core.domain.error.MasError;

public enum MasTechnicalError implements MasError {

    INTERNAL_SERVER_ERROR("MASERR-0001T", "Internal server error"),
    SERVICE_NOT_FOUND("MASERR-0002T", "Service not found"),
    SERVICE_TIMEOUT("MASERR-0003T", "Service timeout");

    private final String errorCode;
    private final String defaultErrorMessage;

    MasTechnicalError(String errorCode, String defaultErrorMessage) {
        this.errorCode = errorCode;
        this.defaultErrorMessage = defaultErrorMessage;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getDefaultErrorMessage() {
        return defaultErrorMessage;
    }
}
