# EaseCart Architecture

## Overview

EaseCart is a full-stack e-commerce application built using modern Android and Spring Boot technologies.

The project follows Clean Architecture on Android and a layered architecture on the backend to ensure scalability, maintainability, and separation of concerns.

---

# Technology Stack

## Android

- Kotlin
- Jetpack Compose
- Material 3
- MVVM
- Clean Architecture
- Hilt
- Navigation Compose
- Retrofit
- Room Database
- Coroutines
- StateFlow
- DataStore
- Coil

## Backend

- Java 21
- Spring Boot 3
- Spring Security
- JWT Authentication
- Spring Data JPA
- MySQL
- Maven

---

# Android Architecture

Presentation Layer

- Compose UI
- ViewModels
- UI State
- Navigation

↓

Domain Layer

- Models
- Repository Interfaces
- Use Cases

↓

Data Layer

- Remote API
- Local Room Database
- Repository Implementations
- DTOs
- Mappers

---

# Backend Architecture

Controller

↓

Service

↓

Repository

↓

Database

---

# Modules

Authentication

Product

Cart

Order

Profile

---

# Development Principles

- MVVM
- Clean Architecture
- SOLID Principles
- Repository Pattern
- Dependency Injection
- Single Source of Truth
- Offline Support using Room