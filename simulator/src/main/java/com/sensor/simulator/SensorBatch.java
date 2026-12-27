package com.sensor.simulator;

import java.util.List;

public class SensorBatch {
  private final String deviceId;
  private final String employeeId;
  private final String siteId;
  private final int battery;
  private final List<SensorReading> sensorReadings;

  private SensorBatch(Builder builder){
    this.deviceId=builder.deviceId;
    this.employeeId=builder.employeeId;
    this.siteId=builder.siteId;
    this.battery=builder.battery;
    this.sensorReadings=builder.sensorReadings;
  }

  public String getDeviceId() {
    return deviceId;
  }

  public String getEmployeeId() {
    return employeeId;
  }

  public String getSiteId() {
    return siteId;
  }

  public int getBattery() {
    return battery;
  }

  public List<SensorReading> getSensorReadings() {
    return sensorReadings;
  }

  public static class Builder{
    private String deviceId;
    private String employeeId;
    private String siteId;
    private int battery;
    private List<SensorReading> sensorReadings;

    public Builder setDeviceId(String deviceId){
      this.deviceId=deviceId;
      return this;
    }

    public Builder setEmployeeId(String employeeId){
      this.employeeId=employeeId;
      return this;
    }

    public Builder setSiteId(String siteId){
      this.siteId=siteId;
      return this;
    }

    public Builder setBattery(int battery){
      this.battery=battery;
      return this;
    }

    public Builder setSensorReadings(List<SensorReading> sensorReadings){
      this.sensorReadings=sensorReadings;
      return this;
    }

    public SensorBatch build(){
      return new SensorBatch(this);
    }
  }

  @Override
  public String toString() {
    return "SensorBatch{" +
            "deviceId='" + deviceId + '\'' +
            ", employeeId='" + employeeId + '\'' +
            ", siteId='" + siteId + '\'' +
            ", battery=" + battery +
            ", sensorReadings=" + sensorReadings +
            '}';
  }
}
