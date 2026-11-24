# Design Patterns

This **Design Patterns** repository is built to implement and document classic object-oriented design patterns through clean, standalone code examples.
---

## Table of Contents

- [What is a Design Pattern?](#what-is-a-design-pattern)
- [SOLID Principles](#solid-principles)
- [Types of Design Patterns](#types-of-design-patterns)
  - [1. Creational Design Patterns](#1-creational-design-patterns)
  - [2. Structural Design Patterns](#2-structural-design-patterns)
  - [3. Behavioral Design Patterns](#3-behavioral-design-patterns)
- [Repository Structure](#repository-structure)
- [How to Run the Code](#how-to-run-the-code)
- [References I Used](#references-i-used)

---

## What is a Design Pattern?

A **Design Pattern** is a proven, reusable blueprint for solving a recurring problem in software design.

Design patterns are used for four main reasons:
- **Reusability:** Rely on battle-tested approaches instead of reinventing solutions from scratch.
- **Maintainability:** Keep code loosely coupled and cohesive so future changes don't break unrelated modules.
- **Shared Vocabulary:** Communicate complex architecture quickly (saying *"let's use a Strategy pattern here"* saves a 10-minute explanation).
- **Scalability:** Make it easier to add new features without rewriting existing logic.

---

## SOLID Principles

Design patterns work best when the underlying code follows good object-oriented practices. In this repository, implementations are grounded in the **SOLID** principles:

| Principle | Full Name | What It Means |
| :--- | :--- | :--- |
| **S** | **Single Responsibility Principle (SRP)** | A class should have only one job, and therefore only one reason to change. |
| **O** | **Open/Closed Principle (OCP)** | Classes and modules should be open for extension, but closed for modification. |
| **L** | **Liskov Substitution Principle (LSP)** | Subclasses should be able to replace their base classes without breaking the program. |
| **I** | **Interface Segregation Principle (ISP)** | Keep interfaces small and focused so classes aren't forced to implement methods they don't use. |
| **D** | **Dependency Inversion Principle (DIP)** | High-level modules shouldn't depend on low-level modules; both should depend on abstractions. |

---

## Types of Design Patterns

The patterns in this repository use the classic *Gang of Four (GoF)* classification, which groups them into three categories:

1. **Creational Patterns** — How objects are created.
2. **Structural Patterns** — How classes and objects are combined into larger structures.
3. **Behavioral Patterns** — How objects communicate and divide responsibilities.

---

### 1. Creational Design Patterns

Creational patterns abstract the object creation process. Instead of instantiating objects directly everywhere, these patterns give you more control and flexibility over *how*, *when*, and *which* objects get created.

| Pattern | Intent | Where It's Useful |
| :--- | :--- | :--- |
| **Singleton** | Ensure a class has only one instance and provide a global point of access to it. | Loggers, config managers, database connection pools. |
| **Factory Method** | Define an interface for creating an object, but let subclasses decide which class to instantiate. | Document creators, notification services (Email/SMS/Push). |
| **Abstract Factory** | Provide an interface for creating families of related objects without specifying their concrete classes. | Cross-platform UI toolkits (Windows/macOS buttons & checkboxes). |
| **Builder** | Separate the construction of a complex object from its representation so the same process can create different variations. | Building complex DTOs, HTTP requests, or customizable orders. |
| **Prototype** | Create new objects by cloning an existing instance rather than building one from scratch. | Duplicating expensive objects like game assets or heavy configs. |

---

### 2. Structural Design Patterns

Structural patterns deal with class and object composition. They show how to assemble smaller building blocks into larger, flexible structures without making the codebase rigid.

| Pattern | Intent | Where It's Useful |
| :--- | :--- | :--- |
| **Adapter** | Convert the interface of a class into another interface that clients expect, letting incompatible interfaces work together. | Integrating legacy code or third-party payment gateways. |
| **Bridge** | Decouple an abstraction from its implementation so both can evolve independently. | Remote controls (abstraction) paired with different devices (TV/Radio). |
| **Composite** | Compose objects into tree structures to represent part-whole hierarchies, treating individual items and groups uniformly. | File systems (files & folders), UI component trees. |
| **Decorator** | Attach new responsibilities to an object dynamically, offering a flexible alternative to subclassing. | Adding encryption/compression to I/O streams, coffee add-ons. |
| **Facade** | Provide a simple, unified interface to a complex subsystem. | One-click checkout hiding inventory, billing, and shipping logic. |
| **Flyweight** | Reduce memory usage by sharing common state across a large number of similar objects. | Rendering thousands of text characters or trees in a game map. |
| **Proxy** | Provide a placeholder or surrogate for another object to control access to it. | Lazy loading, access control, caching, or API rate limiting. |

---

### 3. Behavioral Design Patterns

Behavioral patterns focus on algorithms and how responsibilities are distributed across objects. They define clean communication paths so objects can collaborate without becoming tightly coupled.

| Pattern | Intent | Where It's Useful |
| :--- | :--- | :--- |
| **Chain of Responsibility** | Pass a request along a chain of handlers until one handles it or passes it forward. | Middleware pipelines, logging levels, support ticket escalation. |
| **Command** | Encapsulate a request as an object, enabling queuing, logging, and undo/redo operations. | Text editor undo/redo, task queues, remote control actions. |
| **Interpreter** | Define a grammar for a language along with an interpreter to evaluate sentences in that language. | Regex engines, SQL or math expression parsers. |
| **Iterator** | Access elements of a collection sequentially without exposing its internal structure. | Traversing lists, trees, or graphs uniformly. |
| **Mediator** | Reduce chaotic dependencies by forcing objects to communicate through a central mediator instead of directly with each other. | Chat rooms, air traffic control, complex UI form dialogs. |
| **Memento** | Capture and save an object's internal state so it can be restored later without breaking encapsulation. | Game save points, editor snapshots. |
| **Observer** | Define a one-to-many dependency so that when one object changes state, all its dependents are notified automatically. | Event listeners, pub/sub systems, stock price tickers. |
| **State** | Allow an object to change its behavior when its internal state changes, making it look like it changed its class. | Vending machines, order lifecycles (Pending → Shipped → Delivered). |
| **Strategy** | Define a family of algorithms, encapsulate each one, and make them interchangeable at runtime. | Sorting algorithms, payment methods (UPI, Card, NetBanking). |
| **Template Method** | Define the skeleton of an algorithm in a base class and let subclasses override specific steps without altering the overall structure. | Data parsers (CSV/JSON/XML), framework lifecycle hooks. |
| **Visitor** | Perform a new operation on elements of an object structure without modifying the classes of those elements. | Compiler AST traversal, exporting documents to different formats. |