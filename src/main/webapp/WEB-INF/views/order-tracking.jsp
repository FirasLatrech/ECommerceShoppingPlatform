<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>ShopFlow | Order Tracking</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/site.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark main-nav">
    <div class="container py-1">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">SHOPFLOW</a>
    </div>
</nav>

<main class="container py-4 app-main">
    <div class="panel p-4 mb-3">
        <p class="hero-note mb-2">Order Confirmed</p>
        <h1 class="h4 mb-2">Thank you. Your order #${order.id} is confirmed.</h1>
        <p class="section-caption mb-0">You can track status updates in real time from this page and your account.</p>
    </div>

    <div class="panel p-3">
        <div class="d-flex justify-content-between align-items-center mb-3">
            <h5 class="mb-0">Order Details</h5>
            <span class="order-status status-${order.status}">${order.status}</span>
        </div>
        <p><strong>User:</strong> ${order.userId}</p>
        <p><strong>Order Date:</strong> ${order.orderDate}</p>
        <p><strong>Shipping Address:</strong> ${order.shippingAddress}</p>

        <div class="table-responsive mt-3">
            <table class="table clean-table">
                <thead>
                <tr>
                    <th>Product</th>
                    <th>Qty</th>
                    <th>Price</th>
                    <th>Line Total</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="item" items="${order.items}">
                    <tr>
                        <td>${item.product.name}</td>
                        <td>${item.quantity}</td>
                        <td>$${item.price}</td>
                        <td>$${item.price * item.quantity}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
        <div class="text-end">
            <h5>Total: $${order.totalAmount}</h5>
        </div>
    </div>

    <div class="mt-3 d-flex gap-2 flex-wrap">
        <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/products">Continue Shopping</a>
        <a class="btn btn-success" href="${pageContext.request.contextPath}/account.xhtml">My Orders</a>
    </div>
</main>
</body>
</html>
