import { useEffect, useState } from "react";
import { api } from "../api";

function StatCard({ title, value, icon }) {
  return (
    <div className="stat-card">
      <div className="stat-icon">{icon}</div>
      <div>
        <p>{title}</p>
        <h3>{value}</h3>
      </div>
    </div>
  );
}

export default function Dashboard() {
  const [data, setData] = useState(null);
  const [error, setError] = useState("");

  useEffect(() => {
    api.dashboard().then(setData).catch(e => setError(e.message));
  }, []);

  if (error) return <div className="error-box">{error}</div>;
  if (!data) return <div className="loading">Loading dashboard...</div>;

  return (
    <div>
      <div className="page-heading">
        <div>
          <h3>Store Overview</h3>
          <p>Live statistics from your Spring Boot backend</p>
        </div>
      </div>

      <div className="stats-grid">
        <StatCard title="Total Products" value={data.totalProducts} icon="📦" />
        <StatCard title="Total Customers" value={data.totalCustomers} icon="👥" />
        <StatCard title="Total Sales" value={data.totalSales} icon="🧾" />
        <StatCard title="Total Revenue" value={`₹${Number(data.totalRevenue || 0).toFixed(2)}`} icon="💰" />
        <StatCard title="Today's Sales" value={`₹${Number(data.todaySales || 0).toFixed(2)}`} icon="📈" />
        <StatCard title="Today's Orders" value={data.todayOrders} icon="🛍️" />
        <StatCard title="Low Stock" value={data.lowStockProducts} icon="⚠️" />
      </div>
    </div>
  );
}