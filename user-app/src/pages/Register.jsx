
import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import api from "../services/api";

function Register() {
    const navigate = useNavigate();

    const [form, setForm] = useState({
        fullName: "",
        email: "",
        password: "",
        location: "",
        skills: ""
    });

    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError("");

        if (form.password.length < 8) {
            setError("Password must contain at least 8 characters.");
            return;
        }

        setLoading(true);

        try {
            await api.post("/auth/register", form);
            navigate("/login", {
                state: { message: "Registration successful. Please login." }
            });
        } catch (err) {
            setError(err.response?.data?.message || "Registration failed. Please try again.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <section className="auth-section">
            <div className="container">
                <div className="auth-card">

                    <div className="text-center mb-4">
                        <div className="auth-icon">
                            <i className="bi bi-person-plus"></i>
                        </div>

                        <h2>Create Account</h2>
                        <p className="text-muted">Join MiniJob and find your next opportunity</p>
                    </div>

                    {error && <div className="alert alert-danger">{error}</div>}

                    <form onSubmit={handleSubmit}>

                        <div className="mb-3">
                            <label className="form-label">Full Name</label>
                            <input
                                type="text"
                                name="fullName"
                                className="form-control"
                                value={form.fullName}
                                onChange={handleChange}
                                placeholder="Enter your full name"
                                required
                            />
                        </div>

                        <div className="mb-3">
                            <label className="form-label">Email Address</label>
                            <input
                                type="email"
                                name="email"
                                className="form-control"
                                value={form.email}
                                onChange={handleChange}
                                placeholder="Enter your email"
                                required
                            />
                        </div>

                        <div className="mb-3">
                            <label className="form-label">Password</label>
                            <input
                                type="password"
                                name="password"
                                className="form-control"
                                value={form.password}
                                onChange={handleChange}
                                placeholder="Minimum 8 characters"
                                minLength="8"
                                required
                            />
                        </div>

                        <div className="mb-3">
                            <label className="form-label">Location</label>
                            <input
                                type="text"
                                name="location"
                                className="form-control"
                                value={form.location}
                                onChange={handleChange}
                                placeholder="Enter your location"
                            />
                        </div>

                        <div className="mb-3">
                            <label className="form-label">Skills</label>
                            <textarea
                                name="skills"
                                className="form-control"
                                rows="3"
                                value={form.skills}
                                onChange={handleChange}
                                placeholder="Example: Java, React, HTML, CSS"
                            />
                        </div>

                        <button className="btn btn-primary w-100 py-2" disabled={loading}>
                            {loading ? "Creating Account..." : "Register"}
                        </button>

                    </form>

                    <p className="text-center mt-4 mb-0">
                        Already have an account?
                        <Link to="/login" className="ms-1">Login</Link>
                    </p>

                </div>
            </div>
        </section>
    );
}

export default Register;
