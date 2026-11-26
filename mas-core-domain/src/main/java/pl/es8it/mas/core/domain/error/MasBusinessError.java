package pl.es8it.mas.core.domain.error;

public enum MasBusinessError implements MasError {

    INVALID_DATA("MASERR-0001B", "Invalid data"),
    BUSINESS_RULE_VIOLATION("MASERR-0002B", "Business rule violation");

    private final String errorCode;
    private final String defaultErrorMessage;

    MasBusinessError(String errorCode, String defaultErrorMessage) {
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
