package org.acme;

import jakarta.annotation.Priority;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.ws.rs.ext.Provider;
import org.slf4j.MDC;

import java.io.IOException;
import java.util.UUID;

@Provider
@Priority(1500)
@WebFilter(urlPatterns = {"/*"})
public class TransactionIdFilter implements Filter {

  private final String transactionId = "TransactionId";

  @Override
  public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws ServletException, IOException {
    try {
      MDC.put(transactionId, UUID.randomUUID().toString());
      filterChain.doFilter(servletRequest, servletResponse);
    } finally {
      MDC.remove(transactionId);
    }

  }
}
