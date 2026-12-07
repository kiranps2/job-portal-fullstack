
import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import api from "../services/api";

function JobDetails() {
    const { id } = useParams();
    const navigate = useNavigate();

    const [job, setJob] = useState(null);
    const [loading, setLoading] = useState(true);
    const [message, setMessage] = useState("");
    const [applying, setApplying] = useState(false);

    useEffect(() => {
        const fetchJob = async () => {
            try {
                const response = await api.get(`/jobs/${id}`);
                setJob(response.data);
            } catch (error) {
                setMessage("Unable to load job details.");
            } finally {
                setLoading(false);
            }
        };

        fetchJob();
    }, [id]);

    const applyForJob = async () => {
        if (!localStorage.getItem("token")) {
            navigate("/login");
            return;
        }

        setApplying(true);
        setMessage("");

        try {
            await api.post(`/applications/apply/${id}`);
            setMessage("Application submitted successfully!");
        } catch (error) {
            setMessage(
                error.response?.data?.message ||
                "Unable to apply. You may have already applied."
            );
        } finally {
            setApplying(false);
        }
    };

    if (loading) {
        return <div className="container py-5">Loading job details...</div>;
    }

    if (!job) {
        return (
            <div className="container py-5">
                <p>{message || "Job not found."}</p>
                <Link to="/jobs" className="btn btn-primary">Back to Jobs</Link>
            </div>
        );
    }

    return (
        <section className="details-section">
            <div className="container">

                <Link to="/jobs" className="text-decoration-none">
                    <i className="bi bi-arrow-left me-2"></i>
                    Back to Jobs
                </Link>

                <div className="details-card mt-4">

                    <div className="d-flex flex-wrap justify-content-between gap-3">
                        <div>
                            <div className="job-icon mb-3">
                                <i className="bi bi-building"></i>
                            </div>

                            <h2 className="fw-bold">{job.title}</h2>
                            <p className="text-muted">{job.company}</p>
                        </div>

                        <span className="badge text-bg-success align-self-start">
                            {job.status}
                        </span>
                    </div>

                    <hr />

                    <div className="row g-3 job-details-info">
                        <div className="col-md-3">
                            <i className="bi bi-geo-alt"></i> {job.location}
                        </div>

                        <div className="col-md-3">
                            <i className="bi bi-clock"></i> {job.employmentType}
                        </div>

                        <div className="col-md-3">
                            <i className="bi bi-cash"></i> {job.salaryRange}
                        </div>

                        <div className="col-md-3">
                            <i className="bi bi-briefcase"></i> {job.experienceLevel}
                        </div>
                    </div>

                    <hr />

                    <h5 className="fw-bold">Job Description</h5>
                    <p className="details-text">{job.description}</p>

                    <h5 className="fw-bold mt-4">Requirements</h5>
                    <p className="details-text">{job.requirements}</p>

                    <p className="text-muted mt-4">
                        Posted on: {job.postedDate}
                    </p>

                    {message && (
                        <div className="alert alert-info mt-3">{message}</div>
                    )}

                    {job.status === "Active" && (
                        <button
                            className="btn btn-primary px-5 mt-3"
                            onClick={applyForJob}
                            disabled={applying}
                        >
                            {applying ? "Applying..." : "Apply Now"}
                        </button>
                    )}

                </div>
            </div>
        </section>
    );
}

export default JobDetails;
