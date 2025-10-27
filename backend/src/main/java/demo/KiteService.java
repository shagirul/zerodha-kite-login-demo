package demo;

import com.zerodhatech.kiteconnect.KiteConnect;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class KiteService {
  @Value("${kite.api-key}") private String apiKey;
  private final TokenStore store;

  public KiteService(TokenStore store) { this.store = store; }

  public KiteConnect clientOrThrow() {
    synchronized (store) {
      if (!store.isLinked() || store.isExpired()) {
        throw new UnauthorizedException("KITE_SESSION_EXPIRED");
      }
    }
    KiteConnect kite = new KiteConnect(apiKey);
    kite.setAccessToken(store.getAccessToken());
    kite.setPublicToken(store.getPublicToken());
    kite.setSessionExpiryHook(() -> store.markExpired());
    return kite;
  }

  public String buildLoginUrl() {
    return new KiteConnect(apiKey).getLoginURL();
  }

  public void clearTokens() { store.clear(); }
  public boolean isLinked() { return store.isLinked(); }
  public boolean isExpired() { return store.isExpired(); }
}
