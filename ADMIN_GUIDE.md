# Admin Guide

## Access Admin Pages

- Product management: `http://localhost:8080/ECommerceShoppingPlatform/admin/products.xhtml`
- Order management: `http://localhost:8080/ECommerceShoppingPlatform/admin/orders.xhtml`

## 1. Product Management

Page: `admin/products.xhtml`

Features:

- Add new product
- Edit existing product
- Delete product
- Assign product category
- Manage stock, SKU, price, image URL, rating

How to use:

1. Open **Product Management**
2. Fill product form and select category
3. Click **Save**
4. To edit, click **Edit** on a row, update fields, then **Save**
5. To delete, click **Delete**

## 2. Order Management

Page: `admin/orders.xhtml`

Features:

- View all orders
- View order items
- Update order status (`PENDING`, `PAID`, `PROCESSING`, `SHIPPED`, `DELIVERED`, `CANCELLED`)

How to use:

1. Open **Order Management Dashboard**
2. Locate order row
3. Change status from dropdown
4. Click **Save**

## Notes

- Inventory stock is reduced automatically when an order is created.
- If stock is insufficient, checkout/order creation is blocked with a validation error.
- Sample data loads automatically on first startup when categories are empty.
