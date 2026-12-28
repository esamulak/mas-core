package pl.es8it.mas.core.domain.error;

public enum MasBusinessError implements MasError {

    DUPLICATED_DATA_ERROR("MASERR-0001B", "Duplicated data error"),
    DATA_DOES_NOT_EXIST_ERROR("MASERR-0002B", "Data does not exist error");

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
