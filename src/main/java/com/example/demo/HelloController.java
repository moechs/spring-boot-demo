package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

  @GetMapping("/")
  public String rootGet() {
    return "OK";
  }

  @RequestMapping(value = "/", method = RequestMethod.HEAD)
  public ResponseEntity<Void> rootHead() {
    return ResponseEntity.ok().build();
  }
}
