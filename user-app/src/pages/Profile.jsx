
import { useEffect, useState } from "react";
import api from "../services/api";

function Profile() {
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchProfile = async () => {
            try {
                const response = await api.get("/auth/profile");
                setUser(response.data);
            } catch (err) {
                setError("Unable to load your profile.");
            } finally {
                setLoading(false);
            }
        };

        fetchProfile();
    }, []);

    if (loading) {
        return <div className="container py-5">Loading profile...</div>;
    }

    if (error || !user) {
        return <div className="container py-5 alert alert-danger">{error || "Profile not found."}</div>;
    }

    return (
        <section className="jobs-section">
            <div className="container">

                <div className="profile-card">

                    <div className="text-center mb-4">
                        <div className="profile-avatar">
                            {user.fullName?.charAt(0)?.toUpperCase() || "U"}
                        </div>

                        <h3 className="fw-bold mt-3">{user.fullName}</h3>
                        <span className="badge text-bg-primary">{user.role}</span>
                    </div>

                    <hr />

                    <div className="row g-4">
                        <div className="col-md-6">
                            <label className="text-muted">Email</label>
                            <p className="fw-semibold">{user.email}</p>
                        </div>

                        <div className="col-md-6">
                            <label className="text-muted">Location</label>
                            <p className="fw-semibold">{user.location || "Not provided"}</p>
                        </div>

                        <div className="col-md-6">
                            <label className="text-muted">Skills</label>
                            <p className="fw-semibold">{user.skills || "Not provided"}</p>
                        </div>

                        <div className="col-md-6">
                            <label className="text-muted">Joined Date</label>
                            <p className="fw-semibold">{user.joinedDate || "Not available"}</p>
                        </div>

                        <div className="col-md-6">
                            <label className="text-muted">Applied Jobs</label>
                            <p className="fw-semibold">{user.appliedJobsCount ?? 0}</p>
                        </div>

                        <div className="col-md-6">
                            <label className="text-muted">Account Status</label>
                            <p className="fw-semibold">{user.status}</p>
                        </div>
                    </div>

                </div>
            </div>
        </section>
    );
}

export default Profile;
