# EntityGen GUI

EntityGen GUI is a graphical interface built on top of the **EntityGen Core** and **EntityGen Template** modules.  
It extends the original [EntityGen](https://github.com/lknezevicc/EntityGen) project by providing a user-friendly way to generate entity classes and related components directly from a database schema.

---

## Features

- 🔌 **Database Connectivity** – connect to your database via JDBC (supports multiple drivers).
- 📂 **Schema & Table Browsing** – visualize and select schemas and tables.
- 🏗️ **Code Generation** – generate entities, embeddables, DTOs, repositories, services, service implementations, and controllers.
- 🎨 **Modern GUI** – JavaFX-based graphical interface for intuitive usage.
- 📋 **Clipboard Integration** – copy generated code directly to the clipboard for quick use in your project.
- ⚙️ **Configurable Packages** – automatically configures package paths (entities, DTOs, services, repositories, etc.) based on a given base package.

---

## Screenshot

![EntityGen GUI Screenshot](docs/screenshot.png)

---

## Modules

This project relies on the following modules from the EntityGen ecosystem:

- **entitygen-core** → handles database extraction, model conversion, and configuration.
- **entitygen-template** → provides templates for generating source code for different components.
- **entitygen-gui** (this module) → wraps everything in a graphical interface.

---

## How it Works

1. Enter database connection details (URL, driver, username, password).
2. Set the **base package** (e.g. `com.example.app`).
3. Select a schema from the list.
4. Browse and choose a table.
5. Switch between tabs (Entity, DTO, Repository, etc.) to preview generated code.
6. Copy code to the clipboard or save it into your project.

---

## Requirements

- Java 21+
- Maven 3.8+
- JavaFX

---

## Build & Run

```bash
# Clone repository
git clone https://github.com/lknezevicc/EntityGenGUI.git
cd entitygen-gui

# Build with Maven
mvn clean install

# Run
mvn javafx:run