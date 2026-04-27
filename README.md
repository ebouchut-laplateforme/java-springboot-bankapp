# BankApp

## Description

The goal of this fictitious bank application is mainly to practice Docker, Docker Compose, 
microservices, [Eureka](https://spring.io/guides/gs/service-registration-and-discovery), [
Config Server](https://www.springcloud.io/post/2021-12/spring-cloud-config-server-step-by-step-14fd/#gsc.tab=0), 
and [Consul](https://developer.hashicorp.com/consul).

It is composed of 3 **microservices** (`accounts`, `cards`, and `loans`).  
Each microservice:
- Is located in a sub-folder (`accounts/`, `cards/`, `loans/`),
- Builds a Docker image,
- When running from this image, the Docker container:
    - retrieves its configuration dynamically from the **Config-Server**, 
    - declares its location (host and port number) on **Eureka**, the registry service.
- Before interacting with a microservice, it asks Eureka for its address.   

These 3 Docker containers (one per microservice) are orchestrated with **Docker Compose**.
The application uses *Eureka* as a registry service, *Config-Server* and *Actuator* for dynamic microservice configuration.


## Tech Stack

- Java 17
- Spring Boot 3.0.1
- Maven 3.9.15
- Git
