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
import org.springframework.web.servlet.resource.NoResourceFoundException;
import pl.es8it.mas.contract.core.dto.ErrorResponseDTO;
import pl.es8it.mas.core.domain.exception.MasBusinessException;
import pl.es8it.mas.core.domain.exception.MasException;
import pl.es8it.mas.core.infrastructure.error.MasTechnicalError;
import pl.es8it.mas.core.infrastructure.exception.MasTechnicalException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasInvalidDataException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasResourceNotFoundException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasServiceNotFoundException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasServiceTimeoutException;
import pl.es8it.mas.core.infrastructure.web.rest.error.MasUnprocessableContentException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleUnexpectedError(Exception ex) {
        log.error("Unhandled exception", ex);
        return response(HttpStatus.INTERNAL_SERVER_ERROR, MasTechnicalError.INTERNAL_SERVER_ERROR.getErrorCode(), MasTechnicalError.INTERNAL_SERVER_ERROR.getDefaultErrorMessage());
    }

    @ExceptionHandler({
            MethodArgumentNotValidException.class,
            HandlerMethodValidationException.class,
            HttpMessageNotReadableException.class
    })
    public ResponseEntity<ErrorResponseDTO> handleValidationError(Exception ex) {
        log.warn("{}: {}", MasTechnicalError.INVALID_DATA_ERROR.getErrorCode(), ex.getMessage());
        return response(HttpStatus.BAD_REQUEST, MasTechnicalError.INVALID_DATA_ERROR.getErrorCode(), MasTechnicalError.INVALID_DATA_ERROR.getDefaultErrorMessage());
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNoResourceFound(NoResourceFoundException ex) {
        return clientError(HttpStatus.NOT_FOUND, new MasResourceNotFoundException(ex.getMessage()));
    }

    @ExceptionHandler(MasException.class)
    public ResponseEntity<ErrorResponseDTO> handleInternalServerError(MasException ex) {
        return serverError(HttpStatus.INTERNAL_SERVER_ERROR, ex);
    }

    @ExceptionHandler(MasBusinessException.class)
    public ResponseEntity<ErrorResponseDTO> handleBusinessError(MasBusinessException ex) {
        return clientError(HttpStatus.UNPROCESSABLE_CONTENT, ex);
    }

    @ExceptionHandler(MasTechnicalException.class)
    public ResponseEntity<ErrorResponseDTO> handleTechnicalError(MasTechnicalException ex) {
        return serverError(HttpStatus.INTERNAL_SERVER_ERROR, ex);
    }

    @ExceptionHandler(MasInvalidDataException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidData(MasInvalidDataException ex) {
        return clientError(HttpStatus.BAD_REQUEST, ex);
    }

    @ExceptionHandler(MasUnprocessableContentException.class)
    public ResponseEntity<ErrorResponseDTO> handleUnprocessableContent(MasUnprocessableContentException ex) {
        return clientError(HttpStatus.UNPROCESSABLE_CONTENT, ex);
    }

    @ExceptionHandler(MasServiceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleServiceNotFound(MasServiceNotFoundException ex) {
        return serverError(HttpStatus.SERVICE_UNAVAILABLE, ex);
    }

    @ExceptionHandler(MasServiceTimeoutException.class)
    public ResponseEntity<ErrorResponseDTO> handleServiceTimeout(MasServiceTimeoutException ex) {
        return serverError(HttpStatus.GATEWAY_TIMEOUT, ex);
    }

    private ResponseEntity<ErrorResponseDTO> clientError(HttpStatus status, MasException ex) {
        log.warn("{}: {}", ex.getErrorCode(), ex.getErrorMessage());
        return response(status, ex.getErrorCode(), ex.getErrorMessage());
    }

    private ResponseEntity<ErrorResponseDTO> serverError(HttpStatus status, MasException ex) {
        log.error("{}: {}", ex.getErrorCode(), ex.getErrorMessage(), ex);
        return response(status, ex.getErrorCode(), ex.getErrorMessage());
    }

    private ResponseEntity<ErrorResponseDTO> response(HttpStatus status, String errorCode, String errorMessage) {
        return ResponseEntity.status(status)
                .body(new ErrorResponseDTO(errorCode, errorMessage));
    }
}
