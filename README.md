# To-Do List REST API

A Spring Boot REST API for a to-do list with in-memory storage, using a controller, a service and dependency injection.

## Requirements
- JDK 17 or 21
- Postman

## Run
```
./mvnw spring-boot:run        # Windows: .\mvnw.cmd spring-boot:run
```
The API starts at http://localhost:8080.

## Endpoints
| Method | URL | Success | Errors |
|--------|-----|---------|--------|
| GET | /api/tasks | 200 | |
| GET | /api/tasks/{id} | 200 | 404 |
| POST | /api/tasks | 201 | 400 |
| PUT | /api/tasks/{id} | 200 | 400, 404 |
| DELETE | /api/tasks/{id} | 204 | 404 |

Request body for POST and PUT:
```json
{ "title": "Learn Spring Boot", "completed": false }
```

## Annotations used
| Annotation | Role |
|------------|------|
| `@SpringBootApplication` | Marks the start class; turns on auto-configuration and component scanning |
| `@RestController` | Handles web requests and writes return values to the response as JSON |
| `@RequestMapping` | Sets the base path `/api/tasks` |
| `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` | Map each HTTP method to a Java method |
| `@PathVariable` | Reads `{id}` from the URL |
| `@RequestBody` | Converts the JSON body into a `Task` |
| `@Service` | Registers `TaskService` as a bean so it can be injected |

## Dependency injection
`TaskController` does not create `TaskService` itself. Spring creates the service and passes it to the controller's constructor.

## Testing
Import `postman/todo-api.postman_collection.json` into Postman and run the collection.

## Results

![img_4.png](img_4.png)

![img_5.png](img_5.png)

![img.png](img.png)

![img_1.png](img_1.png)

![img_2.png](img_2.png)

![img_3.png](img_3.png)
