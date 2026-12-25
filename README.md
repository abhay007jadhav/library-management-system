# Library Management System

A console-based library management system written in Java. It demonstrates object-oriented programming concepts such as classes, objects, encapsulation and collections through a menu-driven program.

## What it does

The program manages a small library of books and members. You can list available books, search for a book by title, issue a book to a member, return it, and add new books or members. It starts with sample books and members so you can try it immediately.

## Features

- List available books and all books with their status
- List library members and how many books each has borrowed
- Search books by title (partial match, case-insensitive)
- Issue a book to a member, with checks for invalid or already-issued books
- Return a book
- Add a new book or member, with duplicate ID checks

## OOP concepts used

- `Book` class - book details, issue status and who it is issued to
- `Member` class - member details and their borrowed books
- `Library` class - stores books and members in `ArrayList`s and handles issue, return and search operations
- Encapsulation - private fields with getter methods

## Tech used

- Java (JDK 8 or later)
- `java.util.ArrayList` and `java.util.Scanner`

## How to run

```bash
javac Main.java && java Main
```

Then choose an option from the menu (1-9). For example, issue book ID 3 to member ID 101, then list all books to see its status change.

## Project structure

```
library-management-system/
|-- Main.java     # Book, Member, Library and Main classes in one file
`-- README.md
```

## Future improvements

- Save books and members to a file so data persists between runs
- Due dates and fine calculation for late returns
- Limit on the number of books a member can borrow
- Search by author as well as title
