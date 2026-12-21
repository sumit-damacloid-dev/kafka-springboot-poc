package com.damcloid.kafkapublisher.controller;

import com.damcloid.kafkapublisher.model.Employee;
import com.damcloid.kafkapublisher.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
public class KafkaController {

    private final KafkaService kafkaService;

    public KafkaController(KafkaService kafkaService) {
        this.kafkaService = kafkaService;
    }

    @PostMapping
    public String publishEmployee(@RequestBody Employee employee) {

        kafkaService.publishEmployee(employee);

        return "Employee published to Kafka successfully";
    }
}