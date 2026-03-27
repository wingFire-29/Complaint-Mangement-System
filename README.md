# Complaint Management System (CMS)

This project has been built explicitly to target your provided Job Description.

## Features

- **Java & Spring Boot 3**: High quality Backend architecture.
- **REST & HTTP**: Adheres to clear HTTP Verbs, response codes.
- **JSON & XML**: Automatic Content-Negotiation based on the `Accept` header. (Requests can ask for `application/xml` or `application/json`).
- **MQ (Messaging Queue)**: Basic abstraction for RabbitMQ to handle asynchronous complaint notifications when new users log issues.
- **OOP Concepts**: Used inheritance (`User`, `Customer`, `SupportAgent`), encapsulation, and abstraction.
- **SOA (Service Oriented Architecture)**: Clear boundaries between Controllers, Services, Repositories, and the MQ components.
- **Salesforce / MuleSoft simulated webhook**: An endpoint ready to accept sync requests or send out events.

## Prerequisites
- Java 17
- Maven
- (Optional) RabbitMQ installed and running on default port. If not running, the system will degrade gracefully and simulate sending messages.

## How to Run

1. Open your terminal in this directory (`d:\college\Projects\ComplaintManagementSystem`).
2. Run `mvn spring-boot:run`.
3. The server will start on port `8080`.
4. Embedded H2 database is available at `http://localhost:8080/h2-console` with default credentials `sa` / `password`.

## Testing the APIs

You can make requests using cURL or Postman.

**1. Create a Complaint (JSON format):**
```bash
curl -X POST http://localhost:8080/api/complaints \
     -H "Content-Type: application/json" \
     -H "Accept: application/json" \
     -d '{ "customerId": 1, "title": "Internet Down", "description": "My internet is completely down since morning." }'
```

**2. Fetch the Complaint in XML format:**
```bash
# Swap "1" with your Complaint ID returned from above call
curl -X GET http://localhost:8080/api/complaints/1 \
     -H "Accept: application/xml"
```

**3. Test Salesforce mock simulation:**
```bash
curl -X POST http://localhost:8080/api/salesforce/sync \
     -H "Content-Type: application/json" \
     -d '{ "complaintId": 1, "status": "ESCALATED" }'
```
