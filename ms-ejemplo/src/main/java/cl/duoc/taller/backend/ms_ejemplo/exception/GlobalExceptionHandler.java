package cl.duoc.taller.backend.ms_ejemplo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ApiError> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
		
		ApiError err = new ApiError("Petición inválida", 400, "Parámetro inválido" + ex.getName(), null);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}
	
	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<ApiError> handleMissingParam(MissingServletRequestParameterException ex) {
		
		ApiError err = new ApiError("Petición inválida", 400, "Falta el parámetro " + ex.getParameterName(), null);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
	}
	
	@ExceptionHandler( {ConstraintViolationException.class, MethodArgumentNotValidException.class, IllegalArgumentException.class})
	public ResponseEntity<ApiError> handleValidation(Exception ex) {
		
		ApiError err = new ApiError("Validación fallida", 422, ex.getMessage(), null);
		return ResponseEntity.status(422).body(err);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGeneric(Exception ex) {
		
		ApiError err = new ApiError("Validación fallida", 500, "Ocurrió un error inesperado", null);
		return ResponseEntity.status(500).body(err);
	}

}
