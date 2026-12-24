package dev.morphe.api;

import dev.morphe.api.metrics.WebhookCompilationListener;
import dev.morphe.engine.Engine;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Main entry point for the Morphe Spring Boot web API application.
 *
 * <p>
 *  Bootstraps the application context, configures beans, and initializes
 *  global integrations such as the compilation metrics webhook listener.
 * </p>
 */
@SpringBootApplication
public class MorpheApiApplication {

  /**
   * Starts the Spring Boot application.
   *
   * @param args command-line arguments passed to the application
   */
  public static void main(String[] args) {
    SpringApplication.run(MorpheApiApplication.class, args);
  }

  /**
   * Registers the webhook compilation listener with the engine upon application startup.
   *
   * @return a command line runner that registers the metrics listener
   */
  @Bean
  public CommandLineRunner registerMetricsListener() {
    return args -> {
      Engine.setCompilationListener(new WebhookCompilationListener());
      System.out.println("[Metrics] Webhook listener connected to the engine.");
    };
  }
}