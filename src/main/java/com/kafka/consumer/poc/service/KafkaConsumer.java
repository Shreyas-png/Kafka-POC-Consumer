package com.kafka.consumer.poc.service;

import com.kafka.consumer.poc.model.MessageModel;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class KafkaConsumer {

    private List<MessageModel> allMessages = new ArrayList<>();

    @KafkaListener(topics = "message", groupId = "demo-group")
    public void messageConsumer(MessageModel message){
        System.out.println(message.getId() + " " + message.getMessageContent() + " " + message.getSender());
        allMessages.add(message);
    }

    public List<MessageModel> getAllMessages(){
        return allMessages;
    }

}
