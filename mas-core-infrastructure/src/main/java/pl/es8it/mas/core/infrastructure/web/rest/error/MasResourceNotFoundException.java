package pl.es8it.mas.core.infrastructure.web.rest.error;

import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;
import pl.es8it.mas.core.infrastructure.exception.MasTechnicalException;

public final class MasResourceNotFoundException extends MasTechnicalException {

    private static final MasTechnicalError ERROR = MasTechnicalError.RESOURCE_NOT_FOUND_ERROR;

    public MasResourceNotFoundException() {
        super(ERROR);
    }

    public MasResourceNotFoundException(String errorMessage) {
        super(ERROR, errorMessage);
    }
}
