package com.springboot.template.repository;

import org.apache.curator.framework.CuratorFramework;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnBean(CuratorFramework.class)
public class ZookeeperHealthIndicator implements HealthIndicator {

  private final CuratorFramework client;

  public ZookeeperHealthIndicator(CuratorFramework client) {
    this.client = client;
  }

  @Override
  public Health health() {
    if (client == null) {
      return Health.up().withDetail("zookeeper", "disabled").build();
    }
    boolean connected = client.getZookeeperClient().isConnected();
    if (connected) {
      return Health.up().withDetail("zookeeper", "connected").build();
    }
    return Health.down().withDetail("zookeeper", "disconnected").build();
  }
}
