# Demo Script

## 1. Opening

My graduation project is composed of two independent systems:

1. a low-code super administrator platform
2. a generated business system

The low-code platform is responsible for metadata management and code generation.
The business system is responsible for actual business operation and can run independently.

## 2. Highlight First

The most important highlight is:

The low-code platform database and the business system database are fully separated.
The business system does not rely on the low-code platform during runtime.

## 3. Demo Steps

### Step 1: Login to Low-Code Platform

Use the super admin account to enter the platform.

Focus points:

- JWT + Redis authentication
- admin console layout

### Step 2: Create an Application

Open application management and create one application.

Focus points:

- project-level metadata management
- backend package and module configuration

### Step 3: Design a Table

Open table design and create a table such as leave application.

Focus points:

- table name
- business name
- class name
- field configuration
- form/list/query display strategy

### Step 4: Preview Generated Code

Open generator preview and show:

- create table SQL
- Java backend code
- Vue page code

Focus points:

- one metadata source drives multi-end code generation

### Step 5: Export to Business System

Click export and explain that files are written into the independent business system project.

Focus points:

- source export
- independent deployment

### Step 6: Show Business User Flow

Open the business system user frontend:

1. register user
2. login
3. open the feature center and view business function items

Focus points:

- user-side business operation
- data persisted into business database

### Step 7: Show Admin Function Management Flow

Open the business admin frontend:

1. login as admin
2. query all function items
3. create or edit one function item
4. return to the user side to verify the displayed result

Focus points:

- admin-side content/function management
- user/admin dual portal

## 4. Closing Summary

This project completes the full path from metadata definition to business implementation:

1. define business metadata
2. generate SQL and source code
3. export to independent business system
4. run business process in a separate system

This proves the feasibility of the low-code approach in small and medium business scenarios.
