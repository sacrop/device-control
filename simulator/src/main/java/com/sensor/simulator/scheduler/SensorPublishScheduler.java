package com.sensor.simulator.scheduler;

import com.sensor.simulator.SensorDevice;
import com.sensor.simulator.service.SensorPublisherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
public class SensorPublishScheduler {

  private static final Logger logger= LoggerFactory.getLogger(SensorPublishScheduler.class);

  private final SensorPublisherService sensorPublisherService;
  private final List<SensorDevice> sensorDeviceList=new ArrayList<>();

  public SensorPublishScheduler(
          SensorPublisherService sensorPublisherService,
          @Value("${simulator.sites}") int sites,
          @Value("${simulator.devices-per-site}") int perSite)
  {
      this.sensorPublisherService=sensorPublisherService;
      for(int s=1;s<=sites;s++){
        for(int e=1;e<=perSite;e++){
          sensorDeviceList.add(new SensorDevice.Builder()
                  .setSiteId("site-"+s)
                  .setEmployeeId(String.format("emp-%d-%03d",s,e))
                  .setDeviceId(String.format("dev-%d-%03d",s,e))
                  .build()
          );
        }
      }
  }

  @Scheduled(initialDelay = 3000,fixedRateString = "${simulator.publish-interval-ms}")
  public void publishAll(){
    for(SensorDevice device: sensorDeviceList){
      try{
        sensorPublisherService.publishBatch(device.nextBatch());
      } catch (Exception e) {
        logger.warn("Publish failed: {}",e.getMessage());
      }
    }
  }

}
