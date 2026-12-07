
import { Link, NavLink, useNavigate } from "react-router-dom";

function Navbar() {
    const navigate = useNavigate();
    const token = localStorage.getItem("token");

    const logout = async () => {
        try {
            const api = (await import("../services/api")).default;
            await api.post("/auth/logout");
        } catch (error) {
            console.error("Logout request failed:", error);
        } finally {
            localStorage.removeItem("token");
            localStorage.removeItem("user");
            navigate("/login");
        }
    };

    return (
        <nav className="navbar navbar-expand-lg bg-white border-bottom sticky-top">
            <div className="container">

                <Link className="navbar-brand fw-bold fs-3" to="/">
                    <span className="brand-color">Mini</span>Job
                </Link>

                <button
                    className="navbar-toggler"
                    type="button"
                    data-bs-toggle="collapse"
                    data-bs-target="#mainNavbar"
                >
                    <span className="navbar-toggler-icon"></span>
                </button>

                <div className="collapse navbar-collapse" id="mainNavbar">

                    <ul className="navbar-nav mx-auto gap-lg-3">
                        <li className="nav-item">
                            <NavLink className="nav-link" to="/">
                                <Homee></Homee>
                            </NavLink>
                        </li>

                        <li className="nav-item">
                            <NavLink className="nav-link" to="/jobs">
                                Find Jobs
                            </NavLink>
                        </li>

                        {token && (
                            <>
                                <li className="nav-item">
                                    <NavLink className="nav-link" to="/my-applications">
                                        My Applications
                                    </NavLink>
                                </li>

                                <li className="nav-item">
                                    <NavLink className="nav-link" to="/profile">
                                        My Profile
                                    </NavLink>
                                </li>
                            </>
                        )}
                    </ul>

                    <div className="d-flex gap-2 mt-3 mt-lg-0">
                        {token ? (
                            <button className="btn btn-outline-danger px-4" onClick={logout}>
                                <i className="bi bi-box-arrow-right me-2"></i>
                                Logout
                            </button>
                        ) : (
                            <>
                                <Link to="/login" className="btn btn-outline-primary px-4">
                                    Login
                                </Link>

                                <Link to="/register" className="btn btn-primary px-4">
                                    Register
                                </Link>
                            </>
                        )}
                    </div>

                </div>
            </div>
        </nav>
    );
}

export default Navbar;
