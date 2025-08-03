# Microservices Project with ELK Stack

This project demonstrates a microservices architecture using Spring Boot, Maven, and Docker Compose. It includes the following services:

- **customer-service**
- **payment-service**
- **accounting-service**

For observability and monitoring, the stack integrates the ELK (Elasticsearch, Logstash, Kibana) stack and APM (Application Performance Monitoring).

## Architecture

- **customer-service, payment-service, accounting-service**: Java Spring Boot microservices.
- **Elasticsearch**: Stores logs and metrics.
- **Kibana**: Visualizes logs and metrics.
- **Filebeat**: Ships logs from containers to Elasticsearch.
- **APM Server**: Collects and forwards application performance data.

## Prerequisites

- Docker
- Docker Compose

## Running the Project

1. Clone the repository:
   ```sh
   git clone https://github.com/huylq33-280866/kibana-integration.git
   cd kibana-integration
   ```

2. Build and start all services:
   ```sh
   docker-compose up --build
   ```

3. Access the services:
    - **customer-service**: http://localhost:8080
    - **payment-service**: http://localhost:8081
    - **accounting-service**: http://localhost:8082
    - **Kibana**: http://localhost:5601 (default login: `dev` / `123123aA@`)
    - **Elasticsearch**: http://localhost:9200

## Configuration

- Environment variables for each service can be set in the `docker-compose.yml`.
- The ELK stack is configured for development (no SSL, default passwords).

## Notes

- Make sure ports 8080, 8081, 8082, 5601, 9200, and 8200 are available.
- For production, update passwords and enable security features.

## License

This project is licensed under the MIT License.