# 🧾 CLI Task Tracker

A simple and efficient command-line task manager built with Java and Picocli.
Manage your tasks directly from the terminal with support for creating, updating, deleting, and tracking progress.

---

## 🚀 Features

- ✅ Add new tasks
- 📋 List all tasks (with optional status filtering)
- ✏️ Update task descriptions
- ❌ Delete tasks
- 🔄 Mark tasks as **in-progress** or **done**
- 💾 Persistent storage using JSON
- ⚡ Lightweight and fast CLI experience

---

## 🛠 Tech Stack

- Java
- Maven
- Picocli
- Jackson (for JSON handling)

---

## 📦 Installation

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/cli-task-tracker.git
cd cli-task-tracker
```

---

### 2. Build the project

```bash
mvn clean package
```

---

### 3. Install the CLI

```bash
chmod +x install.sh
./install.sh
```

> ⚠️ You may need to run with `sudo` depending on your system:

```bash
sudo ./install.sh
```

---

## ▶️ Usage

Once installed, you can use the `cli` command anywhere:

### ➕ Add a task

```bash
cli add "Buy milk" todo
```

---

### 📋 List tasks

```bash
cli list
```

Filter by status:

```bash
cli list done
cli list in-progress
```

---

### ✏️ Update a task

```bash
cli update 1 "Buy almond milk"
```

---

### ❌ Delete a task

```bash
cli delete 1
```

---

### 🔄 Update task status

Mark as in progress:

```bash
cli markInProgress 1
```

Mark as done:

```bash
cli markDone 1
```

---

## 🗂 Data Storage

Tasks are stored locally in:

```bash
tasks.json
```

Example structure:

```json
{
  "tasks": [
    {
      "id": 1,
      "description": "Buy milk",
      "status": "todo",
      "createdAt": "2026-04-15T10:00:00"
    }
  ]
}
```

---

## 🧠 Design Overview

The application follows a simple architecture:

- **CLI Layer** → Handles user commands (Picocli)
- **Service Layer** → Business logic (task operations)
- **Data Layer** → JSON file handling via Jackson

---

## 📌 Future Improvements

- [ ] Pretty table output for tasks
- [ ] Task priorities
- [ ] Due dates
- [ ] Search functionality
- [ ] Packaging via Homebrew

---

## 🤝 Contributing

Feel free to fork the repo and submit pull requests. Suggestions and improvements are always welcome.

---

## 📄 License

This project is open source and available under the MIT License.

---

## 🙌 Acknowledgements

- Picocli for simplifying CLI development
- Jackson for JSON parsing

---

## ⭐️ Show your support

If you found this useful, consider giving the repo a ⭐️
