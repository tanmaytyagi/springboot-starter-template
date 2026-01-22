package com.springboot.template.config;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.zookeeper")
public record ZookeeperProperties(
    boolean enabled,
    String connectString,
    Duration sessionTimeout,
    Duration connectionTimeout,
    String basePath,
    String configPath) {}
