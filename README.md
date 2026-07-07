# Food Delivery Order API
A backend system for a food delivery application where customers can browse restaurant menus and place orders.

## Tech Stack
- Java 17
- Spring Boot 3.5
- Spring Data JPA
- Oracle Database
- Maven
- Postman (for testing)

## Features
- Add restaurants and manage their menu items
- Place orders with multiple items in a single order
- Order status tracking through defined stages: Placed → Confirmed → Preparing → Out for Delivery → Delivered
- One-to-Many relationships between Restaurant, Menu Items, and Orders
- Price is captured at the time of ordering so past orders always reflect what the customer actually paid, even if menu prices change later

## Project Structure
src/main/java/com/fooddelivery/api/
├── controller/      → RestaurantController, MenuItemController, OrderController
├── service/         → business logic for each feature
├── repository/      → database operations
├── entity/          → Restaurant, MenuItem, Order, OrderItem, OrderStatus (Enum) 

## API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/restaurants | Add a restaurant |
| GET | /api/restaurants | Get all restaurants |
| POST | /api/restaurants/{id}/menu | Add menu item to restaurant |
| GET | /api/restaurants/{id}/menu | Get menu of a restaurant |
| POST | /api/orders | Place a new order |
| GET | /api/orders/{id} | Get order by ID |
| PUT | /api/orders/{id}/status?status= | Update order status |
| GET | /api/orders/status?status= | Get orders by status |

## How to Run
1. Clone the repo
2. Set up Oracle DB and update `application.properties` with your credentials
3. Create the required tables in Oracle (restaurants, menu_items, orders, order_items)
4. Run `FoodDeliveryApiApplication.java`
5. Test endpoints using Postman on port 8083
