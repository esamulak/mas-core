package pl.es8it.mas.core.infrastructure.web.rest.error;

import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;
import pl.es8it.mas.core.infrastructure.exception.MasTechnicalException;

public final class MasServiceNotFoundException extends MasTechnicalException {

    private static final MasTechnicalError ERROR = MasTechnicalError.SERVICE_NOT_FOUND_ERROR;

    public MasServiceNotFoundException() {
        super(ERROR);
    }

    public MasServiceNotFoundException(String errorMessage) {
        super(ERROR, errorMessage);
    }
}
