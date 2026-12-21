# Apache Kafka – Spring Boot POC

## 1. Project Overview

This project demonstrates Apache Kafka integration using Java 21 and Spring Boot.

The POC consists of two independent Spring Boot applications:

- **Kafka Publisher:** Exposes a REST API to accept employee details and publish employee events to a Kafka topic.
- **Kafka Subscriber:** Consumes employee events from the Kafka topic and displays the received employee details.

## 2. Architecture

```text
Postman
   |
   v
Publisher REST API
   |
   v
KafkaTemplate
   |
   v
Kafka Topic: employee-events
   |
   v
Subscriber (@KafkaListener)
   |
   v
Console Output
```

## 3. Technologies Used

- Java 21
- Spring Boot
- Apache Kafka 4.4.0
- Spring for Apache Kafka
- Maven
- IntelliJ IDEA
- Postman

## 4. Project Structure

```text
kafka_poc/
│
├── Docs/
│   ├── Apache Kafka.docx
│   └── Apache Kafka configurations.docx
│
├── kafkapublisher/
│
├── kafkasubscriber/
│
├── .gitignore
└── README.md
```

## 5. Prerequisites

- Java 21
- Apache Kafka 4.4.0
- Maven
- Postman (for API testing)

## 6. Kafka Setup

Download and extract Apache Kafka.

Start the Kafka broker from the Kafka installation directory:

```bash
bin/windows/kafka-server-start.bat config/server.properties
```

Create the employee-events topic:

```bash
bin/windows/kafka-topics.bat --create --topic employee-events --bootstrap-server localhost:9092 --partitions 2 --replication-factor 1
```

Verify the topic:

```bash
bin/windows/kafka-topics.bat --describe --topic employee-events --bootstrap-server localhost:9092
```

## 7. Running the Applications

### Step 1: Start Kafka

Start the Kafka broker and keep it running.

### Step 2: Start Kafka Subscriber

Run the main Spring Boot application class in the `kafkasubscriber` project.

### Step 3: Start Kafka Publisher

Run the main Spring Boot application class in the `kafkapublisher` project.

### Step 4: Publish an Employee Event

Send the following request using Postman.

**HTTP Method:** POST

**Endpoint:**

```text
http://localhost:8080/api/employees
```

**Request Body:**

```json
{
  "id": 101,
  "name": "Sumit",
  "department": "Engineering"
}
```

### Step 5: Verify Message Consumption

The subscriber console should display the received employee details.

## 8. Kafka Concepts Demonstrated

- Kafka topics
- Partitions
- Producers and consumers
- Consumer groups
- Message keys
- Consumer offsets
- Consumer group rebalancing
- Message distribution across consumers

## 9. Current POC Scope and Limitations

This is a basic local Kafka integration POC.

- Single-broker Kafka setup.
- Replication factor of 1.
- Employee events are processed without database persistence.
- No production security configuration.
- Advanced retry and dead-letter handling are not yet implemented.
- No production monitoring or high-availability setup.

## 10. Future Enhancements

- Retry and Dead Letter Topic (DLT) implementation.
- Database integration using Transactional Outbox.
- Improved error handling and duplicate event prevention.
- Kafka security and authentication.
- Monitoring and consumer lag tracking.
- Production-ready reliability configuration.
