import { useEffect, useState } from "react";
import { api } from "../api";

export default function Customers() {
  const [customers, setCustomers] = useState([]);
  const [error, setError] = useState("");

  useEffect(() => {
    api.customers()
      .then(data => setCustomers(Array.isArray(data) ? data : data.content || []))
      .catch(e => setError(e.message));
  }, []);

  return (
    <div>
      <div className="page-heading">
        <div><h3>Customers</h3><p>Registered customers</p></div>
      </div>

      {error && <div className="error-box">{error}</div>}

      <div className="table-card">
        <table>
          <thead>
            <tr><th>ID</th><th>Name</th><th>Phone</th><th>Email</th></tr>
          </thead>
          <tbody>
            {customers.map(c => (
              <tr key={c.id}>
                <td>{c.id}</td>
                <td>{c.name}</td>
                <td>{c.phone || "-"}</td>
                <td>{c.email || "-"}</td>
              </tr>
            ))}
          </tbody>
        </table>
        {customers.length === 0 && <div className="empty">No customers found.</div>}
      </div>
    </div>
  );
}