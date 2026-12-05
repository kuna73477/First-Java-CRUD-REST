# First Java CRUD REST

Student ID: **73477**

This project continues my First Java CRUD assignment. The original app was a Vaadin page for adding, editing and deleting customers. For this assignment I added a REST API on top of it, so customers can also be managed with HTTP requests and JSON.

The Vaadin page and the API read and write the same H2 database. If I add a customer with a POST request and refresh the page, the new customer shows up in the table.

Each customer has an `id`, `firstName`, `lastName` and `email`.

## Project files

| File | What it does |
|------|--------------|
| `Customer.java` | The customer entity saved in the database |
| `CustomerRepository.java` | Database queries (Spring Data JPA), including the name search |
| `CustomerRestController.java` | The REST endpoints under `/api/customers` |
| `InfoController.java` | The `/api/info` endpoint |
| `MainView.java`, `CustomerEditor.java` | The Vaadin page (from the first assignment) |
| `CrudappApplication.java` | Starts the app and adds 3 sample customers |
| `requests.http` | Test requests for the IntelliJ HTTP Client |

## How to run it

You need Java 25. Maven doesn't have to be installed, because the project includes the Maven wrapper.

From IntelliJ, open the project and run `CrudappApplication`.

Then open http://localhost:8080 for the Vaadin page, or send requests to http://localhost:8080/api/customers.

The database is in memory, so every restart begins again with the 3 sample customers.

## API

### `GET /api/customers`
Returns every customer. Status **200**.

```json
[
  {"id": 1, "firstName": "Kunashe", "lastName": "Mutabeni", "email": "kunashe.mutabeni@example.com"},
  {"id": 2, "firstName": "Tiffany", "lastName": "Paula", "email": "tiffany.paula@example.com"},
  {"id": 3, "firstName": "Shelton", "lastName": "Moyo", "email": "shelton.moyo@example.com"}
]
```

### `GET /api/customers?name=Moyo`
Returns only customers whose first or last name contains the text. Case doesn't matter, and part of a name is enough. Status **200**, with an empty list if nobody matches.

### `GET /api/customers/{id}`
Returns one customer. Status **200**, or **404 Not Found** if the ID doesn't exist (for example `/api/customers/99`).

### `POST /api/customers`
Creates a customer. Status **201 Created**, and the response includes the new ID.

```json
{"firstName": "Tinashe", "lastName": "Khumalo", "email": "tinashe.khumalo@example.com"}
```

The request gets **400 Bad Request** if a field is empty or the email has no `@`.

### `PUT /api/customers/{id}`
Replaces a customer's details. It uses the same body as POST. Status **200**, **400** for invalid data, or **404** if the ID doesn't exist.

### `DELETE /api/customers/{id}`
Deletes a customer. Status **204 No Content**, or **404** if the ID doesn't exist (also when deleting the same customer twice).

### `GET /api/info`
Information about the app. No login needed.

```json
{"studentId": "73477", "applicationName": "First Java CRUD REST", "version": "1.0.0"}
```

### `GET /api/customers/statistics`
Added by my partner through a Pull Request. It returns the current number of customers and my partner's student ID.

## Testing

I tested the API with the IntelliJ HTTP Client. Every request is saved in [requests.http](requests.http), so you can start the app and click ▶ next to a request to send it.

Screenshots of the tests are in the [doc](doc) folder.

## Pull Requests

- My partner's Pull Request (statistics endpoint), merged here:
- My Pull Request in my partner's repository:
