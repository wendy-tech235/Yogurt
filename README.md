# Frozen Yogurt Cafe

A Java program for ordering frozen yogurt in the terminal. You build each cup, add it to a cart, and check out with a receipt.

## Features

- Small, Medium and Large cups that hold 2, 3 or 5 toppings
- Flavors priced per ounce, chosen by number or by name
- Fruit, candy and drizzle toppings, with an option to dry the fruit
- A cart you can add to and remove from
- Coupon codes and discounts for bigger orders
- A receipt with tax

## Requirements

- Java 17 or later (built with Java 25)
- The jars in `lib/`, only for running the tests

## Setup

Download or clone the project, then open a terminal in the project folder.

## Usage

```
javac -d out src/App.java src/data/*.java src/model/*.java
java -cp out App
```

Follow the menu: type a number and press Enter.

## Running tests

```
javac -d out -cp "lib/*" src/*.java src/data/*.java src/model/*.java
java -jar lib/junit-platform-console-standalone-6.1.3.jar execute -cp "out;lib/mockito-core-5.25.0.jar;lib/byte-buddy-1.18.17.jar;lib/byte-buddy-agent-1.18.17.jar" --select-class AppTest --select-class EdgeCaseTest
```

On macOS or Linux, use `:` in place of `;` in the classpath.

## Project structure

- `src/App.java`: main program and menus
- `src/model/`: yogurt, toppings, sizes, flavors and the cart
- `src/data/Menu.java`: menu items and prices
- `src/cook/`: a practice example for JUnit and Mockito
- `src/*Test.java`: tests
- `lib/`: JUnit, Mockito and Byte Buddy jars

## Author

Wendy Wang
