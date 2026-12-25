package com.kolli.resilient.exception;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler{
 @ExceptionHandler(Exception.class)
 public ResponseEntity<Map<String,Object>> handle(Exception ex){
  Map<String,Object> m=new LinkedHashMap<String,Object>();
  m.put("status",502); m.put("error","Bad Gateway"); m.put("message","Downstream service error");
  return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(m); }
}
