package com.damcloid.kafkasubscriber.consumer;

import com.damcloid.kafkasubscriber.model.Employee;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @KafkaListener(
            topics = "${app.kafka.topic.employee-events}",
            groupId = "${spring.kafka.consumer.group-id}"
    )

    public void consume(Employee employee) {

        System.out.println("================================");
        System.out.println("Employee event received!");
        System.out.println("ID         : " + employee.getId());
        System.out.println("Name       : " + employee.getName());
        System.out.println("Department : " + employee.getDepartment());
        System.out.println("================================");
    }
}