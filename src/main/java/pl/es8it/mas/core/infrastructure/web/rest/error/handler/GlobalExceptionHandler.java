package pl.es8it.mas.core.infrastructure.web.rest.error.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import pl.es8it.mas.contract.common.dto.ErrorResponseDTO;
import pl.es8it.mas.core.infrastructure.error.MasBusinessError;
import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;
import pl.es8it.mas.core.infrastructure.web.rest.error.InternalServerErrorException;
import pl.es8it.mas.core.infrastructure.web.rest.error.InvalidDataException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasException;
import pl.es8it.mas.core.infrastructure.web.rest.error.ServiceNotFoundException;
import pl.es8it.mas.core.infrastructure.web.rest.error.ServiceTimeoutException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleUnexpectedError(Exception ex) {
        log.error("Unhandled exception", ex);
        return response(HttpStatus.INTERNAL_SERVER_ERROR, MasTechnicalError.INTERNAL_SERVER_ERROR.getErrorCode(), MasTechnicalError.INTERNAL_SERVER_ERROR.getErrorMessage());
    }

    @ExceptionHandler({
            MethodArgumentNotValidException.class,
            HandlerMethodValidationException.class,
            HttpMessageNotReadableException.class
    })
    public ResponseEntity<ErrorResponseDTO> handleValidationError(Exception ex) {
        log.warn("{}: {}", MasBusinessError.INVALID_DATA.getErrorCode(), ex.getMessage());
        return response(HttpStatus.BAD_REQUEST, MasBusinessError.INVALID_DATA.getErrorCode(), MasBusinessError.INVALID_DATA.getErrorMessage());
    }

    @ExceptionHandler({MasException.class, InternalServerErrorException.class})
    public ResponseEntity<ErrorResponseDTO> handleInternalServerError(MasException ex) {
        log.error("{}: {}", ex.getErrorCode(), ex.getErrorMessage(), ex);
        return response(HttpStatus.INTERNAL_SERVER_ERROR, ex.getErrorCode(), ex.getErrorMessage());
    }

    @ExceptionHandler(InvalidDataException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidData(InvalidDataException ex) {
        log.warn("{}: {}", ex.getErrorCode(), ex.getErrorMessage());
        return response(HttpStatus.BAD_REQUEST, ex.getErrorCode(), ex.getErrorMessage());
    }

    @ExceptionHandler(ServiceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleServiceNotFound(ServiceNotFoundException ex) {
        log.error("{}: {}", ex.getErrorCode(), ex.getErrorMessage(), ex);
        return response(HttpStatus.NOT_FOUND, ex.getErrorCode(), ex.getErrorMessage());
    }

    @ExceptionHandler(ServiceTimeoutException.class)
    public ResponseEntity<ErrorResponseDTO> handleServiceTimeout(ServiceTimeoutException ex) {
        log.error("{}: {}", ex.getErrorCode(), ex.getErrorMessage(), ex);
        return response(HttpStatus.GATEWAY_TIMEOUT, ex.getErrorCode(), ex.getErrorMessage());
    }

    private ResponseEntity<ErrorResponseDTO> response(HttpStatus status, String errorCode, String errorMessage) {
        return ResponseEntity.status(status)
                .body(new ErrorResponseDTO(errorCode, errorMessage));
    }
}
