const API_BASE_URL = "http://localhost:3030";

async function request(path, options = {}) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    headers: {
      "Content-Type": "application/json",
      ...(options.headers || {})
    },
    ...options
  });

  const contentType = response.headers.get("content-type") || "";

  if (!response.ok) {
    let message = `Request failed: ${response.status}`;
    try {
      if (contentType.includes("application/json")) {
        const data = await response.json();
        message = data.message || data.error || message;
      } else {
        message = await response.text() || message;
      }
    } catch {}
    throw new Error(message);
  }

  if (contentType.includes("application/pdf")) {
    return response.blob();
  }

  if (response.status === 204) return null;
  return response.json();
}

export const api = {
  dashboard: () => request("/dashboard/summary"),

  products: () => request("/products"),
  productPage: (page = 0, size = 20) =>
    request(`/products/page?page=${page}&size=${size}&sort=name,asc`),
  lowStock: () => request("/products/low-stock"),

  customers: () => request("/customers"),

  sales: () => request("/sales"),
  sale: (id) => request(`/sales/${id}`),
  customerSales: (id) => request(`/sales/customer/${id}`),

  createSale: (data) =>
    request("/sales", {
      method: "POST",
      body: JSON.stringify(data)
    }),

  invoice: (saleId) => request(`/invoices/${saleId}`),

  invoicePdf: (saleId) =>
    request(`/invoices/${saleId}/pdf`)
};

export { API_BASE_URL };