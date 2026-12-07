
import { useEffect, useState } from "react";
import api from "../services/api";

function MyApplications() {
    const [applications, setApplications] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchApplications = async () => {
            try {
                const response = await api.get("/applications/my");
                setApplications(response.data);
            } catch (err) {
                setError("Unable to load your applications.");
            } finally {
                setLoading(false);
            }
        };

        fetchApplications();
    }, []);

    const statusClass = (status) => {
        switch (status) {
            case "Selected": return "text-bg-success";
            case "Rejected": return "text-bg-danger";
            case "Shortlisted": return "text-bg-primary";
            default: return "text-bg-warning";
        }
    };

    return (
        <section className="jobs-section">
            <div className="container">

                <div className="jobs-heading">
                    <span className="section-label">Your Career</span>
                    <h2>My Applications</h2>
                    <p>Track the status of your job applications.</p>
                </div>

                {loading && <p>Loading applications...</p>}

                {error && <div className="alert alert-danger">{error}</div>}

                {!loading && !error && (
                    <div className="table-responsive bg-white rounded-3 shadow-sm">
                        <table className="table table-hover align-middle mb-0">
                            <thead className="table-light">
                                <tr>
                                    <th>Job Title</th>
                                    <th>Company</th>
                                    <th>Applied Date</th>
                                    <th>Status</th>
                                </tr>
                            </thead>

                            <tbody>
                                {applications.map((app) => (
                                    <tr key={app.id}>
                                        <td className="fw-semibold">{app.jobTitle}</td>
                                        <td>{app.company}</td>
                                        <td>{app.appliedDate}</td>
                                        <td>
                                            <span className={`badge ${statusClass(app.status)}`}>
                                                {app.status}
                                            </span>
                                        </td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>

                        {applications.length === 0 && (
                            <div className="empty-state">
                                <i className="bi bi-clipboard-x"></i>
                                <h5>No applications yet</h5>
                                <p>You have not applied for any jobs.</p>
                            </div>
                        )}
                    </div>
                )}

            </div>
        </section>
    );
}

export default MyApplications;
