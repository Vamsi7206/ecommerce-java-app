fetch("http://localhost:8080/ecommerce/products")
  .then(res => res.json())
  .then(products => {
    const list = document.getElementById("product-list");
    products.forEach(p => {
      const div = document.createElement("div");
      div.className = "product";
      div.innerHTML = `<h3>${p.name}</h3><p>₹${p.price}</p>
        <button onclick="addToCart(${p.id})">Add to Cart</button>`;
      list.appendChild(div);
    });
  });

function addToCart(productId) {
  fetch("http://localhost:8080/ecommerce/cart", {
    method: "POST",
    headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: "productId=" + productId
  }).then(() => alert("Added to cart!"));
}
