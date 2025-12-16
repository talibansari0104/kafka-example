package com.talibansari0104.producer.service;

import com.talibansari0104.producer.constant.AppConstant;
import com.talibansari0104.producer.entity.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class OrderService {

    private  final KafkaTemplate<String, Order> kafkaTemplate;

    public String addMessage(Order order){
        kafkaTemplate.send(AppConstant.TOPIC, order);
        return "message is added to kafka broker";
    }
}
