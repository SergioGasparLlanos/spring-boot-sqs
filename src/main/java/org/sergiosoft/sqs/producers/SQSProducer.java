package org.sergiosoft.sqs.producers;

import io.awspring.cloud.sqs.operations.SqsTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SQSProducer {

    private static final Logger logger = LoggerFactory.getLogger(SQSProducer.class);
    private final SqsTemplate sqsTemplate;
    @Value("${queue.name}")
    private String queueName;


    public SQSProducer(SqsTemplate sqsTemplate){
        this.sqsTemplate = sqsTemplate;
    }


    public void sendMessage(String messageToSend) {
        logger.info("Enviando mensaje a la cola {}: {}", queueName, messageToSend);
        sqsTemplate.send(queueName, messageToSend);
        logger.info("Mensaje enviado");
    }

    /**
     * Ejemplo de uso de la API fluida (opcional)
     * Permite añadir cabeceras o configurar retardos fácilmente.
     */
    public void sendMessageWithHeader(String messageToSend, String correlationId) {
        sqsTemplate.send(to -> to
                .queue(queueName)
                .payload(messageToSend)
                .header("correlationId", correlationId)
                .delaySeconds(5) // El mensaje aparecerá en 5 segundos
        );
    }
}