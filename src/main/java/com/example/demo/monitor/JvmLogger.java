package com.example.demo.monitor;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class JvmLogger {
  private static final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
  private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
  private static int count = 1;

  public static void startLogging() {
    logJvmInfo(); // 启动时立即输出一次
    scheduler.scheduleAtFixedRate(JvmLogger::logJvmInfo, 1, 1, TimeUnit.MINUTES);
  }

  private static void logJvmInfo() {
    MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
    MemoryUsage heap = memoryBean.getHeapMemoryUsage();
    MemoryUsage nonHeap = memoryBean.getNonHeapMemoryUsage();

    String timestamp = LocalDateTime.now().format(formatter);
    String info = String.format(
      "%s [INFO] 第%d次统计JVM信息：Heap=%dMB Used, %dMB Max | NonHeap=%dMB Used, %dMB Max",
      timestamp,
      count++,
      heap.getUsed() / 1024 / 1024,
      heap.getMax() / 1024 / 1024,
      nonHeap.getUsed() / 1024 / 1024,
      nonHeap.getMax() / 1024 / 1024
    );

    System.out.println(info);
  }
}
