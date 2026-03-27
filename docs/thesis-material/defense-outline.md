# Defense Outline

## 1. Topic

Graduation design topic:

Low-code development platform and generated business system based on Spring Boot and Vue 3

## 2. Background

Traditional business system development has three common problems:

1. repetitive CRUD coding cost is high
2. table structure and page development are weakly connected
3. small and medium business systems need faster delivery

Therefore, this project designs a low-code platform that manages metadata and generates source code, while also building a real business system to validate the generated results.

## 3. System Goals

The project aims to achieve:

1. visual metadata management
2. automatic generation of backend and frontend code
3. independent deployment of generated business systems
4. enterprise-style authentication and permission foundation

## 4. Overall Architecture

The project contains two independent systems:

### 4.1 Low-Code Admin Platform

- role: super administrator platform
- responsibilities:
  - table design
  - field configuration
  - RBAC
  - code generation
  - export and publish record

### 4.2 Business System

- role: generated runtime system
- responsibilities:
  - user registration and login
  - business operation
  - admin review
  - business data management

### 4.3 Independent Deployment Design

- low-code platform database: `lowcode_engine`
- business system database: `business_system`
- no runtime cross-database dependency
- generated code is exported to the business system project directory

This is one of the project highlights.

## 5. Technology Stack

### Backend

- Spring Boot
- MyBatis-Plus
- MySQL
- Redis
- JWT

### Frontend

- Vue 3
- Vite
- TypeScript
- Element Plus
- Pinia

## 6. Core Functional Modules

### 6.1 Low-Code Platform

1. administrator login
2. RBAC basic query
3. application management
4. table design
5. field configuration
6. SQL/Java/Vue code preview
7. export to business system project
8. publish record management

### 6.2 Business System

1. user registration/login
2. business admin login
3. function item management module
4. user-side feature display

## 7. Database Design Highlights

1. two independent databases are used
2. metadata tables and business tables are separated
3. generated tables are placed only in the business database
4. authentication data and session data are isolated by system

## 8. Authentication Design

Both systems use:

- JWT as request token
- Redis as session cache
- backend interceptor for token validation

Benefits:

1. supports stateless requests
2. supports session expiration control
3. supports independent authentication of multiple systems

## 9. Demonstration Flow

Recommended defense demo sequence:

1. show low-code platform login
2. create an application
3. create a business table and fields
4. preview generated SQL and code
5. export generated files into the business system directory
6. show business system user registration and login
7. show user-side feature center
8. login as business admin
9. create or edit a function item and show it on the user side

## 10. Project Highlights

1. platform and business system are completely separated
2. database ownership is clear
3. low-code metadata can drive SQL, backend, and frontend generation
4. business system remains runnable even when the platform is offline
5. full-stack architecture is complete and suitable for graduation defense

## 11. Future Optimization

1. add dynamic menu and button permission control
2. support more template types
3. support zip package download
4. support online template editing
5. support more complex workflows and approval chains
