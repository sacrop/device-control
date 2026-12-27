package com.sensor.simulator.configuration;

import com.hivemq.client.mqtt.MqttClient;
import com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MqttConfig {

  @Value("${mqtt.broker.host}")
  private String host;

  @Value("${mqtt.broker.port}")
  private int port;

  @Value("${mqtt.client-id}")
  private String clientId;

  private Mqtt5BlockingClient mqtt5BlockingClient;

  @Bean
  public Mqtt5BlockingClient mqttClient(){
    mqtt5BlockingClient= MqttClient.builder()
            .useMqttVersion5()
            .identifier(clientId)
            .serverHost(host)
            .serverPort(port)
            .automaticReconnectWithDefaultConfig()
            .buildBlocking();
    mqtt5BlockingClient.connect();

    return mqtt5BlockingClient;
  }

  @PreDestroy
  public void disconnect(){
    if(mqtt5BlockingClient!=null && mqtt5BlockingClient.getState().isConnected()){
      mqtt5BlockingClient.disconnect();
    }
  }
}
