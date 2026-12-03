# DELI-cious Sandwich Shop

## Project Overview

DELI-cious is a Java-based Point of Sale (POS) application
designed for a custom sandwich shop. The application allows
customers to customize sandwiches, purchase drinks and chips,
review their orders, and receive automatically generated
receipts.

This capstone project demonstrates the practical application
of Object-Oriented Programming (OOP), with an emphasis on
code reusability, maintainability, and separation of
responsibilities.

## Features

- Create and customize multiple sandwiches.
- Select sandwich sizes and bread types.
- Choose meats, cheeses, vegetables, sauces, and sides.
- Request extra toppings.
- Select toasted or non-toasted sandwiches.
- Add drinks and chips.
- Automatically calculate item prices and order totals.
- Review, confirm, or cancel orders.
- Prevent empty orders from being processed.
- Validate customer input.
- Generate and save timestamped receipts automatically.

## Technologies Used

- Java
- IntelliJ IDEA
- Maven
- Git
- GitHub
- Figma

## Object-Oriented Programming Concepts

| Concept | Implementation |
|---|---|
| Encapsulation | Private attributes protect object data. |
| Inheritance | Meat, Cheese, and RegularTopping extend Topping. |
| Polymorphism | Different objects implement their own pricing methods. |
| Abstraction | The abstract Topping class defines shared behavior. |
| Interfaces | OrderItem defines common methods for products. |
| Composition | Sandwiches contain toppings, and orders contain products. |
| Method Overriding | Classes provide their own implementations of inherited methods. |

## Project Structure

```text
SandwichShopApp/
├── src/
│   └── DeliciousSandwiches/
│       └── java/
│           └── delicioussandwiches/
│               ├── Main.java
│               ├── UserInterface.java
│               ├── OrderItem.java
│               ├── Order.java
│               ├── Sandwich.java
│               ├── Topping.java
│               ├── Meat.java
│               ├── Cheese.java
│               ├── RegularTopping.java
│               ├── Drink.java
│               ├── Chips.java
│               └── ReceiptWriter.java
├── receipts/
├── docs/
├── pom.xml
├── .gitignore
└── README.md
```

## Class Responsibilities

| Class | Responsibility |
|---|---|
| Main | Starts the application. |
| UserInterface | Handles menus and customer interaction. |
| OrderItem | Defines common product methods. |
| Order | Stores products and calculates order totals. |
| Sandwich | Handles sandwich customization and pricing. |
| Topping | Abstract parent class for toppings. |
| Meat | Calculates meat and extra meat prices. |
| Cheese | Calculates cheese and extra cheese prices. |
| RegularTopping | Handles included toppings, sauces, and sides. |
| Drink | Manages drink sizes, flavors, and prices. |
| Chips | Manages chip selections and pricing. |
| ReceiptWriter | Generates and saves customer receipts. |

## UML Class Diagram

The UML class diagram illustrates the application's classes,
interfaces, inheritance, and relationships. It provides a
visual representation of the object-oriented design used
throughout the project.

![UML Class Diagram](src/docs/DELI-cious-class-diagram.png)

## Pricing

### Sandwich Prices

| Item | 4-inch | 8-inch | 12-inch |
|---|---:|---:|---:|
| Base Sandwich | $5.50 | $7.00 | $8.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra Meat | $0.50 | $1.00 | $1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra Cheese | $0.30 | $0.60 | $0.90 |
| Regular Toppings | Included | Included | Included |
| Sauces and Sides | Included | Included | Included |

### Drinks and Chips

| Product | Price |
|---|---:|
| Small Drink | $2.00 |
| Medium Drink | $2.50 |
| Large Drink | $3.00 |
| Chips | $1.50 |

## How to Run the Application

### Prerequisites

- Java JDK 17 or later recommended
- IntelliJ IDEA
- Git (optional)

### Instructions

1. Clone or download the repository from GitHub.
2. Open the project in IntelliJ IDEA.
3. Configure the Java SDK.
4. Navigate to the delicioussandwiches package.
5. Open Main.java.
6. Right-click and select Run 'Main.main()'.
7. Follow the instructions displayed in the console.

## Application Screens

### Home Screen

```text
===== WELCOME TO DELI-cious =====

1) New Order
0) Exit

Enter choice:
```

### Order Screen

```text
1) Add Sandwich
2) Add Drink
3) Add Chips
4) Checkout
0) Cancel Order

Enter choice:
```

### Example Order

```text
===== DELI-cious Order =====

8" sandwich on Wheat (toasted)
    - Extra Steak
    - Extra Cheddar
    - Topping: Lettuce
    Price: $12.10

Medium Cola drink
    Price: $2.50

BBQ chips
    Price: $1.50

Total: $16.10

1) Confirm Order
0) Cancel Order
```

## Receipt Management

After an order is confirmed, the application automatically
generates a receipt and saves it in the receipts directory.

The directory is created automatically if it does not exist.

Each receipt contains the order details, selected toppings,
individual product prices, and the total order cost.

Receipts follow the naming convention:

yyyyMMdd-HHmmss.txt

Example:

```text
receipts/20261203-134649.txt
```

Canceled orders do not generate receipts, and existing
receipt files are protected from being overwritten.

## Interesting Piece of Code

One of the most interesting parts of this project is the use
of polymorphism when calculating the total order price.

```java
public double getTotal() {

    double total = 0;

    for (OrderItem item : items) {
        total += item.getPrice();
    }

    return total;
}
```

The Order class stores sandwiches, drinks, and chips in a
single ArrayList using the OrderItem interface.

Each product has its own implementation of getPrice().
This allows the application to calculate the total without
checking the individual product type.

This approach reduces repetitive code and makes the
application easier to maintain and extend.

## Testing

The following manual test cases can be used to verify the
functionality and accuracy of the application.

| Test Case | Expected Result |
|---|---|
| 4-inch sandwich without toppings | $5.50 |
| 8-inch sandwich with extra steak and cheddar | $12.10 |
| 12-inch sandwich without toppings | $8.50 |
| Medium drink and chips | $4.00 |
| Multiple sandwiches | Correct combined total |
| Empty order checkout | Checkout prevented |
| Invalid menu input | User prompted to try again |
| Confirm order | Receipt generated |
| Cancel order | Order discarded |
| Complete order | Return to home screen |

## Challenges and Lessons Learned

Throughout the development of this project, several challenges
provided opportunities to strengthen my understanding of Java
and object-oriented programming.

- Designing classes with clear responsibilities.
- Understanding inheritance and polymorphism.
- Maintaining consistency between constructors and method calls.
- Implementing reusable methods to reduce code duplication.
- Calculating prices for different sandwich sizes and toppings.
- Managing customer input and handling exceptions.
- Generating valid timestamped receipt filenames on Windows.
- Organizing the application into manageable development stages.

Resolving these challenges helped improve my problem-solving,
debugging, and software development skills.

## Future Improvements

- Introduce signature sandwiches with predefined toppings.
- Allow customers to edit and remove individual order items.
- Implement a graphical user interface (GUI).
- Introduce a database for storing customer orders.
- Add payment processing functionality.
- Implement automated unit testing using JUnit.
- Develop an online ordering system.

## Conclusion

The DELI-cious Sandwich Shop application demonstrates how
object-oriented programming can be used to solve a practical
business problem.

By implementing abstraction, inheritance, encapsulation,
polymorphism, and interfaces, the application provides a
structured and extensible solution for managing customized
customer orders.

This project strengthened my understanding of Java,
object-oriented design, file handling, debugging, and
version control.

## Author

Developed as a Java Object-Oriented Programming Capstone Project.