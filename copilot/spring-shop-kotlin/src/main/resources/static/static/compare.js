const api = "/api/v1";
const compareContent = document.querySelector("#compare-content");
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

function escapeHtml(value) {
  const element = document.createElement("div");
  element.textContent = String(value);
  return element.innerHTML;
}

async function loadComparison() {
  const idParam = new URLSearchParams(window.location.search).get("ids");
  const ids = idParam
    ? idParam.split(",").map(Number).filter(Number.isInteger)
    : null;

  if (!ids || ids.length < 2) {
    compareContent.innerHTML = `
      <section class="compare-empty">
        <h2>Select at least two products</h2>
        <p>Choose products from the shop to see them side by side.</p>
        <a class="back-link" href="/">Browse products</a>
      </section>
    `;
    return;
  }

  try {
    const products = await Promise.all(
      ids.map(async (id) => {
        const response = await fetch(`${api}/products/${id}`);
        if (!response.ok) throw new Error(`Product ${id} was not found`);
        return response.json();
      }),
    );

    const specLabels = [
      ...new Set(products.flatMap((product) => Object.keys(product.specifications))),
    ];

    const header = products
      .map(
        (product) => `
          <th scope="col">
            <img src="${productImages[product.id] || "/static/images/notebook.svg"}"
              alt="${escapeHtml(product.name)}" />
            <a href="/products/${product.id}">${escapeHtml(product.name)}</a>
          </th>
        `,
      )
      .join("");

    const rows = [
      ["Price", (product) => `$${product.price.toFixed(2)}`],
      ["Stock", (product) => `${product.stock} available`],
      ["Description", (product) => product.description],
      ...specLabels.map((label) => [
        label,
        (product) => product.specifications[label] || "—",
      ]),
    ]
      .map(
        ([label, getValue]) => `
          <tr>
            <th scope="row">${escapeHtml(label)}</th>
            ${products
              .map((product) => `<td>${escapeHtml(getValue(product))}</td>`)
              .join("")}
          </tr>
        `,
      )
      .join("");

    compareContent.innerHTML = `
      <div class="comparison-scroll">
        <table class="comparison-table">
          <thead><tr><th scope="col">Feature</th>${header}</tr></thead>
          <tbody>${rows}</tbody>
        </table>
      </div>
    `;
  } catch (error) {
    compareContent.innerHTML = `
      <section class="compare-empty">
        <h2>Unable to compare these products</h2>
        <p>${escapeHtml(error.message)}</p>
        <a class="back-link" href="/">Browse products</a>
      </section>
    `;
  }
}

loadComparison();
