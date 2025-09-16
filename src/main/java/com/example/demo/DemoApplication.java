package com.example.demo;

import com.example.demo.monitor.JvmLogger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {
  public static void main(String[] args) {
    SpringApplication.run(DemoApplication.class, args);
    JvmLogger.startLogging(); // 启动后开始 JVM 日志记录
  }
}
