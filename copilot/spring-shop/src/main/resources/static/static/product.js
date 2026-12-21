const api = "/api/v1";
const productDetail = document.querySelector("#product-detail");
const toast = document.querySelector("#toast");
const productId = Number(window.location.pathname.split("/").filter(Boolean).pop());

const productImages = {
  1: "/static/images/headphones.svg",
  2: "/static/images/mug.svg",
  3: "/static/images/notebook.svg",
  4: "/static/images/watch.svg",
  5: "/static/images/camera.svg",
  6: "/static/images/backpack.svg",
  7: "/static/images/bottle.svg",
  8: "/static/images/keyboard.svg",
  9: "/static/images/lamp.svg",
  10: "/static/images/plant.svg",
  11: "/static/images/sunglasses.svg",
  12: "/static/images/speaker.svg",
  13: "/static/images/tote.svg",
};

async function apiRequest(path, options = {}) {
  const response = await fetch(`${api}${path}`, {
    headers: { "Content-Type": "application/json", ...options.headers },
    ...options,
  });
  if (!response.ok) {
    const body = await response.json().catch(() => ({}));
    throw new Error(body.detail || "Unable to load product");
  }
  return response.json();
}

function escapeHtml(value) {
  const element = document.createElement("div");
  element.textContent = value;
  return element.innerHTML;
}

function showToast(message) {
  toast.textContent = message;
  toast.classList.add("visible");
  window.setTimeout(() => toast.classList.remove("visible"), 2400);
}

async function addToCart() {
  try {
    await apiRequest("/cart/items", {
      method: "POST",
      body: JSON.stringify({ product_id: productId, quantity: 1 }),
    });
    showToast("Added to your cart");
  } catch (error) {
    showToast(error.message);
  }
}

async function loadProduct() {
  try {
    const product = await apiRequest(`/products/${productId}`);
    document.title = `${product.name} | Simple Shop`;
    const specs = Object.entries(product.specifications)
      .map(
        ([label, value]) => `
          <div class="specification">
            <dt>${escapeHtml(label)}</dt>
            <dd>${escapeHtml(value)}</dd>
          </div>
        `,
      )
      .join("");

    productDetail.innerHTML = `
      <section class="detail-visual">
        <img src="${productImages[product.id] || "/static/images/notebook.svg"}"
          alt="${escapeHtml(product.name)}" />
      </section>
      <section class="detail-copy">
        <p class="eyebrow">Simple Shop selection</p>
        <h1>${escapeHtml(product.name)}</h1>
        <p class="detail-description">${escapeHtml(product.long_description || product.description)}</p>
        <div class="detail-price-row">
          <strong>$${product.price.toFixed(2)}</strong>
          <span>${product.stock} in stock</span>
        </div>
        <button id="detail-add-button" class="primary-button" type="button"
          ${product.stock === 0 ? "disabled" : ""}>
          ${product.stock === 0 ? "Sold out" : "Add to cart"}
        </button>
        <div class="specifications">
          <h2>Specifications</h2>
          <dl>${specs}</dl>
        </div>
      </section>
    `;
    document.querySelector("#detail-add-button").addEventListener("click", addToCart);
  } catch (error) {
    productDetail.innerHTML = `
      <section class="detail-error">
        <p class="eyebrow">Product unavailable</p>
        <h1>We could not find this item.</h1>
        <a class="back-link" href="/">Browse the collection</a>
      </section>
    `;
    showToast(error.message);
  }
}

loadProduct();
