package demo;

import java.time.Instant;

public class TokenStore {
  private String userId;
  private String accessToken;
  private String publicToken;
  private Instant issuedAt;
  private boolean expired;

  public synchronized void save(String userId, String access, String pub) {
    this.userId = userId;
    this.accessToken = access;
    this.publicToken = pub;
    this.issuedAt = Instant.now();
    this.expired = false;
  }

  public synchronized void clear() {
    this.userId = null;
    this.accessToken = null;
    this.publicToken = null;
    this.issuedAt = null;
    this.expired = false;
  }

  public synchronized void markExpired() { this.expired = true; }

  public synchronized boolean isLinked() { return accessToken != null && !accessToken.isBlank(); }
  public synchronized boolean isExpired() { return expired; }
  public synchronized String getAccessToken() { return accessToken; }
  public synchronized String getPublicToken() { return publicToken; }
  public synchronized String getUserId() { return userId; }
  public synchronized Instant getIssuedAt() { return issuedAt; }
}
