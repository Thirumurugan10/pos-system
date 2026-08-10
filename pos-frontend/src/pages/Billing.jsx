import { useEffect, useMemo, useState } from "react";
import { api } from "../api";

export default function Billing() {
  const [products, setProducts] = useState([]);
  const [customers, setCustomers] = useState([]);
  const [customerId, setCustomerId] = useState("");
  const [paymentMethod, setPaymentMethod] = useState("CASH");
  const [cart, setCart] = useState([]);
  const [search, setSearch] = useState("");
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");

  useEffect(() => {
    Promise.all([api.products(), api.customers()])
      .then(([p, c]) => {
        setProducts(Array.isArray(p) ? p : p.content || []);
        setCustomers(Array.isArray(c) ? c : c.content || []);
      })
      .catch(e => setError(e.message));
  }, []);

  const results = products.filter(p =>
    `${p.name} ${p.barcode}`.toLowerCase().includes(search.toLowerCase())
  ).slice(0, 8);

  const total = useMemo(
    () => cart.reduce((sum, item) => sum + Number(item.price) * item.quantity, 0),
    [cart]
  );

  const addToCart = (product) => {
    setError("");
    setMessage("");
    setCart(current => {
      const found = current.find(i => i.productId === product.id);
      if (found) {
        if (found.quantity >= product.stock) return current;
        return current.map(i => i.productId === product.id ? {...i, quantity: i.quantity + 1} : i);
      }
      return [...current, {
        productId: product.id,
        productName: product.name,
        price: Number(product.price),
        stock: product.stock,
        quantity: 1
      }];
    });
    setSearch("");
  };

  const changeQty = (productId, delta) => {
    setCart(current => current
      .map(i => i.productId === productId
        ? {...i, quantity: Math.max(1, Math.min(i.stock, i.quantity + delta))}
        : i)
    );
  };

  const remove = (productId) => setCart(current => current.filter(i => i.productId !== productId));

  const completeSale = async () => {
    setError("");
    setMessage("");

    if (!customerId) return setError("Select a customer.");
    if (!cart.length) return setError("Add at least one product.");

    setLoading(true);
    try {
      const sale = await api.createSale({
        customerId: Number(customerId),
        paymentMethod,
        items: cart.map(i => ({ productId: i.productId, quantity: i.quantity }))
      });

      setMessage(`Sale #${sale.saleId} created successfully. Total ₹${Number(sale.totalAmount).toFixed(2)}`);
      setCart([]);
      setCustomerId("");
      const p = await api.products();
      setProducts(Array.isArray(p) ? p : p.content || []);
    } catch (e) {
      setError(e.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div>
      <div className="page-heading">
        <div><h3>Billing</h3><p>Create a new sale and reduce stock automatically</p></div>
      </div>

      {error && <div className="error-box">{error}</div>}
      {message && <div className="success-box">{message}</div>}

      <div className="billing-grid">
        <div className="panel">
          <h4>Find Product</h4>
          <input className="search" placeholder="Search name or barcode..." value={search} onChange={e => setSearch(e.target.value)} />

          <div className="product-results">
            {results.map(p => (
              <button className="product-result" key={p.id} onClick={() => addToCart(p)} disabled={p.stock <= 0}>
                <span><strong>{p.name}</strong><small>{p.barcode} · Stock {p.stock}</small></span>
                <strong>₹{Number(p.price).toFixed(2)}</strong>
              </button>
            ))}
          </div>
        </div>

        <div className="panel">
          <h4>Cart</h4>

          {cart.length === 0 ? (
            <div className="empty">Cart is empty.</div>
          ) : (
            <div className="cart-list">
              {cart.map(item => (
                <div className="cart-item" key={item.productId}>
                  <div>
                    <strong>{item.productName}</strong>
                    <small>₹{item.price.toFixed(2)} each</small>
                  </div>
                  <div className="qty">
                    <button onClick={() => changeQty(item.productId, -1)}>−</button>
                    <span>{item.quantity}</span>
                    <button onClick={() => changeQty(item.productId, 1)}>+</button>
                  </div>
                  <strong>₹{(item.price * item.quantity).toFixed(2)}</strong>
                  <button className="remove" onClick={() => remove(item.productId)}>×</button>
                </div>
              ))}
            </div>
          )}

          <div className="checkout">
            <label>Customer</label>
            <select value={customerId} onChange={e => setCustomerId(e.target.value)}>
              <option value="">Select customer</option>
              {customers.map(c => <option key={c.id} value={c.id}>{c.name} (#{c.id})</option>)}
            </select>

            <label>Payment Method</label>
            <div className="payment-buttons">
              {["CASH", "CARD", "UPI"].map(method => (
                <button key={method} className={paymentMethod === method ? "payment active" : "payment"} onClick={() => setPaymentMethod(method)}>
                  {method}
                </button>
              ))}
            </div>

            <div className="total-row">
              <span>Total</span>
              <strong>₹{total.toFixed(2)}</strong>
            </div>

            <button className="complete-button" onClick={completeSale} disabled={loading || !cart.length}>
              {loading ? "Processing..." : "Complete Sale"}
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}