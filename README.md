# Artificial Intelligence Journey – Step 2

## Spring Boot Microservice with Docker, GitHub, Jenkins and AI

A practical project demonstrating how to develop, containerise and automate the deployment of a Spring Boot microservice, with AI-powered pipeline analysis as a future enhancement.

## Technology Stack

- Java 21
- Spring Boot 3.5.8
- Spring Web
- Spring AI
- Maven
- Docker
- Git and GitHub
- Jenkins (CI/CD – planned)
- AWS (deployment – planned)

## REST API

### Welcome Endpoint

**HTTP Method:** GET

**Endpoint:**
```text
http://localhost:8080/welcome
```

**Response:**
```text
WELCOME TO THE WORLD OF AI
```

## How to Run the Application

### Using Maven

Run from the project root:

```bash
mvn spring-boot:run
```

### Using the executable JAR

Build the application:

```bash
mvn clean package
```

Run:

```bash
java -jar target/app.jar
```

### Using IntelliJ IDEA

Right-click `HelloWorldApplication.java` and select **Run**.

## Docker Containerisation

### Build Docker image

```bash
docker build -t springai-step2-app:v1 .
```

### Run Docker container

```bash
docker run -d -p 8080:8080 --name springai-container springai-step2-app:v1
```

### Check running containers

```bash
docker ps
```

### View application logs

```bash
docker logs springai-container
```

## Running Unit Tests

Run all tests:

```bash
mvn test
```

Run a particular test class:

```bash
mvn -Dtest=HelloWorldControllerTest test
```

## Project Roadmap

1. Spring Boot microservice development – Completed
2. Docker image creation and containerisation – Completed
3. GitHub source-code integration – In progress
4. Jenkins CI/CD pipeline – Planned
5. AWS deployment – Planned
6. AI-powered code review and pipeline failure analysis – Planned

## Important Notes

- Spring Boot 3.x requires Java 17 or later.
- This project currently uses Java 21.
- The default application port is 8080.
- Never commit API keys, credentials or other secrets to GitHub.

GitHub webhook integration tested successfully.