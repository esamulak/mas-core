package pl.es8it.mas.core.infrastructure.web.rest.error;

import pl.es8it.mas.core.domain.exception.MasException;
import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;

public class MasServiceNotFoundException extends MasException {

    private static final MasTechnicalError ERROR = MasTechnicalError.SERVICE_NOT_FOUND;

    public MasServiceNotFoundException() {
        super(ERROR);
    }

    public MasServiceNotFoundException(String errorMessage) {
        super(ERROR.getErrorCode(), errorMessage);
    }
}
