import { useState } from "react";
import Dashboard from "./pages/Dashboard";
import Billing from "./pages/Billing";
import Products from "./pages/Products";
import Customers from "./pages/Customers";
import Sales from "./pages/Sales";

const pages = {
  dashboard: "Dashboard",
  billing: "Billing",
  products: "Products",
  customers: "Customers",
  sales: "Sales History"
};

function App() {
  const [activePage, setActivePage] = useState("dashboard");

  const renderPage = () => {
    switch (activePage) {
      case "billing": return <Billing />;
      case "products": return <Products />;
      case "customers": return <Customers />;
      case "sales": return <Sales />;
      default: return <Dashboard />;
    }
  };

  return (
    <div className="app">
      <aside className="sidebar">
        <div className="brand">
          <div className="brand-icon">P</div>
          <div>
            <h1>POS SYSTEM</h1>
            <span>Point of Sale</span>
          </div>
        </div>

        <nav>
          {Object.entries(pages).map(([key, label]) => (
            <button
              key={key}
              className={`nav-item ${activePage === key ? "active" : ""}`}
              onClick={() => setActivePage(key)}
            >
              <span>
                {key === "dashboard" ? "▦" :
                 key === "billing" ? "🛒" :
                 key === "products" ? "📦" :
                 key === "customers" ? "👥" : "🧾"}
              </span>
              {label}
            </button>
          ))}
        </nav>

        <div className="sidebar-footer">
          <span>Backend</span>
          <strong>localhost:3030</strong>
        </div>
      </aside>

      <main className="main">
        <header className="topbar">
          <div>
            <h2>{pages[activePage]}</h2>
            <p>Manage your store from one place</p>
          </div>
          <div className="status">
            <span className="status-dot"></span>
            API Connected
          </div>
        </header>

        <section className="content">
          {renderPage()}
        </section>
      </main>
    </div>
  );
}

export default App;