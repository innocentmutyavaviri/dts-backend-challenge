package dts.developer.challenge.config;

import java.util.UUID;
import java.util.function.Supplier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

  @Bean
  public Supplier<UUID> orderSupplierId() {
    return UUID::randomUUID;
  }
}
