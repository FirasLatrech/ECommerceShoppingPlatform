<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>ShopFlow | Cart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/site.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark main-nav">
    <div class="container py-1">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">SHOPFLOW</a>
        <div class="ms-auto nav-actions">
            <a class="btn btn-sm btn-light" href="${pageContext.request.contextPath}/products">Continue Shopping</a>
        </div>
    </div>
</nav>

<main class="container py-4 app-main">
    <div class="mb-3">
        <h1 class="h3 mb-1">Shopping Cart</h1>
        <p class="section-caption mb-0">Review items before checkout.</p>
    </div>

    <c:if test="${not empty param.error}">
        <div class="alert alert-danger">${param.error}</div>
    </c:if>

    <c:if test="${empty cart.items}">
        <div class="empty-state">
            <h5 class="mb-2">Your cart is empty</h5>
            <p class="small-muted mb-3">Add products from the catalog to continue.</p>
            <a class="btn btn-success" href="${pageContext.request.contextPath}/products">Browse Products</a>
        </div>
    </c:if>

    <c:if test="${not empty cart.items}">
        <div class="panel p-3">
            <div class="table-responsive">
                <table class="table align-middle clean-table">
                    <thead>
                    <tr>
                        <th>Product</th>
                        <th>Price</th>
                        <th width="220">Quantity</th>
                        <th>Total</th>
                        <th>Action</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="item" items="${cart.items}">
                        <tr>
                            <td>
                                <div class="d-flex align-items-center gap-2">
                                    <img src="${item.imageUrl}" alt="${item.productName}"
                                         width="58" height="58" class="rounded border object-fit-cover">
                                    <div>${item.productName}</div>
                                </div>
                            </td>
                            <td>$${item.unitPrice}</td>
                            <td>
                                <form class="d-flex gap-2" action="${pageContext.request.contextPath}/cart" method="post">
                                    <input type="hidden" name="action" value="update">
                                    <input type="hidden" name="productId" value="${item.productId}">
                                    <input type="number" name="quantity" min="1" class="form-control form-control-sm" value="${item.quantity}">
                                    <button class="btn btn-sm btn-outline-secondary" type="submit">Update</button>
                                </form>
                            </td>
                            <td>$${item.lineTotal}</td>
                            <td>
                                <form action="${pageContext.request.contextPath}/cart" method="post">
                                    <input type="hidden" name="action" value="remove">
                                    <input type="hidden" name="productId" value="${item.productId}">
                                    <button class="btn btn-sm btn-outline-danger" type="submit">Remove</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>

            <div class="d-flex flex-wrap justify-content-between align-items-center mt-3 gap-2">
                <div class="small-muted">Items: ${cart.totalItems}</div>
                <div class="text-end">
                    <h5 class="mb-2">Total: $${cart.totalAmount}</h5>
                    <a class="btn btn-success" href="${pageContext.request.contextPath}/checkout">Proceed to Checkout</a>
                </div>
            </div>
        </div>
    </c:if>
</main>
</body>
</html>
