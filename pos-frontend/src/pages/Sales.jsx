import { useEffect, useState } from "react";
import { api } from "../api";

export default function Sales() {
  const [sales, setSales] = useState([]);
  const [error, setError] = useState("");

  useEffect(() => {
    api.sales().then(data => setSales(Array.isArray(data) ? data : data.content || [])).catch(e => setError(e.message));
  }, []);

  const downloadInvoice = async (id) => {
    try {
      const blob = await api.invoicePdf(id);
      const url = URL.createObjectURL(blob);
      const a = document.createElement("a");
      a.href = url;
      a.download = `invoice-${id}.pdf`;
      a.click();
      URL.revokeObjectURL(url);
    } catch (e) {
      alert(e.message);
    }
  };

  return (
    <div>
      <div className="page-heading">
        <div><h3>Sales History</h3><p>Previous completed transactions</p></div>
      </div>

      {error && <div className="error-box">{error}</div>}

      <div className="table-card">
        <table>
          <thead>
            <tr><th>Sale ID</th><th>Customer</th><th>Payment</th><th>Date</th><th>Total</th><th>Invoice</th></tr>
          </thead>
          <tbody>
            {sales.map(s => (
              <tr key={s.saleId}>
                <td>#{s.saleId}</td>
                <td>{s.customerName}</td>
                <td><span className="badge">{s.paymentMethod}</span></td>
                <td>{new Date(s.saleDate).toLocaleString()}</td>
                <td>₹{Number(s.totalAmount).toFixed(2)}</td>
                <td><button className="small-button" onClick={() => downloadInvoice(s.saleId)}>PDF</button></td>
              </tr>
            ))}
          </tbody>
        </table>
        {sales.length === 0 && <div className="empty">No sales found.</div>}
      </div>
    </div>
  );
}