
import { useEffect, useState } from "react";
import api from "../services/api";

function Profile() {
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);
    const [saving, setSaving] = useState(false);

    const [activeForm, setActiveForm] = useState(null);

    const [message, setMessage] = useState("");
    const [error, setError] = useState("");

    const [form, setForm] = useState({
        fullName: "",
        email: "",
        location: "",
        skills: ""
    });

    const [passwordForm, setPasswordForm] = useState({
        currentPassword: "",
        newPassword: "",
        confirmPassword: ""
    });

    // LOAD PROFILE
    useEffect(() => {
        fetchProfile();
    }, []);

    const fetchProfile = async () => {
        try {
            const response = await api.get("/auth/profile");

            setUser(response.data);

            setForm({
                fullName: response.data.fullName || "",
                email: response.data.email || "",
                location: response.data.location || "",
                skills: response.data.skills || ""
            });
        } catch (err) {
            setError(
                err.response?.data?.detail ||
                "Unable to load your profile."
            );
        } finally {
            setLoading(false);
        }
    };

    // OPEN AND CLOSE FORMS
    const openForm = (formName) => {
        setMessage("");
        setError("");

        setActiveForm(
            activeForm === formName ? null : formName
        );
    };

    // PROFILE INPUT
    const handleProfileChange = (e) => {
        setForm({
            ...form,
            [e.target.name]: e.target.value
        });
    };

    // UPDATE PROFILE
    const handleProfileSubmit = async (e) => {
        e.preventDefault();

        setMessage("");
        setError("");

        try {
            setSaving(true);

            const response = await api.put("/auth/profile", form);

            localStorage.setItem("token", response.data.token);

            setUser(response.data.user);

            setMessage(response.data.message);
            setActiveForm(null);

        } catch (err) {
            setError(
                err.response?.data?.detail ||
                err.response?.data?.message ||
                "Unable to update profile."
            );
        } finally {
            setSaving(false);
        }
    };

    // PASSWORD INPUT
    const handlePasswordChange = (e) => {
        setPasswordForm({
            ...passwordForm,
            [e.target.name]: e.target.value
        });
    };

    // CHANGE PASSWORD
    const handlePasswordSubmit = async (e) => {
        e.preventDefault();

        setMessage("");
        setError("");

        if (passwordForm.newPassword.length < 8) {
            setError("Password must contain at least 8 characters.");
            return;
        }

        if (
            passwordForm.newPassword !==
            passwordForm.confirmPassword
        ) {
            setError("New passwords do not match.");
            return;
        }

        try {
            setSaving(true);

            const response = await api.put(
                "/auth/change-password",
                passwordForm
            );

            localStorage.setItem("token", response.data.token);

            setPasswordForm({
                currentPassword: "",
                newPassword: "",
                confirmPassword: ""
            });

            setMessage(response.data.message);
            setActiveForm(null);

        } catch (err) {
            setError(
                err.response?.data?.detail ||
                err.response?.data?.message ||
                "Unable to change password."
            );
        } finally {
            setSaving(false);
        }
    };

    if (loading) {
        return (
            <div className="container py-5 text-center">
                Loading profile...
            </div>
        );
    }

    if (!user) {
        return (
            <div className="container py-5">
                <div className="alert alert-danger">
                    {error || "Profile not found."}
                </div>
            </div>
        );
    }

    return (
        <section className="jobs-section py-5">
            <div className="container">

                <div className="row justify-content-center">
                    <div className="col-lg-9">

                        {/* PROFILE INFORMATION */}
                        <div className="card border-0 shadow-sm mb-4">
                            <div className="card-body p-4">

                                <div className="text-center mb-4">

                                    <div className="profile-avatar mx-auto">
                                        {user.fullName?.charAt(0)?.toUpperCase() || "U"}
                                    </div>

                                    <h3 className="fw-bold mt-3">
                                        {user.fullName}
                                    </h3>

                                    <span className="badge text-bg-primary">
                                        {user.role}
                                    </span>

                                    <p className="text-muted mt-2">
                                        Manage your MiniJob account
                                    </p>

                                </div>

                                <hr />

                                <div className="row g-4">

                                    <div className="col-md-6">
                                        <label className="text-muted">
                                            Email
                                        </label>
                                        <p className="fw-semibold">
                                            {user.email}
                                        </p>
                                    </div>

                                    <div className="col-md-6">
                                        <label className="text-muted">
                                            Location
                                        </label>
                                        <p className="fw-semibold">
                                            {user.location || "Not provided"}
                                        </p>
                                    </div>

                                    <div className="col-md-6">
                                        <label className="text-muted">
                                            Skills
                                        </label>
                                        <p className="fw-semibold">
                                            {user.skills || "Not provided"}
                                        </p>
                                    </div>

                                    <div className="col-md-6">
                                        <label className="text-muted">
                                            Joined Date
                                        </label>
                                        <p className="fw-semibold">
                                            {user.joinedDate || "Not available"}
                                        </p>
                                    </div>

                                    <div className="col-md-6">
                                        <label className="text-muted">
                                            Applied Jobs
                                        </label>
                                        <p className="fw-semibold">
                                            {user.appliedJobsCount ?? 0}
                                        </p>
                                    </div>

                                    <div className="col-md-6">
                                        <label className="text-muted">
                                            Account Status
                                        </label>
                                        <p className="fw-semibold">
                                            {user.status}
                                        </p>
                                    </div>

                                </div>

                                <hr />

                                {/* ACTION BUTTONS */}
                                <div className="d-flex flex-wrap gap-3">

                                    <button
                                        className="btn btn-primary"
                                        onClick={() => openForm("profile")}
                                    >
                                        <i className="bi bi-pencil-square me-2"></i>
                                        Edit Profile
                                    </button>

                                    <button
                                        className="btn btn-dark"
                                        onClick={() => openForm("password")}
                                    >
                                        <i className="bi bi-shield-lock me-2"></i>
                                        Change Password
                                    </button>

                                </div>

                            </div>
                        </div>

                        {/* ALERT MESSAGES */}
                        {message && (
                            <div className="alert alert-success">
                                {message}
                            </div>
                        )}

                        {error && (
                            <div className="alert alert-danger">
                                {error}
                            </div>
                        )}

                        {/* EDIT PROFILE FORM */}
                        {activeForm === "profile" && (
                            <div className="card border-0 shadow-sm mb-4">
                                <div className="card-body p-4">

                                    <div className="d-flex justify-content-between align-items-center mb-4">

                                        <h4 className="fw-bold mb-0">
                                            Edit Personal Details
                                        </h4>

                                        <button
                                            className="btn-close"
                                            onClick={() => setActiveForm(null)}
                                            aria-label="Close"
                                        ></button>

                                    </div>

                                    <form onSubmit={handleProfileSubmit}>

                                        <div className="mb-3">
                                            <label className="form-label">
                                                Full Name
                                            </label>

                                            <input
                                                type="text"
                                                name="fullName"
                                                className="form-control"
                                                value={form.fullName}
                                                onChange={handleProfileChange}
                                                required
                                            />
                                        </div>

                                        <div className="mb-3">
                                            <label className="form-label">
                                                Email Address
                                            </label>

                                            <input
                                                type="email"
                                                name="email"
                                                className="form-control"
                                                value={form.email}
                                                onChange={handleProfileChange}
                                                required
                                            />
                                        </div>

                                        <div className="mb-3">
                                            <label className="form-label">
                                                Location
                                            </label>

                                            <input
                                                type="text"
                                                name="location"
                                                className="form-control"
                                                value={form.location}
                                                onChange={handleProfileChange}
                                            />
                                        </div>

                                        <div className="mb-4">
                                            <label className="form-label">
                                                Skills
                                            </label>

                                            <textarea
                                                name="skills"
                                                className="form-control"
                                                rows="3"
                                                value={form.skills}
                                                onChange={handleProfileChange}
                                            />
                                        </div>

                                        <button
                                            type="submit"
                                            className="btn btn-primary"
                                            disabled={saving}
                                        >
                                            {saving ? "Updating..." : "Save Changes"}
                                        </button>

                                        <button
                                            type="button"
                                            className="btn btn-outline-secondary ms-2"
                                            onClick={() => setActiveForm(null)}
                                        >
                                            Cancel
                                        </button>

                                    </form>
                                </div>
                            </div>
                        )}

                        {/* CHANGE PASSWORD FORM */}
                        {activeForm === "password" && (
                            <div className="card border-0 shadow-sm mb-4">
                                <div className="card-body p-4">

                                    <div className="d-flex justify-content-between align-items-center mb-4">

                                        <h4 className="fw-bold mb-0">
                                            Change Password
                                        </h4>

                                        <button
                                            className="btn-close"
                                            onClick={() => setActiveForm(null)}
                                            aria-label="Close"
                                        ></button>

                                    </div>

                                    <form onSubmit={handlePasswordSubmit}>

                                        <div className="mb-3">
                                            <label className="form-label">
                                                Current Password
                                            </label>

                                            <input
                                                type="password"
                                                name="currentPassword"
                                                className="form-control"
                                                value={passwordForm.currentPassword}
                                                onChange={handlePasswordChange}
                                                required
                                            />
                                        </div>

                                        <div className="mb-3">
                                            <label className="form-label">
                                                New Password
                                            </label>

                                            <input
                                                type="password"
                                                name="newPassword"
                                                className="form-control"
                                                value={passwordForm.newPassword}
                                                onChange={handlePasswordChange}
                                                minLength="8"
                                                required
                                            />
                                        </div>

                                        <div className="mb-4">
                                            <label className="form-label">
                                                Confirm New Password
                                            </label>

                                            <input
                                                type="password"
                                                name="confirmPassword"
                                                className="form-control"
                                                value={passwordForm.confirmPassword}
                                                onChange={handlePasswordChange}
                                                minLength="8"
                                                required
                                            />
                                        </div>

                                        <button
                                            type="submit"
                                            className="btn btn-dark"
                                            disabled={saving}
                                        >
                                            {saving ? "Changing..." : "Update Password"}
                                        </button>

                                        <button
                                            type="button"
                                            className="btn btn-outline-secondary ms-2"
                                            onClick={() => setActiveForm(null)}
                                        >
                                            Cancel
                                        </button>

                                    </form>
                                </div>
                            </div>
                        )}

                    </div>
                </div>
            </div>
        </section>
    );
}

export default Profile;
