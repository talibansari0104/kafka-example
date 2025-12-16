package com.talibansari0104.conjumer;

import com.talibansari0104.conjumer.config.AppConstant;
import com.talibansari0104.conjumer.entity.Order;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

@SpringBootApplication
public class ConjumerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConjumerApplication.class, args);

	}
	@KafkaListener(topics = AppConstant.TOPIC, groupId="group_customer_order")
	public void kafkaSubscriberContent(String order) {
		System.out.print("_____________ Msg fetched From Kafka_________________");
		System.out.println(order);

	}

}
