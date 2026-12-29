# Spring Boot 4 Swagger Demo

A simple Spring Boot 4 application that exposes an Employee REST API and generates interactive API documentation with SpringDoc OpenAPI. The application uses the `com.durgasoft.swagger` package.

## Prerequisites

- Java 21
- Maven 3.6.3 or newer
- Internet access to resolve Maven dependencies

## Run

Clone or extract the project, open the `swagger-demo` folder as a Maven project, and run `SwaggerDemoApplication` from your IDE. Alternatively, run the following command from the project root:

```bash
mvn spring-boot:run
```

The application starts on port `8080` by default. To build and test it without starting the server:

```bash
mvn test
```

## Open Swagger UI

- http://localhost:8080/swagger-ui.html
- http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- OpenAPI YAML: http://localhost:8080/v3/api-docs.yaml

Select an API in Swagger UI, click **Try it out**, enter any needed inputs, and click **Execute**.

## APIs

| Method | Path | Purpose |
|---|---|---|
| GET | /employees | List sample employees |
| GET | /employees/{id} | Return a sample employee with the requested ID |
| POST | /employees | Echo submitted employee data |

The sample employee list contains Anand from IT and Ravi from HR. `GET /employees/{id}` returns an employee with the requested ID and sample details.

Sample POST request:

```json
{
  "id": 3,
  "name": "Rahul",
  "department": "Finance"
}
```

Example command:

```bash
curl -X POST http://localhost:8080/employees \
  -H "Content-Type: application/json" \
  -d '{"id":3,"name":"Rahul","department":"Finance"}'
```

This is a classroom demonstration: POST does not persist data, GET by ID returns a sample rather than a database lookup, and no database or security is configured. `SwaggerConfig` customizes the OpenAPI title, version, and description, while the controller annotations customize operation names and tags.

## Project structure

```text
src/main/java/com/durgasoft/swagger/
├── SwaggerDemoApplication.java       # Application entry point
├── config/SwaggerConfig.java         # OpenAPI metadata
├── controller/EmployeeController.java # Employee REST endpoints
└── model/Employee.java               # Employee record
```

## Package and build coordinates

- Java package: `com.durgasoft.swagger`
- Maven group ID: `com.durgasoft`
- Maven artifact ID: `swagger-demo`

## Versions

- Spring Boot 4.0.0
- SpringDoc OpenAPI 3.0.0
- Java 21
