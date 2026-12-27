package com.sensor.simulator.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient;
import com.sensor.simulator.SensorBatch;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SensorPublisherService {

  private final Mqtt5BlockingClient mqtt5BlockingClient;
  private final ObjectMapper objectMapper;


  public SensorPublisherService(Mqtt5BlockingClient mqtt5BlockingClient, ObjectMapper objectMapper) {
    this.mqtt5BlockingClient = mqtt5BlockingClient;
    this.objectMapper = objectMapper;
  }

  @Value("${mqtt.topic}")
  private String topic;

  public void publishBatch(SensorBatch sensorBatch){
      mqtt5BlockingClient.publishWith()
              .topic(topic)
              .qos(MqttQos.AT_LEAST_ONCE)
              .payload(serializeJsonPayload(sensorBatch))
              .send();

  }

  public byte[] serializeJsonPayload(SensorBatch sensorBatch){
    try{
      return objectMapper.writeValueAsBytes(sensorBatch);
    }
    catch (JsonProcessingException e) {
      throw new IllegalStateException("failed to serialize the sensorBatch",e);
    }

  }
}
