package pl.es8it.mas.core.domain.exception;

import pl.es8it.mas.core.domain.error.MasBusinessError;

public class MasBusinessRuleViolationException extends MasException {

    private static final MasBusinessError ERROR = MasBusinessError.BUSINESS_RULE_VIOLATION;

    public MasBusinessRuleViolationException() {
        super(ERROR);
    }

    public MasBusinessRuleViolationException(String errorMessage) {
        super(ERROR.getErrorCode(), errorMessage);
    }
}
