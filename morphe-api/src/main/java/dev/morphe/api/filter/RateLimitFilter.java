package dev.morphe.api.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A Servlet filter that provides simple in-memory rate limiting for protected API endpoints.
 *
 * <p>
 * This filter tracks incoming requests per IP address using a sliding window of one minute.
 * If the number of requests exceeds the allowed limit, an HTTP 429 (Too Many Requests) status
 * is returned with a JSON error payload.
 * </p>
 *
 * <p>
 * Note: This in-memory implementation is suitable for single-instance deployments. For scaled or
 * distributed environments, rate limiting should be delegated to an external store such as Redis.
 * </p>
 */
@Component
public class RateLimitFilter extends OncePerRequestFilter {

  /**
   * The maximum number of allowed requests per minute per client IP.
   */
  private static final int MAX_REQUESTS_PER_MINUTE = 10;

  /**
   * The URL path prefix subject to rate limiting protection.
   */
  private static final String PROTECTED_PATH = "/api/morphe";

  /**
   * In-memory thread-safe map tracking recent request timestamps for each client IP address.
   */
  private final ConcurrentHashMap<String, Deque<Long>> requestHistoryByIp = new ConcurrentHashMap<>();

  /**
   * Intercepts incoming HTTP requests to enforce rate limiting on protected paths.
   *
   * @param request the current HTTP request
   * @param response the current HTTP response
   * @param chain the filter chain
   * @throws ServletException if a servlet-specific error occurs during filtering
   * @throws IOException if an I/O error occurs during filtering
   */
  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws ServletException, IOException {
    if (!request.getRequestURI().startsWith(PROTECTED_PATH)) {
      chain.doFilter(request, response);
      return;
    }
    String ip = request.getRemoteAddr();
    if (isRateLimited(ip)) {
      response.setStatus(429);
      response.setContentType("application/json");
      response.getWriter().write("{\"success\":false,\"error\":\"Too many requests, please wait a moment\"}");
      return;
    }
    chain.doFilter(request, response);
  }

  /**
   * Evaluates whether the specified IP address has exceeded the rate limit threshold.
   *
   * @param ip the client IP address
   * @return {@code true} if the rate limit has been exceeded; {@code false} otherwise
   */
  private boolean isRateLimited(String ip) {
    long now = Instant.now().getEpochSecond();
    Deque<Long> timestamps = requestHistoryByIp.computeIfAbsent(ip, k -> new ArrayDeque<>());
    synchronized (timestamps) {
      while (!timestamps.isEmpty() && now - timestamps.peekFirst() > 60) timestamps.pollFirst();
      if (timestamps.size() >= MAX_REQUESTS_PER_MINUTE) return true;
      timestamps.addLast(now);
      return false;
    }
  }
}