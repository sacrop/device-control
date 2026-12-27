package com.sensor.simulator;

public class SensorReading {
  private final long timeStamp;
  private final int pulse;
  private final double bodyTemperature;
  private final int spo2;

  private SensorReading(Builder builder){
    this.timeStamp=builder.timeStamp;
    this.pulse=builder.pulse;
    this.bodyTemperature=builder.bodyTemperature;
    this.spo2=builder.spo2;
  }

  public long getTimeStamp() {
    return timeStamp;
  }

  public int getPulse() {
    return pulse;
  }

  public double getBodyTemperature() {
    return bodyTemperature;
  }

  public int getSpo2() {
    return spo2;
  }

  public static class Builder {
    private long timeStamp;
    private int pulse;
    private double bodyTemperature;
    private int spo2;


    public Builder setTimeStamp(long timeStamp){
      this.timeStamp=timeStamp;
      return this;
    }

    public Builder setPulse(long pulse){
      this.pulse=(int) pulse;
      return this;
    }

    public Builder setBodyTemperature(double bodyTemperature){
      this.bodyTemperature=(int) bodyTemperature;
      return this;
    }

    public Builder setSpo2(long spo2){
      this.spo2=(int) spo2;
      return this;
    }

    public SensorReading build(){
      return new SensorReading(this);
    }

  }

  @Override
  public String toString() {
    return "SensorReading{" +
            "timeStamp=" + timeStamp +
            ", pulse=" + pulse +
            ", bodyTemperature=" + bodyTemperature +
            ", spo2=" + spo2 +
            '}';
  }
}
