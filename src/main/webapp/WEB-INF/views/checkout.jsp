<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>ShopFlow | Checkout</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/site.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark main-nav">
    <div class="container py-1">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">SHOPFLOW</a>
        <div class="ms-auto nav-actions">
            <a class="btn btn-sm btn-light" href="${pageContext.request.contextPath}/cart">Back to Cart</a>
        </div>
    </div>
</nav>

<main class="container py-4 app-main">
    <div class="mb-3">
        <h1 class="h3 mb-1">Checkout</h1>
        <p class="section-caption mb-0">Complete your order with shipping details.</p>
    </div>

    <c:if test="${not empty param.error}">
        <div class="alert alert-danger">${param.error}</div>
    </c:if>

    <c:if test="${empty cart.items}">
        <div class="empty-state">
            Your cart is empty.
            <a href="${pageContext.request.contextPath}/products">Browse products</a>
        </div>
    </c:if>

    <c:if test="${not empty cart.items}">
        <div class="row g-4">
            <div class="col-12 col-lg-7">
                <div class="panel p-3">
                    <h5 class="mb-3">Shipping Information</h5>
                    <form action="${pageContext.request.contextPath}/checkout" method="post" class="d-grid gap-3">
                        <div>
                            <label class="form-label">User ID</label>
                            <input class="form-control" name="userId" value="guest-user" required>
                        </div>
                        <div>
                            <label class="form-label">Shipping Address</label>
                            <textarea class="form-control" name="shippingAddress" rows="4" required></textarea>
                        </div>
                        <button class="btn btn-success" type="submit">Place Order</button>
                    </form>
                </div>
            </div>

            <div class="col-12 col-lg-5">
                <div class="panel p-3">
                    <h5 class="mb-3">Order Summary</h5>
                    <ul class="list-group list-group-flush mb-3">
                        <c:forEach var="item" items="${cart.items}">
                            <li class="list-group-item d-flex justify-content-between">
                                <span>${item.productName} x ${item.quantity}</span>
                                <strong>$${item.lineTotal}</strong>
                            </li>
                        </c:forEach>
                    </ul>
                    <div class="d-flex justify-content-between">
                        <span>Total items:</span>
                        <strong>${cart.totalItems}</strong>
                    </div>
                    <div class="d-flex justify-content-between">
                        <span>Total amount:</span>
                        <strong>$${cart.totalAmount}</strong>
                    </div>
                </div>
            </div>
        </div>
    </c:if>
</main>
</body>
</html>
