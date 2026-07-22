حتماً. ترجمه‌ی دقیق همان نسخه‌ی ویرایش‌شده، با حفظ ساختار و جزئیات:

# Minimall Project

## Team Members

* **Bahareh Aboutalebi**
* **Hana Puya**

---

## Project Introduction

**Second-Hand Market (MiniMall)** is a platform for creating, managing, and browsing second-hand product listings.

The goal of this project is to provide a simple and practical online marketplace where users can list their items for sale, while other users can browse, search, filter, and interact with available listings.

The project consists of two main parts:

* **Backend** — Responsible for business logic, data management, authentication, authorization, and providing API services.
* **Frontend** — A JavaFX desktop application that provides the graphical user interface.

The Backend and Frontend are developed separately and communicate with each other through APIs.

---

## Technologies Used

| Part                 | Technology           |
| -------------------- | -------------------- |
| Programming Language | Java 17              |
| Backend Framework    | Spring Boot          |
| Security             | Spring Security      |
| Authentication       | JWT (JSON Web Token) |
| ORM                  | Hibernate / JPA      |
| Database             | SQLite               |
| Backend Build Tool   | Maven Wrapper        |
| Frontend Framework   | JavaFX               |
| UI Design            | FXML                 |
| UI Styling           | CSS                  |
| UI Design Tool       | Scene Builder        |
| Frontend Build Tool  | Maven                |
| IDE                  | IntelliJ IDEA        |

---

## Project Requirements

The following tools are required to run the project:

* **Java 17 (JDK 17 is recommended)**
* **IntelliJ IDEA**
* **Maven 3.9.16** for running the Frontend

### Maven Requirements

The Backend project includes a **Maven Wrapper**; therefore, Maven does not need to be installed separately to build and run the Backend.

The Frontend project does not include a Maven Wrapper. Therefore, **Maven 3.9.16** must be installed on the system to build and run the Frontend.

> **Important:** The Backend must be started before the Frontend because the Frontend communicates with the Backend through APIs.

---

# Installation and Running the Project

## 1. Run the Backend

Follow these steps to run the Backend:

1. Open the `backend` project in IntelliJ IDEA.
2. Make sure that **JDK 17** is configured as the project JDK.
3. Build the Backend project.
4. Run the Spring Boot application.
5. Wait until the Backend starts successfully.

Once the Backend is running, the APIs required by the Frontend will be available.

### Using Maven Wrapper

The Backend can be built using the Maven Wrapper included in the project.

On Windows:

```bash
mvnw.cmd clean install
```

On Linux or macOS:

```bash
./mvnw clean install
```

The Backend application can then be run through IntelliJ IDEA.

> **Note:** The Backend project includes a Maven Wrapper; therefore, Maven does not need to be installed separately to run the Backend.

---

## 2. SQLite Database

The project uses **SQLite** as its database management system.

When the Backend is started for the first time, the SQLite database is automatically created and initialized.

No separate database server needs to be installed or run.

This makes the project easier to set up and run because users do not need to install or configure an external database server.

---

## 3. Run the Frontend

After successfully starting the Backend, follow these steps:

1. Make sure that **Maven 3.9.16** is installed on the system.
2. Open the `frontend` project in IntelliJ IDEA.
3. Make sure that **JDK 17** is configured as the project JDK.
4. Build the Frontend project using Maven.
5. Run the JavaFX application.

For example:

```bash
mvn clean install
```

After the Frontend starts successfully, users can interact with the system through the graphical user interface.

> **Important:** The Backend must be running before starting the Frontend. The Frontend communicates with the Backend through APIs to send and receive data.

---

# Complete Project Execution Flow

The system should be executed in the following order:

```text
1. Run the Backend
       ↓
2. SQLite Database is automatically created
       ↓
3. Backend APIs become available
       ↓
4. Run the Frontend
       ↓
5. Frontend connects to the Backend through APIs
       ↓
6. Users can interact with the system
```

---

# Test Accounts

There is no pre-configured test account in the current version of the project.

Users can create a new account through the **Register** feature after running the application and then log in using their registered credentials.

---

# Implemented Features

## User Management and Authentication

* User registration
* User login
* User authentication
* JWT-based authentication
* User profile management
* Editing personal information
* Password change functionality
* Password encryption
* Input data validation
* Exception handling
* Global exception handling
* Support for different user roles, including regular users and system administrators

---

## Product Listing Management

* Creating product listings
* Viewing product listings
* Editing product listings
* Deleting product listings
* Marking products as "Sold"
* Managing product information
* Displaying listing details
* Managing listing status
* Approving product listings by the system administrator
* Rejecting product listings by the system administrator
* Viewing listing details by the system administrator
* Creating images for listings
* Adding images to listings
* Deleting images from listings when editing a listing

---

## Product Categories

* Creating product categories
* Associating listings with their corresponding categories
* Viewing products by category
* Adding different types of categories by the system administrator
* Managing categories by the system administrator

---

## Search and Filtering

* Searching for product listings
* Filtering listings based on different criteria
* Advanced search and filtering for finding desired products

---

## Favorites

* Adding listings to the favorites list
* Removing listings from the favorites list
* Viewing the user's favorite listings

---

## Seller Rating

* Rating sellers
* Assigning ratings from 1 to 5
* Validating rating values
* Preventing duplicate ratings from the same user for the same listing

---

## Administrator Management

* Supporting the `ADMIN` role
* Viewing and managing users
* Blocking users
* Unblocking users
* Approving product listings
* Rejecting product listings
* Viewing listing details
* Adding and managing categories

---

## Conversations

* Implementing the Conversation section
* Implementing the Backend for the Conversation section
* Providing the infrastructure for communication and conversations between users

---

## User Interface

* Graphical user interface built with JavaFX
* Application pages designed using FXML
* CSS-based user interface styling
* Communication between the Frontend and Backend through APIs

---

# Team Task Division

## 👩🏻‍💻 Bahareh Aboutalebi / User & Security

### Completed Responsibilities

* Implemented the User section
* Implemented user registration and login
* Implemented authentication and Spring Security
* Implemented JWT-based authentication
* Implemented user profile management
* Implemented password change functionality
* Implemented input data validation
* Implemented exception handling and `GlobalExceptionHandler`
* Managed user roles (`USER` and `ADMIN`)
* Implemented administrator user management features, including:

  * Viewing users
  * Blocking users
  * Unblocking users
* Implemented product listing approval and rejection functionality
* Implemented the functionality for the system administrator to view listing details
* Implemented the functionality for creating images for listings
* Implemented the functionality for adding and deleting listing images when editing a listing
* Implemented the functionality for adding different types of categories and managing them by the system administrator
* Implemented the Backend for the Conversation section
* Implemented seller rating functionality
* Implemented the functionality to add and remove listings from the favorites list

---

## 👩🏻‍💻 Hana Puya / Product

### Completed Responsibilities

* Implemented the Product section
* Implemented the `Product` Entity
* Implemented the `Category` Entity
* Implemented the relationship between products and categories
* Implemented the relationship between products and cities
* Implemented the relationship between products and product status and condition
* Implemented features related to product listings and product categories
* Implemented Create Listing functionality
* Implemented Edit Listing functionality
* Implemented Delete Listing functionality
* Implemented Mark Listing as Sold functionality
* Implemented functionality for other users to view product listings
* Implemented functionality for other users to view product details
* Implemented listing search functionality

---

### Shared Responsibilities

* Implemented the Conversation section

---

# Repository Structure

The overall project structure is as follows:

```text
second-hand-market/
│
├── backend/
│   ├── src/
│   ├── pom.xml
│   ├── mvnw
│   └── mvnw.cmd
│
├── frontend/
│   ├── src/
│   └── pom.xml
│
└── README.md
```

### Directory and File Description

| Directory / File | Description                                  |
| ---------------- | -------------------------------------------- |
| `backend/`       | Contains the Spring Boot Backend application |
| `frontend/`      | Contains the JavaFX Frontend application     |
| `README.md`      | Project documentation and setup instructions |

This README contains the project documentation.

---

# System Architecture

The project follows a **Client-Server** architecture:

```text
┌─────────────────────┐
│      Frontend       │
│      JavaFX         │
│      FXML / CSS     │
└──────────┬──────────┘
           │
           │ HTTP API Requests
           │
           ▼
┌─────────────────────┐
│       Backend       │
│    Spring Boot      │
│ Spring Security/JWT │
└──────────┬──────────┘
           │
           │ JPA / Hibernate
           │
           ▼
┌─────────────────────┐
│       SQLite        │
│      Database       │
└─────────────────────┘
```

The Frontend sends requests to the Backend through APIs. The Backend processes the requests, applies business logic and security rules, and communicates with the SQLite database through Hibernate/JPA.

---

# Notes

* The Backend must be running before starting the Frontend.
* JDK 17 is required to run the project.
* Maven is required for the Frontend because the Frontend project does not include a Maven Wrapper.
* The Backend project includes a Maven Wrapper and does not require Maven to be installed separately.
* The SQLite database is automatically created when the Backend is started.
* Users can create their own accounts using the Register feature.
