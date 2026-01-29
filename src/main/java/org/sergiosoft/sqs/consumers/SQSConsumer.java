package org.sergiosoft.sqs.consumers;

import io.awspring.cloud.sqs.annotation.SqsListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.model.Message;

@Component
public class SQSConsumer {

    private static final Logger logger = LoggerFactory.getLogger(SQSConsumer.class);

    @SqsListener(value = "${queue.name}")
    public void receiveWithMetadata(Message message) {
        logger.info("Recibiendo mensaje de la cola");
        logger.info("ID del Mensaje: {}", message.messageId());
        logger.info("Cuerpo: {}", message.body());
    }

}