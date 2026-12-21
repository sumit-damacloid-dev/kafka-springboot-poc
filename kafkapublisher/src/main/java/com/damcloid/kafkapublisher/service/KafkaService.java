package com.damcloid.kafkapublisher.service;

import com.damcloid.kafkapublisher.model.Employee;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private final KafkaTemplate<Long, Employee> kafkaTemplate;

    @Value("${app.kafka.topic.employee-events}")
    private String employeeTopic;

    public KafkaService(KafkaTemplate<Long, Employee> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishEmployee(Employee employee) {
        kafkaTemplate.send(employeeTopic, employee.getId(), employee);
    }
}