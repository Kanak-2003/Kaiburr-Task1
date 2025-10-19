# 🧩 Kaiburr Task 1 — REST API with Spring Boot and MongoDB

### 👨‍💻 Developed by: *Kanak Naoghare*  
### 📅 Date: October 2025

---

## 📘 Overview
This project is part of the **Kaiburr Technologies Recruitment Assessment (2025)**.

The task was to design and implement a **RESTful API** using **Spring Boot** and **MongoDB**, where users can:
- Create and manage *Tasks*.
- Each Task has a `name`, `description`, `command`, and a list of *TaskExecutions*.
- Create *TaskExecution* records (pending executions).
- Store data in MongoDB using **Spring Data MongoDB**.

---

## ⚙️ Tech Stack
| Component | Technology |
|------------|-------------|
| Backend Framework | Spring Boot |
| Database | MongoDB (Docker container) |
| Build Tool | Maven |
| Language | Java 17 |
| Testing Tool | PowerShell / cURL |
| IDE | Visual Studio Code |

---

## 🧩 Features Implemented
✅ Create a new Task  
✅ Get all Tasks  
✅ Get Task by ID  
✅ Search Tasks by Name  
✅ Delete Task by ID  
✅ Create TaskExecution (mark execution as *Pending*)  
✅ Secure Command Validation (unsafe commands rejected)  
✅ MongoDB persistence via Docker  

---

## 📁 Project Structure
```
taskapi/
 ┣ src/
 ┣ main/
 ┃ ┣ java/com/kaiburr/taskapi/
 ┃ ┃ ┣ controller/ # REST controllers
 ┃ ┃ ┣ model/ # Task & TaskExecution models
 ┃ ┃ ┣ repository/ # MongoDB repositories
 ┃ ┃ ┣ util/ # Validators and helpers
 ┃ ┃ ┗ TaskapiApplication.java # Entry point
 ┃ ┗ resources/
 ┣ test/
pom.xml
README_Kaiburr_Task1.md
```

---

## ⚡ MongoDB Docker Setup
Run MongoDB using Docker:
```bash
docker run -d --name mongo -p 27017:27017 mongo:6
```

Check container status:
```bash
docker ps
```

Connect to Mongo shell:
```bash
docker exec -it mongo mongosh
use kaiburr
db.tasks.find().pretty()
```

---

## 🚀 Running the Application
### Step 1 — Build the project
```bash
mvn clean package
```

### Step 2 — Run the app
```bash
mvn spring-boot:run
```
✅ The app runs on: **http://localhost:8080**

---

## 🧪 Testing the Endpoints (PowerShell commands)

### 🩵 1. Create a new task
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/tasks" `
  -Method Put `
  -ContentType "application/json" `
  -Body '{"name":"Sample Task","description":"Testing Mongo connection","command":"echo Hello"}'
```

### 🩵 2. Get all tasks
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/tasks"
```

### 🩵 3. Get task by ID
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/tasks/<id>"
```

### 🩵 4. Search tasks by name
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/tasks/search?name=Sample"
```

### 🩵 5. Create a TaskExecution record
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/tasks/<id>/executions" `
  -Method Put `
  -ContentType "application/json" `
  -Body '{}'
```

### 🩵 6. Delete task by ID
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/tasks/<id>" -Method Delete
```

---

## 🧠 Command Validator
The `CommandValidator` class ensures that unsafe system-level commands cannot be executed.  
It rejects potentially harmful commands like:
- `rm`
- `wget`
- `curl`
- `shutdown`
- `poweroff`

Example check:
```java
if (!CommandValidator.isValid(command)) {
    return ResponseEntity.badRequest().body("Invalid command: " + CommandValidator.rejectionReason(command));
}
```

---

## 🗃️ MongoDB Verification
Once the API requests are made, verify the saved data:
```bash
docker exec -it mongo mongosh
use kaiburr
db.tasks.find().pretty()
```
Expected Output:
```json
{
  "_id": "68f51bf2c6d826d16a7e420d",
  "name": "Sample Task",
  "description": "Testing Mongo connection",
  "command": "echo Hello",
  "taskExecutions": []
}
```
## 🚀 Quick Setup for Reviewers
1. Run `docker run -d --name mongo -p 27017:27017 mongo:6`
2. Run `mvn spring-boot:run`
3. Use `Invoke-RestMethod` commands in PowerShell to test API.

## 📸 Screenshot Gallery

Below are screenshots demonstrating the complete working setup, API flow, and project structure for **Kaiburr Task 1**.

---

### 🐳 Docker Setup
**1️⃣ MongoDB Docker Container Running**
![Docker Container Running](screenshots/docker_container_running.png)

**2️⃣ Pulling and Running Mongo Image**
![Docker Pull Mongo](screenshots/docker_pull_mongo.png)

---

### 🗄️ MongoDB Verification
**3️⃣ Accessing Mongo Shell via Docker Exec**
![Docker Exec Mongosh](screenshots/docker_exec_mongosh.png)

**4️⃣ Viewing Databases and Tasks Collection**
![Mongo DB Tasks](screenshots/mongo_dbs_and_tasks.png)

---

### ⚙️ Spring Boot Application
**5️⃣ Spring Boot Application Started Successfully**
![Spring Boot Run](screenshots/spring_boot_run.png)

**6️⃣ Testing Ping Endpoint**
![Ping Endpoint Response](screenshots/ping_endpoint.png)

---

### 🔧 REST API Operations
**7️⃣ Creating and Retrieving Tasks (PowerShell Output)**
![Task Creation & Retrieval](screenshots/create_and_get_tasks.png)

**8️⃣ Searching Tasks by Name**
![Search Task by Name](screenshots/search_tasks.png)

**9️⃣ Task Execution Record & Delete Operation**
![Task Execution & Deletion](screenshots/task_executions_and_delete.png)

---

### 🧱 Final Project View
**🔟 Project Folder Structure in VS Code**
![Project Structure](screenshots/project_structure.png)

---

📌 *All screenshots were captured during live execution of the project on Kanak’s local environment (Windows + Docker + PowerShell).*

---

## 🧠 Notes
- High-quality documentation and code readability prioritized.
- Command validation added to prevent unsafe command execution.

---

## 📌 Author
**Kanak Naoghare**  
MCA Student | Cybersecurity & Software Development Enthusiast
