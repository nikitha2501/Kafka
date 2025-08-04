package com.nikitha.deliveryBoy.service;


import com.nikitha.deliveryBoy.config.AppConstants;
import jakarta.websocket.server.ServerEndpoint;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private final Logger logger= LoggerFactory.getLogger(KafkaService.class);
    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    public boolean updateLocation(String location){


            this.kafkaTemplate.send(AppConstants.LOCATION_TOPIC_NAME, location);
            this.logger.info("message produced");
            System.out.println("---------------------------------------");

        return true;
    }
}
