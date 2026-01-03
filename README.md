# Stock Management System

A robust and production-ready inventory solution developed in Java using Swing and SQLite. This system allows businesses to track products, manage stock levels, and generate inventory reports.

## Features
- **Secure Authentication**: Login system for authorized personnel.
- **Inventory Control**: Full CRUD support for products (Name, Description, Category, Price, Quantity, Supplier).
- **Search & Filter**: Quickly find products by name, category, or supplier.
- **Dynamic Reports**: Overview of total unique products, total stock value, and low stock alerts.
- **Modular Design**: Built with a clear separation of concerns using Model-View-Service architecture.

## Getting Started
1. Open the project in **NetBeans IDE**.
2. Ensure the `sqlite-jdbc` library is added to your project dependencies.
3. Run `StockManagementSystem.java`.

## Default Credentials
- **Username**: `admin`
- **Password**: `admin123`

## Technical Details
- **Frontend**: Java Swing (Manual layouts for clean code)
- **Backend**: SQLite (Persistent local storage)
- **Pattern**: Service-based architecture
