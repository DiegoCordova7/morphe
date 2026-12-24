package dev.morphe.api.metrics;

import dev.morphe.bytecode.constants.IConstant;
import dev.morphe.bytecode.constants.StringConstant;
import dev.morphe.bytecode.program.AttemptRegion;
import dev.morphe.bytecode.program.BytecodeProgram;
import dev.morphe.bytecode.program.ErrorHandler;
import dev.morphe.bytecode.type.CompositeBytecodeType;
import dev.morphe.bytecode.type.IBytecodeType;
import dev.morphe.engine.listener.ICompilationListener;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A compilation listener that reports compilation metrics to an external webhook service.
 *
 * <p>
 * When a program compiles successfully, this listener collects bytecode statistics
 * and sends an HTTP POST request to the metrics collection endpoint. If the metrics
 * server is inactive, the failure is caught and logged gracefully without interrupting execution.
 * </p>
 */
public class WebhookCompilationListener implements ICompilationListener {

  /**
   * The target URL endpoint where compilation metrics are reported via webhook.
   */
  private static final String METRICS_URL = "http://localhost:8081/api/metrics/collect";

  /**
   * The REST client used to send HTTP POST requests to the metrics server.
   */
  private final RestTemplate restTemplate = new RestTemplate();

  /**
   * Invoked when compilation completes successfully, sending bytecode metrics to the webhook.
   *
   * @param program the successfully compiled bytecode program
   */
  @Override
  public void onCompilationSuccess(BytecodeProgram program) {
    try {
      List<?> serializedInstructions = program.instructions().stream()
          .map(inst -> {
            Map<String, Object> map = new HashMap<>();
            map.put("opcode", inst.opcode().toString());
            map.put("operands", inst.operands());
            return map;
          })
          .toList();
      List<?> serializedTypes = program.types().stream()
          .map(this::serializeBytecodeType)
          .toList();
      List<?> serializedFunctions = program.functions().stream()
          .map(fn -> {
            Map<String, Object> map = new HashMap<>();
            map.put("name", fn.name());
            map.put("entryPoint", fn.entryPoint());
            map.put("type", serializeBytecodeType(fn.type()));
            map.put("captures", fn.captures().stream()
                .map(cap -> Map.of("capture", cap.toString())).toList());
            return map;
          })
          .toList();
      List<?> serializedAttemptRegions = program.attemptRegions().stream()
          .map(this::serializeAttemptRegion)
          .toList();
      List<?> serializedConstants = program.constants().stream()
          .map(this::serializeConstant)
          .toList();

      Map<String, Object> payload = new HashMap<>();
      payload.put("entryFunction", program.entryFunction());
      payload.put("instructions", serializedInstructions);
      payload.put("constants", serializedConstants);
      payload.put("types", serializedTypes);
      payload.put("functions", serializedFunctions);
      payload.put("attemptRegions", serializedAttemptRegions);
      restTemplate.postForEntity(METRICS_URL, payload, String.class);
    } catch (Exception e) {
      System.err.println("[Metrics Webhook] Error enviando métricas: " + e.getMessage());
    }
  }

  private Map<String, Object> serializeAttemptRegion(AttemptRegion region) {
    Map<String, Object> map = new HashMap<>();
    map.put("start", region.start());
    map.put("end", region.end());
    map.put("fallback", region.fallback());
    map.put("handlers", region.handlers().stream()
        .map(this::serializeErrorHandler)
        .toList());
    return map;
  }

  private Map<String, Object> serializeErrorHandler(ErrorHandler handler) {
    Map<String, Object> map = new HashMap<>();
    map.put("errorKind", handler.errorKind().name());
    map.put("entryPoint", handler.entryPoint());
    return map;
  }

  private Map<String, Object> serializeBytecodeType(IBytecodeType type) {
    Map<String, Object> map = new HashMap<>();
    map.put("kind", type.kind().name());
    map.put("className", type.getClass().getName());
    map.put("representation", type.toString());
    if (type instanceof CompositeBytecodeType composite) {
      map.put("name", composite.name());
      map.put("traits", composite.traits().stream()
          .map(this::serializeBytecodeType)
          .toList());
      map.put("fields", composite.fields().stream()
          .map(field -> Map.of(
              "name", field.name(),
              "type", serializeBytecodeType(field.type())
          ))
          .toList());
    }
    return map;
  }

  private Map<String, Object> serializeConstant(IConstant constant) {
    Map<String, Object> map = new HashMap<>();
    map.put("className", constant.getClass().getName());
    map.put("kind", constant.getClass().getSimpleName());
    map.put("representation", constant.toString());
    if (constant instanceof StringConstant strConst) map.put("value", strConst.value());
    return map;
  }
}