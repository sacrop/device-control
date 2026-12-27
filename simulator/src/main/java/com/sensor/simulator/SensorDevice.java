package com.sensor.simulator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SensorDevice {
  private final Random rnd=new Random();
  private double pulseRate =75; //starting heart rate
  private double temperature=36.6;
  private double spo2=98;
  private int battery=60+rnd.nextInt(40);
  private final String siteId;
  private final String employeeId;
  private final String deviceId;

  private static final int SAMPLES_PER_BATCH=5;

  private SensorDevice(Builder builder) {
    this.siteId = builder.siteId;
    this.employeeId = builder.employeeId;
    this.deviceId = builder.deviceId;
  }

  public void step(){
    pulseRate += (80 - pulseRate) * 0.05 + rnd.nextGaussian() * 1.5;
    temperature+= (36.7-temperature) * 0.01 + rnd.nextGaussian() * 0.02;
    spo2+= (98 -spo2) * 0.05 + rnd.nextGaussian() * 0.2;

    pulseRate = Math.max(40,Math.min(210, pulseRate));
    spo2=Math.min(100,spo2);
  }

  public double getPulseRate(){
    return pulseRate;
  }


  public SensorBatch nextBatch(){
    List<SensorReading> sensorReadings=new ArrayList<>();
    long now=System.currentTimeMillis();
    for(int i=0;i<SAMPLES_PER_BATCH;i++){
      step();
      sensorReadings.add(
              new SensorReading.Builder()
                      .setTimeStamp(now-(SAMPLES_PER_BATCH -1-i)* 1000L)
                      .setPulse(Math.round(pulseRate))
                      .setBodyTemperature(Math.round((temperature*100)/100.0))
                      .setSpo2(Math.round(spo2))
                      .build()
      );
    }
    if(rnd.nextInt(20) ==0 && battery>1)battery--;

    return new SensorBatch.Builder()
                .setDeviceId(deviceId)
                .setEmployeeId(employeeId)
                .setSiteId(siteId)
                .setBattery(battery)
                .setSensorReadings(sensorReadings)
                .build();
  }

  public static class Builder{
    private final Random rnd=new Random();
    private final double pulseRate =75; //starting heart rate
    private final double temperature=36.6;
    private final double spo2=98;
    private final int battery=60+rnd.nextInt(40);
    private  String siteId;
    private  String employeeId;
    private  String deviceId;

    public Builder setSiteId(String siteId){
      this.siteId=siteId;
      return this;
    }

    public Builder setEmployeeId(String employeeId){
      this.employeeId=employeeId;
      return  this;
    }

    public Builder setDeviceId(String deviceId){
      this.deviceId=deviceId;
      return this;
    }

    public SensorDevice build(){
      return new SensorDevice(this);
    }

  }
}
