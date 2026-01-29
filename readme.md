# Spring Boot SQS Messaging con AWS SDK v2

Este proyecto implementa un sistema de mensajería asíncrona robusto utilizando **Amazon SQS**. La arquitectura ha sido modernizada para aprovechar las capacidades del **AWS SDK para Java v2**, garantizando un manejo de recursos más eficiente, mejor rendimiento y soporte nativo para operaciones no bloqueantes.

## 🛠 Tecnologías y Versiones Core

* **Java 21**: Aprovechando el alto rendimiento de los *Virtual Threads* y la inmutabilidad de los *Records*.
* **Spring Boot 4.0.2**: El framework de nueva generación para aplicaciones Java.
* **Spring Cloud AWS 4.0.0**: Integración de alto nivel que actúa como puente hacia el ecosistema de AWS.
* **AWS SDK for Java v2 (`software.amazon.awssdk`)**: Evolución crítica sobre la v1, ofreciendo:
    * **Cliente Asíncrono Nativo**: Basado en Netty para un manejo eficiente de I/O.
    * **Arquitectura Modular**: Menor tamaño de jar al importar solo el módulo de SQS.
    * **Configuración Simplificada**: Mejor soporte para perfiles y proveedores de credenciales.
---

## 🏗️ Arquitectura basada en AWS SDK v2

A diferencia de las versiones legadas, el **AWS SDK v2** incluido en este proyecto permite una comunicación reactiva y eficiente con los servicios de Amazon.



### Puntos clave:
1.  **SqsAsyncClient**: Un cliente no bloqueante que gestiona el polling de mensajes.
2.  **SqsTemplate**: El wrapper de Spring que simplifica el envío de objetos complejos y la gestión de cabeceras.

---

## 🚀 Configuración de AWS

El SDK v2 busca automáticamente la configuración en el `application.properties`. Se recomienda definir la región de forma estática para optimizar el tiempo de arranque:

```properties
# Propiedades de Spring Cloud AWS para SDK v2
spring.cloud.aws.region.static=us-east-1
spring.cloud.aws.credentials.access-key=${AWS_ACCESS_KEY}
spring.cloud.aws.credentials.secret-key=${AWS_SECRET_KEY}

# Configuración de la Aplicación
queue.name=mi-cola-produccion