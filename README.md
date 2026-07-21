# Google Doc – Mini System Design Project

A simplified clone of Google Docs built in Java, designed as an exercise in applying **SOLID principles** and **UML-driven design** to a real-world editing system. The project models a document editor capable of composing text, line breaks, tab spaces, and images into a single renderable and persistable document.

> UML diagram was designed first to define class responsibilities and relationships, followed by implementation in Java.

---

## 🧩 Architecture

The system is split into three main layers:

### `document_element/`
Defines a `DocumentElement` interface implemented by:
- `TextElement`
- `NewLineElement`
- `TabSpaceElement`
- `ImageElement`

Each element knows how to render itself, allowing the document to be built as a flexible collection of heterogeneous parts (Composite-style structure).

### `model/`
- `Document` — holds the list of elements that make up a document.
- `DocumentEditor` — exposes a clean API for building and manipulating a document:
  - `addText()`
  - `addNewLine()`
  - `addTabSpace()`
  - `addImage()`
  - `renderDocument()`
  - `saveDocument()`

### `persistence_layer/`
Defines a `Persistences` interface with concrete implementations:
- `FileStorage`
- `DBStorage`

This allows the document to be saved to different storage backends interchangeably.

---

## ⚙️ SOLID Principles Applied

| Principle | How it's applied |
|---|---|
| **Single Responsibility** | Each element class only handles its own rendering logic; storage logic is fully separated from document/editor logic. |
| **Open/Closed** | New element types (e.g., tables, links) or new storage backends can be added by implementing the respective interface — no existing code needs to change. |
| **Liskov Substitution** | Any `DocumentElement` or `Persistences` implementation can be swapped in without breaking the editor or storage logic. |
| **Interface Segregation** | `DocumentElement` and `Persistences` expose minimal, focused contracts rather than bloated interfaces. |
| **Dependency Inversion** | `DocumentEditor` depends on the `Persistences` abstraction, not a concrete class — so storage (`FileStorage` vs `DBStorage`) can be injected and swapped freely. |

---

## 🚀 How It Works

`DocumentEditorClient.java` demonstrates the system end-to-end:

```java
Document document = new Document();
Persistences persistences = new FileStorage();
DocumentEditor editor = new DocumentEditor(document, persistences);

editor.addText("Hello, world!");
editor.addNewLine();
editor.addText("It is a example document of this (google doc - mini project)");
editor.addTabSpace();
editor.addText("Inserted a text after a tab space");
editor.addNewLine();
editor.addImage("picture.jpg");

System.out.println(editor.renderDocument());
editor.saveDocument();
```

**Output (`document.text`):**
```
Hello, world!
It is a example document of this (google doc - mini project)    Inserted a text after a tab space
[Image: picture.jpg]
```

---

## 📁 Project Structure

```
Google Doc/
├── document_element/
│   ├── DocumentElement.java
│   ├── TextElement.java
│   ├── NewLineElement.java
│   ├── TabSpaceElement.java
│   └── ImageElement.java
├── model/
│   ├── Document.java
│   └── DocumentEditor.java
├── persistence_layer/
│   ├── Persistences.java
│   ├── FileStorage.java
│   └── DBStorage.java
├── DocumentEditorClient.java
└── document.text
```

---

## 🛠️ Tech Stack
- **Language:** Java
- **Design:** UML → OOP implementation
- **Concepts:** SOLID principles, interface-based design, Composite pattern

---

## ▶️ Run It

```bash
javac -d out DocumentEditorClient.java model/*.java document_element/*.java persistence_layer/*.java
java -cp out DocumentEditorClient
```

---

## 📌 Notes
This is a mini learning project focused on practicing clean object-oriented design and system design fundamentals — not a production document editor.