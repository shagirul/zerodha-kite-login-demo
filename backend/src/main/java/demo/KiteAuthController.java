package demo;

import com.zerodhatech.kiteconnect.KiteConnect;
import com.zerodhatech.kiteconnect.kitehttp.exceptions.KiteException;
import com.zerodhatech.models.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping
public class KiteAuthController {
  @Value("${kite.api-key}") private String apiKey;
  @Value("${kite.api-secret}") private String apiSecret;
  @Value("${kite.redirect-url}") private String redirectUrl;

  private final TokenStore tokenStore;
  private final KiteService kiteSvc;

  public KiteAuthController(TokenStore tokenStore, KiteService kiteSvc) {
    this.tokenStore = tokenStore; this.kiteSvc = kiteSvc;
  }

  @GetMapping("/")
  public String home() {
    return "<html><body><h3>Kite Login Demo</h3>"
        + "<p><a href='/kite/login'>Login with Kite</a></p>"
        + "<p>Callback: <code>" + redirectUrl + "</code></p>"
        + "</body></html>";
  }

  @GetMapping("/kite/login")
  public ResponseEntity<Void> login() {
    String loginUrl = kiteSvc.buildLoginUrl();
    return ResponseEntity.status(302).header("Location", loginUrl).build();
  }

  @GetMapping("/kite/callback")
  public ResponseEntity<String> callback(@RequestParam(required=false) String request_token,
                                         @RequestParam(required=false) String status) {
    if (request_token == null || (status != null && !"success".equalsIgnoreCase(status))) {
      return ResponseEntity.badRequest().body("Login failed or cancelled.");
    }
    try {
      KiteConnect kite = new KiteConnect(apiKey);
      User user = kite.generateSession(request_token, apiSecret);
      tokenStore.save(user.userId, user.accessToken, user.publicToken);

      return ResponseEntity.ok("""
        <html><body>
        <h3>Kite linked!</h3>
        <p>User: %s (%s)</p>
        <p>Token stored on server. You can close this tab and return to the app.</p>
        </body></html>
      """.formatted(user.userName, user.userId));
    } catch (Exception | KiteException e) {
      return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
    }
  }

  @PostMapping("/kite/logout")
  public Map<String,Object> logout() {
    kiteSvc.clearTokens();
    return Map.of("ok", true, "message", "Logged out from app (token cleared).");
  }

  @GetMapping("/api/session")
  public Map<String,Object> session() {
    return Map.of(
        "linked", tokenStore.isLinked(),
        "expired", tokenStore.isExpired(),
        "loginUrl", kiteSvc.buildLoginUrl(),
        "redirectUrl", redirectUrl
    );
  }

  @GetMapping("/api/protected")
  public Map<String,Object> protectedPing() {
    kiteSvc.clientOrThrow();
    return Map.of("ok", true, "message", "Protected call succeeded. Token is present.");
  }
}
