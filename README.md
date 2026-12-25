# Spring Boot To-Do Application

A full-stack To-Do list web application built with **Spring Boot**, **Thymeleaf**, **Bootstrap 5**, and **Oracle Database 23ai**.

## Screenshot

![To-Do Application UI](images/ui-preview.png)

## Features

- **Add Tasks** – Create new tasks stored persistently in Oracle Database.
- **Toggle Status** – Switch tasks between **Completed** and **Incomplete** with dynamic status badges and strikethrough styling.
- **Delete Tasks** – Remove tasks from the list and database.
- **Responsive UI** – Clean card-based layout styled with Bootstrap 5.

## Tech Stack

- **Backend:** Java, Spring Boot (Spring MVC, Spring Data JPA / Hibernate)
- **Frontend:** Thymeleaf, HTML5, CSS3, Bootstrap 5
- **Database:** Oracle Database 23ai
- **Build Tool:** Maven

## Project Structure

```text
src/
└── main/
    ├── java/com/
    │   ├── app/todo/TodoApplication.java
    │   ├── controller/TaskController.java
    │   ├── models/Tasks.java
    │   ├── repo/TaskRepo.java
    │   └── services/TaskServices.java
    └── resources/
        ├── application.properties   # Ignored in Git for security
        └── templates/tasks.html
