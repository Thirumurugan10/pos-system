import { useEffect, useState } from "react";
import { api } from "../api";

export default function Products() {
  const [products, setProducts] = useState([]);
  const [lowStock, setLowStock] = useState([]);
  const [search, setSearch] = useState("");
  const [error, setError] = useState("");

  useEffect(() => {
    Promise.all([api.products(), api.lowStock()])
      .then(([all, low]) => {
        setProducts(Array.isArray(all) ? all : all.content || []);
        setLowStock(low || []);
      })
      .catch(e => setError(e.message));
  }, []);

  const filtered = products.filter(p =>
    `${p.name} ${p.barcode} ${p.category}`.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div>
      <div className="page-heading">
        <div>
          <h3>Products</h3>
          <p>Inventory and stock information</p>
        </div>
        <span className="badge warning">Low stock: {lowStock.length}</span>
      </div>

      <input className="search" placeholder="Search product, barcode or category..." value={search} onChange={e => setSearch(e.target.value)} />

      {error && <div className="error-box">{error}</div>}

      <div className="table-card">
        <table>
          <thead>
            <tr><th>Barcode</th><th>Name</th><th>Category</th><th>Price</th><th>Stock</th></tr>
          </thead>
          <tbody>
            {filtered.map(p => (
              <tr key={p.id || p.barcode}>
                <td>{p.barcode}</td>
                <td>{p.name}</td>
                <td>{p.category}</td>
                <td>₹{Number(p.price).toFixed(2)}</td>
                <td><span className={Number(p.stock) < 10 ? "stock low" : "stock"}>{p.stock}</span></td>
              </tr>
            ))}
          </tbody>
        </table>
        {filtered.length === 0 && <div className="empty">No products found.</div>}
      </div>
    </div>
  );
}