
import { useEffect, useState } from "react";
import { useSearchParams } from "react-router-dom";
import api from "../services/api";
import JobCard from "../components/JobCard";

function Jobs() {
    const [jobs, setJobs] = useState([]);
    const [search, setSearch] = useState("");
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    const [searchParams] = useSearchParams();

    useEffect(() => {
        setSearch(searchParams.get("search") || "");

        const fetchJobs = async () => {
            try {
                const response = await api.get("/jobs");

                // Supports either a direct array or { jobs: [...] }
                const data = Array.isArray(response.data)
                    ? response.data
                    : response.data.jobs || [];

                setJobs(data);
            } catch (err) {
                setError("Unable to load jobs. Please check your backend.");
            } finally {
                setLoading(false);
            }
        };

        fetchJobs();
    }, []);

    const filteredJobs = jobs.filter((job) => {
        const keyword = search.toLowerCase();

        return (
            job.status?.toLowerCase() === "active" &&
            (
                job.title?.toLowerCase().includes(keyword) ||
                job.company?.toLowerCase().includes(keyword) ||
                job.location?.toLowerCase().includes(keyword) ||
                job.category?.toLowerCase().includes(keyword)
            )
        );
    });

    return (
        <section className="jobs-section">
            <div className="container">

                <div className="jobs-heading">
                    <span className="section-label">Find Opportunities</span>
                    <h2>Explore Available Jobs</h2>
                    <p>Find your next career opportunity.</p>
                </div>

                <div className="row mb-4">
                    <div className="col-md-7 col-lg-5">
                        <div className="input-group">
                            <span className="input-group-text bg-white">
                                <i className="bi bi-search"></i>
                            </span>

                            <input
                                type="text"
                                className="form-control"
                                placeholder="Search jobs, company or location"
                                value={search}
                                onChange={(e) => setSearch(e.target.value)}
                            />
                        </div>
                    </div>
                </div>

                {loading && <p>Loading jobs...</p>}

                {error && <div className="alert alert-danger">{error}</div>}

                {!loading && !error && (
                    <>
                        <p className="text-muted mb-4">
                            {filteredJobs.length} jobs found
                        </p>

                        <div className="row g-4">
                            {filteredJobs.map((job) => (
                                <div className="col-md-6 col-lg-4" key={job.id}>
                                    <JobCard job={job} />
                                </div>
                            ))}
                        </div>

                        {filteredJobs.length === 0 && (
                            <div className="empty-state">
                                <i className="bi bi-search"></i>
                                <h5>No jobs found</h5>
                                <p>Try another search keyword.</p>
                            </div>
                        )}
                    </>
                )}

            </div>
        </section>
    );
}

export default Jobs;
