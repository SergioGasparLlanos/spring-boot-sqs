package org.sergiosoft.sqs.controllers;

import org.sergiosoft.sqs.producers.SQSProducer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/sqs")
public class SQSController {

    private final SQSProducer sqsProducer;


    public SQSController(SQSProducer sqsProducer){
        this.sqsProducer = sqsProducer;
    }


    @GetMapping("send")
    public void sendMessage(@RequestParam String message){
        sqsProducer.sendMessage(message);
    }
}
