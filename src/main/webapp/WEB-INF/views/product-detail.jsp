<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>ShopFlow | ${product.name}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/site.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark main-nav">
    <div class="container py-1">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">SHOPFLOW</a>
        <div class="ms-auto nav-actions">
            <a class="btn btn-sm btn-light" href="${pageContext.request.contextPath}/products">Back</a>
            <a class="btn btn-sm btn-warning" href="${pageContext.request.contextPath}/cart">Cart (${cartItemsCount})</a>
        </div>
    </div>
</nav>

<main class="container py-4 app-main">
    <div class="row g-4">
        <div class="col-12 col-lg-6">
            <div class="panel p-2">
                <img src="${product.imageUrl}" alt="${product.name}" class="img-fluid rounded-4">
            </div>
        </div>
        <div class="col-12 col-lg-6">
            <div class="panel p-4">
                <p class="hero-note mb-2">Product Detail</p>
                <h1 class="h3 mb-1">${product.name}</h1>
                <p class="small-muted mb-2">${product.category.name}</p>
                <div class="rating-stars mb-2" data-rating="${product.rating}"></div>
                <h4 class="price-tag mb-3">$${product.price}</h4>
                <p class="mb-2">${product.description}</p>
                <p class="small-muted mb-2">SKU: ${product.sku}</p>
                <p>
                    <span class="badge ${product.stock <= 5 ? 'badge-stock-low' : 'badge-stock-ok'}">
                        <c:choose>
                            <c:when test="${product.stock > 0}">In Stock: ${product.stock}</c:when>
                            <c:otherwise>Out of Stock</c:otherwise>
                        </c:choose>
                    </span>
                </p>

                <c:if test="${product.stock > 0}">
                    <form class="row g-2 align-items-end mt-2" action="${pageContext.request.contextPath}/cart" method="post">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="productId" value="${product.id}">
                        <div class="col-4">
                            <label class="form-label">Quantity</label>
                            <input class="form-control" type="number" name="quantity" min="1" max="${product.stock}" value="1">
                        </div>
                        <div class="col-8">
                            <button class="btn btn-success w-100" type="submit">Add to Cart</button>
                        </div>
                    </form>
                </c:if>
            </div>
        </div>
    </div>

    <section class="mt-5">
        <div class="mb-3">
            <h2 class="section-title">Customer Reviews</h2>
            <p class="section-caption">Ratings and comments from other buyers.</p>
        </div>
        <c:if test="${empty reviews}">
            <div class="empty-state">No reviews yet for this product.</div>
        </c:if>
        <div class="d-grid gap-2 stagger">
            <c:forEach var="review" items="${reviews}">
                <div class="review-card p-3">
                    <div class="d-flex justify-content-between">
                        <strong>${review.userId}</strong>
                        <span class="rating-stars" data-rating="${review.rating}"></span>
                    </div>
                    <p class="mb-1 mt-2">${review.comment}</p>
                    <small class="small-muted">${review.createdDate}</small>
                </div>
            </c:forEach>
        </div>
    </section>
</main>

<script src="${pageContext.request.contextPath}/assets/js/site.js"></script>
</body>
</html>
