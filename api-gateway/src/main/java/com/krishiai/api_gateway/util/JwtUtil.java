package com.krishiai.api_gateway.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

public class JwtUtil {

 private static final String SECRET = "krishiai-secret";

 public static boolean validateToken(String token) {
  try {
   Jwts.parser()
    .setSigningKey(SECRET)
    .parseClaimsJws(token);
   return true;
  } catch (Exception e) {
   return false;
  }
 }

 public static Claims getClaims(String token) {
  return Jwts.parser()
   .setSigningKey(SECRET)
   .parseClaimsJws(token)
   .getBody();
 }
}
