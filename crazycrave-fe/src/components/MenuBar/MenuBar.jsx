import { useEffect, useState } from "react";

const MenuBar = () => {
  const [isToggled, setIsToggled] = useState(
    localStorage.getItem("sb|sidebar-toggle") === "true"
  );

  useEffect(() => {
    document.body.classList.toggle("sb-sidenav-toggled", isToggled);
    localStorage.setItem("sb|sidebar-toggle", isToggled);
  }, [isToggled]);

  return (
    <nav className="navbar navbar-expand-lg navbar-light bg-light border-bottom">
      <div className="container-fluid">
        <button
          className="btn btn-primary"
          onClick={() => setIsToggled(prev => !prev)}
        >
          Toggle Menu
        </button>

        <button
          className="navbar-toggler"
          type="button"
          data-bs-toggle="collapse"
          data-bs-target="#navbarSupportedContent"
          aria-controls="navbarSupportedContent"
          aria-expanded="false"
          aria-label="Toggle navigation"
        >
          <span className="navbar-toggler-icon"></span>
        </button>
      </div>
    </nav>
  );
};

export default MenuBar;
