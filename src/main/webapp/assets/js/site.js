function ratingStars(value) {
    const safeValue = Math.max(0, Math.min(5, Math.round(value)));
    let stars = "";
    for (let i = 1; i <= 5; i++) {
        stars += i <= safeValue ? "★" : "☆";
    }
    return stars;
}

document.querySelectorAll("[data-rating]").forEach(function (el) {
    const value = Number(el.getAttribute("data-rating") || "0");
    el.textContent = ratingStars(value) + " " + value.toFixed(1);
});
