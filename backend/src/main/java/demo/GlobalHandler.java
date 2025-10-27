package demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandler {
  private final KiteService kite;
  public GlobalHandler(KiteService kite) { this.kite = kite; }

  @ExceptionHandler(UnauthorizedException.class)
  public ResponseEntity<Map<String,Object>> handleUnauthorized(UnauthorizedException ex) {
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
        .body(Map.of(
            "error", ex.getMessage(),
            "relink", true,
            "loginUrl", kite.buildLoginUrl()
        ));
  }
}
