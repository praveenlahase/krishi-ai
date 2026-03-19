package com.krishiai.api_gateway.filter;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

import com.krishiai.api_gateway.util.JwtUtil;


@Component
public class JwtAuthGlobalFilter implements GlobalFilter, Ordered {

 @Override
 public Mono<Void> filter(ServerWebExchange exchange,
                          org.springframework.cloud.gateway.filter.GatewayFilterChain chain) {

  String path = exchange.getRequest().getURI().getPath();

  // allow auth APIs
  if(path.contains("/auth")) {
   return chain.filter(exchange);
  }

  String auth =
   exchange.getRequest()
           .getHeaders()
           .getFirst("Authorization");

  if(auth == null || !auth.startsWith("Bearer ")) {
   exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
   return exchange.getResponse().setComplete();
  }

  String token = auth.substring(7);

  if(!JwtUtil.validateToken(token)) {
   exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
   return exchange.getResponse().setComplete();
  }

  return chain.filter(exchange);
 }

 @Override
 public int getOrder() {
  return -1;
 }
}