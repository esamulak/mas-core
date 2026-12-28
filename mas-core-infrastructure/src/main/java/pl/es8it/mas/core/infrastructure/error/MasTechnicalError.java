package pl.es8it.mas.core.infrastructure.error;

import pl.es8it.mas.core.domain.error.MasError;

public enum MasTechnicalError implements MasError {

    INTERNAL_SERVER_ERROR("MASERR-0001T", "Internal server error"),
    SERVICE_UNAVAILABLE_ERROR("MASERR-0002T", "Service unavailable"),
    SERVICE_TIMEOUT_ERROR("MASERR-0003T", "Service timeout"),
    INVALID_DATA_ERROR("MASERR-0004T", "Invalid data"),
    UNPROCESSABLE_CONTENT_ERROR("MASERR-0005T", "Unprocessable content"),
    RESOURCE_NOT_FOUND_ERROR("MASERR-0006T", "Resource not found");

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
