package com.springboot.template.config;

import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.CuratorFrameworkFactory;
import org.apache.curator.retry.ExponentialBackoffRetry;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(ZookeeperProperties.class)
public class ZookeeperConfig {

  @Bean
  @ConditionalOnProperty(prefix = "app.zookeeper", name = "enabled", havingValue = "true")
  CuratorFramework curatorFramework(ZookeeperProperties props) {
    CuratorFramework client =
        CuratorFrameworkFactory.builder()
            .connectString(props.connectString())
            .sessionTimeoutMs((int) props.sessionTimeout().toMillis())
            .connectionTimeoutMs((int) props.connectionTimeout().toMillis())
            .retryPolicy(new ExponentialBackoffRetry(200, 5))
            .build();

    client.start();
    return client;
  }
}
