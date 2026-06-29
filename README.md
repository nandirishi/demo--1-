# Movie Management App

A simple Spring Boot application to manage a list of movies using REST API.

## How to run
1. Clone this repository.
2. Open in your favorite IDE.
3. Run the `DemoApplication.java` file.
4. The API will start on port 9090 (or check your `application.properties`).

## API Endpoints
- **GET /movie**: Returns the list of movies.
- **POST /movie**: Add a new movie (Send JSON body: `{"id":1, "title":"Inception", "genre":"Sci-Fi"}`).
