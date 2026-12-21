const api = "/api/v1";

const productGrid = document.querySelector("#product-grid");
const catalogStatus = document.querySelector("#catalog-status");
const cartPanel = document.querySelector("#cart-panel");
const overlay = document.querySelector("#overlay");
const cartItems = document.querySelector("#cart-items");
const cartCount = document.querySelector("#cart-count");
const cartTotal = document.querySelector("#cart-total");
const checkoutButton = document.querySelector("#checkout-button");
const checkoutDialog = document.querySelector("#checkout-dialog");
const checkoutForm = document.querySelector("#checkout-form");
const toast = document.querySelector("#toast");
const musicButton = document.querySelector("#music-button");
const musicLabel = document.querySelector("#music-label");
const compareTray = document.querySelector("#compare-tray");
const compareCount = document.querySelector("#compare-count");
const compareButton = document.querySelector("#compare-button");
const clearCompare = document.querySelector("#clear-compare");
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

let audioContext;
let musicGain;
let musicTimer;
let musicPlaying = false;
let compareIds = new Set(
  JSON.parse(window.sessionStorage.getItem("compareIds") || "[]"),
);

function updateCompareTray() {
  const ids = [...compareIds];
  compareCount.textContent = `${ids.length} selected`;
  compareTray.classList.toggle("visible", ids.length > 0);
  compareButton.classList.toggle("disabled", ids.length < 2);
  compareButton.setAttribute("aria-disabled", String(ids.length < 2));
  compareButton.href = `/compare?ids=${ids.join(",")}`;
  window.sessionStorage.setItem("compareIds", JSON.stringify(ids));

  document.querySelectorAll("[data-compare-id]").forEach((button) => {
    const selected = compareIds.has(Number(button.dataset.compareId));
    button.classList.toggle("selected", selected);
    button.textContent = selected ? "Added to compare" : "Compare";
    button.setAttribute("aria-pressed", String(selected));
  });
}

function toggleCompare(productId) {
  if (compareIds.has(productId)) {
    compareIds.delete(productId);
  } else {
    compareIds.add(productId);
  }
  updateCompareTray();
}

function startAmbientMusic() {
  if (!audioContext) audioContext = new AudioContext();
  musicGain = audioContext.createGain();
  musicGain.gain.setValueAtTime(0.0001, audioContext.currentTime);
  musicGain.gain.exponentialRampToValueAtTime(0.055, audioContext.currentTime + 1.2);
  musicGain.connect(audioContext.destination);

  const notes = [261.63, 329.63, 392, 329.63, 293.66, 349.23, 440, 349.23];
  let noteIndex = 0;

  const playNote = () => {
    const oscillator = audioContext.createOscillator();
    const noteGain = audioContext.createGain();
    oscillator.type = "sine";
    oscillator.frequency.value = notes[noteIndex % notes.length];
    noteGain.gain.setValueAtTime(0.0001, audioContext.currentTime);
    noteGain.gain.exponentialRampToValueAtTime(0.18, audioContext.currentTime + 0.12);
    noteGain.gain.exponentialRampToValueAtTime(0.0001, audioContext.currentTime + 1.8);
    oscillator.connect(noteGain);
    noteGain.connect(musicGain);
    oscillator.start();
    oscillator.stop(audioContext.currentTime + 1.9);
    noteIndex += 1;
  };

  playNote();
  musicTimer = window.setInterval(playNote, 1600);
}

function stopAmbientMusic() {
  window.clearInterval(musicTimer);
  if (musicGain && audioContext) {
    musicGain.gain.cancelScheduledValues(audioContext.currentTime);
    musicGain.gain.setTargetAtTime(0.0001, audioContext.currentTime, 0.12);
  }
}

musicButton.addEventListener("click", async () => {
  musicPlaying = !musicPlaying;
  if (musicPlaying) {
    if (audioContext) await audioContext.resume();
    startAmbientMusic();
    musicLabel.textContent = "Music on";
    musicButton.setAttribute("aria-pressed", "true");
    musicButton.classList.add("playing");
  } else {
    stopAmbientMusic();
    musicLabel.textContent = "Music off";
    musicButton.setAttribute("aria-pressed", "false");
    musicButton.classList.remove("playing");
  }
});

async function apiRequest(path, options = {}) {
  const response = await fetch(`${api}${path}`, {
    headers: { "Content-Type": "application/json", ...options.headers },
    ...options,
  });

  if (!response.ok) {
    const body = await response.json().catch(() => ({}));
    throw new Error(body.detail || "Something went wrong");
  }

  return response.status === 204 ? null : response.json();
}

function showToast(message) {
  toast.textContent = message;
  toast.classList.add("visible");
  window.setTimeout(() => toast.classList.remove("visible"), 2400);
}

function openCart() {
  cartPanel.classList.add("open");
  cartPanel.setAttribute("aria-hidden", "false");
  overlay.classList.add("visible");
}

function closeCart() {
  cartPanel.classList.remove("open");
  cartPanel.setAttribute("aria-hidden", "true");
  overlay.classList.remove("visible");
}

async function loadProducts() {
  try {
    const products = await apiRequest("/products");
    catalogStatus.textContent = `${products.length} products`;
    productGrid.innerHTML = products
      .map(
        (product) => `
          <article class="product-card">
            <a class="product-image-link" href="/products/${product.id}">
              <img class="product-image" src="${productImages[product.id] || "/static/images/notebook.svg"}"
                alt="${escapeHtml(product.name)}" />
            </a>
            <h3><a class="product-title-link" href="/products/${product.id}">${escapeHtml(product.name)}</a></h3>
            <p>${escapeHtml(product.description || "A useful everyday essential.")}</p>
            <p class="stock">${product.stock} in stock</p>
            <div class="product-card-footer">
              <span class="price">$${product.price.toFixed(2)}</span>
              <div class="card-actions">
                <button class="add-button" type="button" data-product-id="${product.id}"
                  ${product.stock === 0 ? "disabled" : ""}>
                  ${product.stock === 0 ? "Sold out" : "Add to cart"}
                </button>
                <button class="compare-button" type="button" data-compare-id="${product.id}"
                  aria-pressed="false">Compare</button>
              </div>
            </div>
          </article>
        `,
      )
      .join("");
  } catch (error) {
    catalogStatus.textContent = "Unable to load products";
    showToast(error.message);
  }
}

async function loadCart() {
  try {
    const cart = await apiRequest("/cart");
    const itemCount = cart.items.reduce((sum, item) => sum + item.quantity, 0);
    cartCount.textContent = itemCount;
    cartTotal.textContent = `$${cart.total.toFixed(2)}`;
    checkoutButton.disabled = cart.items.length === 0;

    cartItems.innerHTML =
      cart.items.length === 0
        ? '<p class="empty-cart">Your cart is empty.</p>'
        : cart.items
            .map(
              (item) => `
                <div class="cart-item">
                  <p class="cart-item-name">${escapeHtml(item.name)}</p>
                  <span>$${item.subtotal.toFixed(2)}</span>
                  <p class="cart-item-meta">${item.quantity} × $${item.unit_price.toFixed(2)}</p>
                  <button class="remove-button" type="button"
                    data-remove-id="${item.product_id}" aria-label="Remove ${escapeHtml(item.name)}">
                    Remove
                  </button>
                </div>
              `,
            )
            .join("");
  } catch (error) {
    showToast(error.message);
  }
}

async function addToCart(productId) {
  try {
    await apiRequest("/cart/items", {
      method: "POST",
      body: JSON.stringify({ product_id: productId, quantity: 1 }),
    });
    await loadCart();
    showToast("Added to your cart");
  } catch (error) {
    showToast(error.message);
  }
}

async function removeFromCart(productId) {
  try {
    await apiRequest(`/cart/items/${productId}`, { method: "DELETE" });
    await loadCart();
  } catch (error) {
    showToast(error.message);
  }
}

function escapeHtml(value) {
  const element = document.createElement("div");
  element.textContent = value;
  return element.innerHTML;
}

productGrid.addEventListener("click", (event) => {
  const button = event.target.closest("[data-product-id]");
  if (button) addToCart(Number(button.dataset.productId));

  const compare = event.target.closest("[data-compare-id]");
  if (compare) toggleCompare(Number(compare.dataset.compareId));
});

compareButton.addEventListener("click", (event) => {
  if (compareIds.size < 2) event.preventDefault();
});

clearCompare.addEventListener("click", () => {
  compareIds.clear();
  updateCompareTray();
});

cartItems.addEventListener("click", (event) => {
  const button = event.target.closest("[data-remove-id]");
  if (button) removeFromCart(Number(button.dataset.removeId));
});

document.querySelector("#cart-button").addEventListener("click", openCart);
document.querySelector("#close-cart").addEventListener("click", closeCart);
overlay.addEventListener("click", closeCart);

checkoutButton.addEventListener("click", () => {
  closeCart();
  checkoutDialog.showModal();
});

document.querySelector("#close-checkout").addEventListener("click", () => {
  checkoutDialog.close();
});

checkoutForm.addEventListener("submit", async (event) => {
  event.preventDefault();
  const payload = Object.fromEntries(new FormData(checkoutForm));

  try {
    const order = await apiRequest("/orders/checkout", {
      method: "POST",
      body: JSON.stringify(payload),
    });
    checkoutDialog.close();
    checkoutForm.reset();
    await Promise.all([loadCart(), loadProducts()]);
    showToast(`Order #${order.id} confirmed`);
  } catch (error) {
    showToast(error.message);
  }
});

Promise.all([loadProducts(), loadCart()]).then(updateCompareTray);
