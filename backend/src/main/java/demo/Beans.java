package demo;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Beans {
  @Bean
  public TokenStore tokenStore() { return new TokenStore(); }
}
