package edu.sst.filmfestivalsubmissionportal.exception;
import org.springframework.dao.DataIntegrityViolationException; import org.springframework.http.*; import org.springframework.http.converter.HttpMessageNotReadableException; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class) public ResponseEntity<Map<String,String>> notFound(ResourceNotFoundException e){return response(HttpStatus.NOT_FOUND,e.getMessage());}
 @ExceptionHandler(DuplicateEmailException.class) public ResponseEntity<Map<String,String>> conflict(DuplicateEmailException e){return response(HttpStatus.CONFLICT,e.getMessage());}
 @ExceptionHandler({MethodArgumentNotValidException.class, HttpMessageNotReadableException.class, IllegalArgumentException.class}) public ResponseEntity<Map<String,String>> badRequest(Exception e){String msg=e instanceof MethodArgumentNotValidException m?m.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).findFirst().orElse("Invalid input"):"Invalid input: "+Optional.ofNullable(e.getMessage()).orElse("request body"); return response(HttpStatus.BAD_REQUEST,msg);}
 @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<Map<String,String>> integrity(DataIntegrityViolationException e){return response(HttpStatus.CONFLICT,"A record conflicts with an existing database value (for example, duplicate email).");}
 private ResponseEntity<Map<String,String>> response(HttpStatus s,String m){return ResponseEntity.status(s).body(Map.of("status",s.getReasonPhrase(),"message",m));}
}
