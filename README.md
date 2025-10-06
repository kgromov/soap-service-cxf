# SOAP Person Service

A simple SOAP web service for managing person records, built with Java, JAX-WS, and Apache CXF.

## Features

- CRUD operations for person records
- In-memory storage
- WSDL-first development approach
- Auto-generated service interfaces from WSDL using Apache CXF
- Built with Apache CXF for robust SOAP web service implementation

## Prerequisites

- Java 8 or later
- Maven 3.6.3 or later

## Getting Started

1. Build the project:
   ```bash
   mvn clean package
   ```

2. Run the server:
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.Server"
   ```

## Service Endpoint

- **WSDL URL**: http://localhost:8080/ws/PersonService?wsdl
- **Target Namespace**: http://example.com/personservice

## Available Operations

- `getPerson` - Retrieve a person by ID
- `createPerson` - Create a new person record
- `updatePerson` - Update an existing person
- `deletePerson` - Delete a person by ID

## Project Structure

- `src/main/resources/wsdl/person.wsdl` - Service contract definition
- `src/main/java/com/example/personservice/PersonServiceImpl.java` - Service implementation
- `src/main/java/com/example/Server.java` - Service launcher
- `target/generated-sources/cxf/` - Auto-generated Java classes from WSDL

## Testing
Use a SOAP client (like SoapUI or Postman) to test the service using the published WSDL.
