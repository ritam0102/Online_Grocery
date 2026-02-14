# 🛒 Online Grocery Order Management System

A Spring Boot REST API for managing an online grocery store's customers, items, and orders.

## 🚀 Features

- **Customer Management**: Create, view, and delete customers.
- **Grocery Item Management**: Create, view, update, and delete grocery items.
- **Order Management**: Create orders with multiple items, automatically calculating the total price based on current item prices.
- **Error Handling**: Proper HTTP status codes and friendly error messages for missing resources.

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot 3.2.2**
- **Spring Data JPA**
- **H2 Database** (In-memory for easy testing)
- **Lombok**
- **Maven**

## 📂 Project Structure

```
com.example.grocery
├── controller      # API Endpoints
├── service         # Business Logic
├── repository      # Database Access (JPA)
├── model           # Entities (Customer, GroceryItem, Order)
├── exception       # Custom Exception Handling
└── GroceryApplication.java
```

## 📡 API Endpoints

### Customers
- `POST /customers`: Create a new customer
- `GET /customers`: Get all customers
- `GET /customers/{id}`: Get customer by ID
- `PUT /customers/{id}`: Update specific customer details
- `DELETE /customers/{id}`: Delete a customer

### Grocery Items
- `POST /items`: Create a new item
- `GET /items`: Get all items
- `GET /items/{id}`: Get item by ID
- `PUT /items/{id}`: Update an item
- `DELETE /items/{id}`: Delete an item

### Orders
- `POST /orders`: Place a new order
- `GET /orders`: Get all orders
- `GET /orders/{id}`: Get order by ID
- `DELETE /orders/{id}`: Delete an order

## 🧪 Testing

The project includes unit tests for essential business logic (e.g., total price calculation).
To run tests:
```bash
mvn test
```

## 📝 How to Run

1.  Ensure you have **Java 17** and **Maven** installed.
2.  Clone the repository.
3.  Run the command:
    ```bash
    mvn spring-boot:run
    ```
4.  The API will be available at `http://localhost:8080`.
5.  You can access the **H2 Console** at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:grocerydb`, User: `sa`, Password: empty).

## 🧪 Example Test (using Postman or curl)

1. **Create Customer**:
   ```json
   POST /customers
   {
     "name": "Ritam",
     "email": "ritam@gmail.com",
     "address": "Kolkata",
     "phone": "9999999999"
   }
   ```
2. **Create Item**:
   ```json
   POST /items
   {
     "name": "Apple",
     "category": "Fruits",
     "price": 2.50,
     "quantity": 100
   }
   ```
3. **Place Order**:
   ```json
   POST /orders
   {
     "customer": { "id": 1 },
     "items": [ { "id": 1 } ]
   }
   ```
