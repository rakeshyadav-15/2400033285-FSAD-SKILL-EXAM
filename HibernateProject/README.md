# Maven Hibernate Project – KLEF FSAD Exam
## Project Entity – Insert & View Operations

---

## 📁 Project Structure

```
HibernateProject/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/klef/fsad/exam/
        │       ├── Project.java          ← Entity / Persistent Class
        │       ├── HibernateUtil.java    ← SessionFactory Singleton
        │       └── ClientDemo.java       ← Main Demo (Insert + View)
        └── resources/
            └── hibernate.cfg.xml         ← Hibernate Configuration
```

---

## 🗃️ Database Details

| Property     | Value          |
|-------------|----------------|
| Database    | `fsadexam`     |
| Table       | `projects`     |
| DDL Mode    | `update` (auto-creates/updates table) |

---

## 🧩 Entity – `Project.java`

| Column            | Java Field    | Type        | Notes              |
|-------------------|---------------|-------------|--------------------|
| `project_id`      | `id`          | int         | PK, Auto-Increment |
| `project_name`    | `name`        | String      | Not Null           |
| `project_description` | `description` | String  |                    |
| `start_date`      | `startDate`   | LocalDate   |                    |
| `end_date`        | `endDate`     | LocalDate   |                    |
| `status`          | `status`      | String      | Not Null           |
| `budget`          | `budget`      | double      |                    |
| `team_lead`       | `teamLead`    | String      |                    |
| `department`      | `department`  | String      |                    |
| `priority`        | `priority`    | String      |                    |

---

## ▶️ How to Run

### Prerequisites
- Java 11+
- Maven 3.6+
- MySQL Server running on `localhost:3306`
- MySQL user: `root` / password: `root`
  *(Update `hibernate.cfg.xml` if your credentials differ)*

### Steps

```bash
# 1. Navigate to the project folder
cd HibernateProject

# 2. Compile and run
mvn compile exec:java
```

Or run two steps separately:
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

---

## 💡 Operations Performed

### I. Insert a New Record
- Creates a `Project` object with sample data
- Persists it using `session.save(project)`
- Hibernate auto-generates the `project_id`
- Prints the generated ID on success

### II. View Record by ID
- Calls `session.get(Project.class, id)`
- Returns the full `Project` object
- Prints all field values to console

---

## 🛠️ Expected Console Output

```
╔══════════════════════════════════════════════════╗
║   KLEF FSAD – Hibernate Project Demo             ║
║   Database : fsadexam                            ║
╚══════════════════════════════════════════════════╝

─────────────────────────────────────────────────
 Operation I : INSERT a new Project record
─────────────────────────────────────────────────
Hibernate:
    insert into projects (...) values (...)

✔  Project inserted successfully!
   Auto-Generated Project ID : 1

─────────────────────────────────────────────────
 Operation II : VIEW Project record by ID = 1
─────────────────────────────────────────────────
Hibernate:
    select project0_.* from projects where project_id=?

✔  Record found:

========== Project Details ==========
  ID          : 1
  Name        : Smart Campus Management System
  Description : An IoT-based system to automate campus infrastructure
  Start Date  : 2025-01-10
  End Date    : 2025-12-31
  Status      : In Progress
  Budget      : $750000.0
  Team Lead   : Dr. A. Ramesh
  Department  : Computer Science & Engineering
  Priority    : High
=====================================

SessionFactory closed.
```
