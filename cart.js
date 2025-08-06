fetch("http://localhost:8080/ecommerce/cart")
  .then(res => res.json())
  .then(items => {
    const cartDiv = document.getElementById("cart");
    items.forEach(i => {
      const div = document.createElement("div");
      div.innerHTML = `<b>${i.name}</b> - ₹${i.price}`;
      cartDiv.appendChild(div);
    });
  });

function checkout() {
  fetch("http://localhost:8080/ecommerce/checkout", { method: "POST" })
    .then(() => alert("Order placed!"));
}
