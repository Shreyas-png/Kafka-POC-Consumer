package com.kafka.consumer.poc.controller;

import com.kafka.consumer.poc.model.MessageModel;
import com.kafka.consumer.poc.service.KafkaConsumer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/consumer")
@RestController
public class MessageController {

    final private KafkaConsumer kafkaConsumer;

    public MessageController(KafkaConsumer kafkaConsumer){
        this.kafkaConsumer = kafkaConsumer;
    }

    @GetMapping("/all-messages")
    public ResponseEntity<List<MessageModel>> getAllMessages(){
        List<MessageModel> allMessages = kafkaConsumer.getAllMessages();
        return ResponseEntity.ok(allMessages);
    }

}
