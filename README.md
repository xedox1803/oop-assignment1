# OOP Assignment 1: MovieTicket / Cinema

CS 2155 Object-Oriented Programming (Java), Astana IT University. Variant 2.

## What the program does

The program models movie tickets in a cinema.

- `MovieTicket` is one ticket: title, seat (1–100), price (0 or more) and booking status.
  Every ticket gets a unique ID from a static counter. Wrong values throw `IllegalArgumentException`.
- `Cinema` keeps tickets in an array. It can add a ticket, find and remove a ticket by ID,
  count the average price and the number of free seats. It prints a message when it is full or empty.
- `Main` shows every feature with fixed values (no user input), including one invalid ticket caught with `try/catch`.
- `MovieTicketTest` runs 8 checks (normal, boundary and invalid cases) and prints PASS or FAIL for each one.

## Files

```
src/
  MovieTicket.java
  Cinema.java
  Main.java
  MovieTicketTest.java
```

## How to run

**IntelliJ IDEA:** open the project, open `Main.java` and click the green ▶ next to `main`.
Do the same in `MovieTicketTest.java` to run the tests.

**Terminal** (JDK 21 or newer):

```
javac -d out src/*.java
java -cp out Main
java -cp out MovieTicketTest
```