# Email Assistant

A Spring Boot application providing AI-powered email assistant capabilities. Built with Spring WebFlux, Spring WebMVC, and integrated with the Gemini API to automatically generate professional email replies.

## Features

* **AI Email Generation:** Uses the Gemini API to draft context-aware email replies.
* **Customizable Tone:** Specify the desired tone (e.g., professional, friendly, formal) for the generated emails.
* **Spring Boot:** Built on top of the robust Spring Boot 4+ framework.
* **Reactive WebClient:** Efficient, non-blocking HTTP requests to the Gemini API via Spring WebFlux.
* **Lombok:** Reduces boilerplate code for cleaner models and services.

## Prerequisites

* Java 25 (or compatible version)
* Maven 3.6+ (or use the included Maven Wrapper)
* A valid Gemini API Key

## Configuration

To run this application, you must configure your Gemini API credentials. Add the following properties to your `application.properties` or `application.yml` file:

```properties
gemini.api.url=https://generativelanguage.googleapis.com
gemini.api.key=YOUR_GEMINI_API_KEY_HERE
```

## Getting Started

### Building the Project

To build the project and compile the dependencies, run the following command in the project root:

```bash
./mvnw clean install
```
*(On Windows, use `mvnw.cmd clean install`)*

### Running the Application

You can start the application using the Spring Boot Maven plugin:

```bash
./mvnw spring-boot:run
```
*(On Windows, use `mvnw.cmd spring-boot:run`)*

Alternatively, you can run the generated JAR file:

```bash
java -jar target/Email_Assistant-0.0.1-SNAPSHOT.jar
```

*Note: If you are running the JAR directly on newer Java versions (21+), you might want to run it with `java --enable-native-access=ALL-UNNAMED -jar target/Email_Assistant-0.0.1-SNAPSHOT.jar` to suppress Netty native access warnings.*

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is open-source and available under the standard MIT License.
