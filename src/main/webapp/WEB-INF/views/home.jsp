<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>ShopFlow | Home</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/site.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark main-nav">
    <div class="container py-1">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">SHOPFLOW</a>
        <div class="ms-auto nav-actions">
            <a class="btn btn-sm btn-light" href="${pageContext.request.contextPath}/products">Browse</a>
            <a class="btn btn-sm btn-warning" href="${pageContext.request.contextPath}/cart">Cart (${cartItemsCount})</a>
            <a class="btn btn-sm btn-outline-light" href="${pageContext.request.contextPath}/admin/products.xhtml">Admin</a>
        </div>
    </div>
</nav>

<main class="container py-4 app-main">
    <section class="hero-section mb-4">
        <div class="hero-grid">
            <div>
                <div class="hero-note">E-Commerce Platform</div>
                <h1 class="hero-title">Clean Shopping Experience for Your Final Project Demo</h1>
                <p class="hero-subtitle">
                    Explore products, add items to your cart, checkout in seconds, and track orders with real status updates.
                </p>
                <ul class="feature-list">
                    <li>Search + filters + pagination</li>
                    <li>Session-based cart and checkout flow</li>
                    <li>Admin dashboard with product/order management</li>
                </ul>
                <div class="mt-3 d-flex gap-2 flex-wrap">
                    <a class="btn btn-success" href="${pageContext.request.contextPath}/products">Start Shopping</a>
                    <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/account.xhtml">My Orders</a>
                </div>
            </div>
            <div class="hero-metrics">
                <div class="metric">
                    <span class="metric-label">Featured Products</span>
                    <strong>${fn:length(featuredProducts)}</strong>
                </div>
                <div class="metric">
                    <span class="metric-label">Categories</span>
                    <strong>${fn:length(categories)}</strong>
                </div>
                <div class="metric">
                    <span class="metric-label">Items in Cart</span>
                    <strong>${cartItemsCount}</strong>
                </div>
            </div>
        </div>
    </section>

    <section class="mb-4">
        <div class="mb-3">
            <h2 class="section-title">Shop by Category</h2>
            <p class="section-caption">Jump directly to your preferred product category.</p>
        </div>
        <div class="category-list">
            <c:forEach var="category" items="${categories}">
                <a class="category-pill"
                   href="${pageContext.request.contextPath}/products?categoryId=${category.id}">
                        ${category.name}
                </a>
            </c:forEach>
        </div>
    </section>

    <section>
        <div class="d-flex justify-content-between align-items-center mb-3">
            <div>
                <h2 class="section-title">Featured Products</h2>
                <p class="section-caption">Top-rated items selected for quick preview.</p>
            </div>
            <a href="${pageContext.request.contextPath}/products" class="text-decoration-none small">View full catalog</a>
        </div>
        <div class="row g-3 stagger">
            <c:forEach var="product" items="${featuredProducts}">
                <div class="col-12 col-md-6 col-xl-3">
                    <div class="product-card">
                        <img class="product-image" src="${product.imageUrl}" alt="${product.name}">
                        <div class="p-3 product-body">
                            <h3 class="product-title">${product.name}</h3>
                            <p class="small-muted mb-0">${product.category.name}</p>
                            <div class="rating-stars" data-rating="${product.rating}"></div>
                            <div class="d-flex justify-content-between align-items-center">
                                <span class="price-tag">$${product.price}</span>
                                <span class="badge ${product.stock <= 5 ? 'badge-stock-low' : 'badge-stock-ok'}">
                                    Stock ${product.stock}
                                </span>
                            </div>
                            <div class="d-flex gap-2 mt-2">
                                <a class="btn btn-sm btn-outline-secondary flex-grow-1"
                                   href="${pageContext.request.contextPath}/product?id=${product.id}">
                                    Details
                                </a>
                                <form class="flex-grow-1" action="${pageContext.request.contextPath}/cart" method="post">
                                    <input type="hidden" name="action" value="add">
                                    <input type="hidden" name="productId" value="${product.id}">
                                    <input type="hidden" name="quantity" value="1">
                                    <button class="btn btn-sm btn-success w-100" type="submit">Add</button>
                                </form>
                            </div>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </section>
</main>

<a class="btn btn-warning cart-floating" href="${pageContext.request.contextPath}/cart">Cart (${cartItemsCount})</a>

<script src="${pageContext.request.contextPath}/assets/js/site.js"></script>
</body>
</html>
