# Microservices Project (User Service + Order Service)

## Run Steps
1. Start user-service (port 8081)
2. Start order-service (port 8080)

## Test
POST http://localhost:8080/orders
Body:
{
  "userId": "123",
  "product": "Laptop",
  "price": 1000
}
