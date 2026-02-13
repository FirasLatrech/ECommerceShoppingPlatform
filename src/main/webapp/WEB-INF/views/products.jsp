<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>ShopFlow | Products</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/site.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark main-nav">
    <div class="container py-1">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">SHOPFLOW</a>
        <div class="ms-auto nav-actions">
            <a class="btn btn-sm btn-light" href="${pageContext.request.contextPath}/home">Home</a>
            <a class="btn btn-sm btn-warning" href="${pageContext.request.contextPath}/cart">Cart (${cartItemsCount})</a>
        </div>
    </div>
</nav>

<main class="container py-4 app-main">
    <div class="row g-4">
        <div class="col-12 col-lg-3">
            <div class="panel p-3 filter-panel">
                <h5 class="mb-1">Filter Products</h5>
                <p class="small-muted mb-3">Use filters to narrow the catalog.</p>
                <form method="get" action="${pageContext.request.contextPath}/products" class="d-grid gap-2">
                    <input type="text" class="form-control" name="q" placeholder="Search by name..." value="${q}">
                    <select class="form-select" name="categoryId">
                        <option value="">All categories</option>
                        <c:forEach var="category" items="${categories}">
                            <option value="${category.id}" ${category.id == categoryId ? 'selected' : ''}>
                                    ${category.name}
                            </option>
                        </c:forEach>
                    </select>
                    <input type="number" class="form-control" step="0.01" min="0" name="minPrice"
                           placeholder="Min price" value="${minPrice}">
                    <input type="number" class="form-control" step="0.01" min="0" name="maxPrice"
                           placeholder="Max price" value="${maxPrice}">
                    <input type="number" class="form-control" step="0.1" min="0" max="5" name="minRating"
                           placeholder="Min rating" value="${minRating}">
                    <select class="form-select" name="sort">
                        <option value="">Newest first</option>
                        <option value="priceAsc" ${sort == 'priceAsc' ? 'selected' : ''}>Price low to high</option>
                        <option value="priceDesc" ${sort == 'priceDesc' ? 'selected' : ''}>Price high to low</option>
                        <option value="ratingDesc" ${sort == 'ratingDesc' ? 'selected' : ''}>Top rated</option>
                        <option value="nameAsc" ${sort == 'nameAsc' ? 'selected' : ''}>Name A-Z</option>
                    </select>
                    <button class="btn btn-success" type="submit">Apply Filters</button>
                    <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/products">Reset</a>
                </form>
            </div>
        </div>

        <div class="col-12 col-lg-9">
            <div class="d-flex justify-content-between align-items-end mb-3">
                <div>
                    <h2 class="section-title">Product Catalog</h2>
                    <p class="section-caption mb-0">${result.totalItems} product(s) found</p>
                </div>
            </div>

            <c:if test="${empty result.items}">
                <div class="empty-state">
                    <h5 class="mb-2">No products found</h5>
                    <p class="small-muted mb-0">Try changing your search text or removing some filters.</p>
                </div>
            </c:if>

            <div class="row g-3 stagger">
                <c:forEach var="product" items="${result.items}">
                    <div class="col-12 col-md-6">
                        <div class="product-card">
                            <img class="product-image" src="${product.imageUrl}" alt="${product.name}">
                            <div class="p-3 product-body">
                                <h3 class="product-title">${product.name}</h3>
                                <p class="small-muted mb-0">${product.category.name}</p>
                                <p class="small-muted">${product.description}</p>
                                <div class="rating-stars" data-rating="${product.rating}"></div>
                                <div class="d-flex justify-content-between align-items-center">
                                    <span class="price-tag">$${product.price}</span>
                                    <span class="badge ${product.stock <= 5 ? 'badge-stock-low' : 'badge-stock-ok'}">
                                        Stock ${product.stock}
                                    </span>
                                </div>
                                <div class="d-flex gap-2 mt-2">
                                    <a class="btn btn-sm btn-outline-secondary"
                                       href="${pageContext.request.contextPath}/product?id=${product.id}">
                                        View Details
                                    </a>
                                    <form action="${pageContext.request.contextPath}/cart" method="post">
                                        <input type="hidden" name="action" value="add">
                                        <input type="hidden" name="productId" value="${product.id}">
                                        <input type="hidden" name="quantity" value="1">
                                        <button class="btn btn-sm btn-success" type="submit">Add to Cart</button>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>

            <c:if test="${result.totalPages > 1}">
                <nav class="mt-4">
                    <ul class="pagination">
                        <li class="page-item ${result.page <= 1 ? 'disabled' : ''}">
                            <a class="page-link"
                               href="${pageContext.request.contextPath}/products?page=${result.page - 1}&size=${result.size}&q=${q}&categoryId=${categoryId}&minPrice=${minPrice}&maxPrice=${maxPrice}&minRating=${minRating}&sort=${sort}">
                                Previous
                            </a>
                        </li>
                        <c:forEach begin="1" end="${result.totalPages}" var="p">
                            <li class="page-item ${p == result.page ? 'active' : ''}">
                                <a class="page-link"
                                   href="${pageContext.request.contextPath}/products?page=${p}&size=${result.size}&q=${q}&categoryId=${categoryId}&minPrice=${minPrice}&maxPrice=${maxPrice}&minRating=${minRating}&sort=${sort}">
                                        ${p}
                                </a>
                            </li>
                        </c:forEach>
                        <li class="page-item ${result.page >= result.totalPages ? 'disabled' : ''}">
                            <a class="page-link"
                               href="${pageContext.request.contextPath}/products?page=${result.page + 1}&size=${result.size}&q=${q}&categoryId=${categoryId}&minPrice=${minPrice}&maxPrice=${maxPrice}&minRating=${minRating}&sort=${sort}">
                                Next
                            </a>
                        </li>
                    </ul>
                </nav>
            </c:if>
        </div>
    </div>
</main>

<script src="${pageContext.request.contextPath}/assets/js/site.js"></script>
</body>
</html>
