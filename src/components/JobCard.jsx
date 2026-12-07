
import { Link } from "react-router-dom";

function JobCard({ job }) {
    return (
        <div className="job-card">

            <div className="d-flex justify-content-between align-items-start">
                <div className="job-icon">
                    <i className="bi bi-building"></i>
                </div>

                <span className={`badge ${job.status === "Active" ? "text-bg-success" : "text-bg-secondary"}`}>
                    {job.status}
                </span>
            </div>

            <h5 className="mt-3 fw-bold">{job.title}</h5>

            <p className="text-muted mb-2">
                <i className="bi bi-building me-2"></i>
                {job.company}
            </p>

            <div className="job-info">
                <span>
                    <i className="bi bi-geo-alt me-1"></i>
                    {job.location}
                </span>

                <span>
                    <i className="bi bi-clock me-1"></i>
                    {job.employmentType}
                </span>
            </div>

            <div className="job-info mt-2">
                <span>
                    <i className="bi bi-cash me-1"></i>
                    {job.salaryRange || "Not specified"}
                </span>

                <span>
                    <i className="bi bi-briefcase me-1"></i>
                    {job.experienceLevel || "Not specified"}
                </span>
            </div>

            <hr />

            <div className="d-flex justify-content-between align-items-center">
                <small className="text-muted">
                    {job.postedDate}
                </small>

                <Link to={`/jobs/${job.id}`} className="btn btn-primary btn-sm">
                    View Details
                </Link>
            </div>

        </div>
    );
}

export default JobCard;
