
import { Link } from "react-router-dom";

function Home() {
    return (
        <>
            <section className="hero-section">
                <div className="container">
                    <div className="row align-items-center">

                        <div className="col-lg-7">
                            <span className="hero-tag">
                                <i className="bi bi-stars me-2"></i>
                                Find your next opportunity
                            </span>

                            <h1 className="hero-title mt-4">
                                Find a job that
                                <span className="brand-color"> matches your skills.</span>
                            </h1>

                            <p className="hero-description">
                                Discover exciting career opportunities.
                                Explore jobs from different companies and
                                take the next step in your career.
                            </p>

                            <div className="search-box">
                                <div className="input-group">
                                    <span className="input-group-text">
                                        <i className="bi bi-search"></i>
                                    </span>

                                    <input
                                        type="text"
                                        className="form-control"
                                        placeholder="Search job title or keyword"
                                        onKeyDown={(e) => {
                                            if (e.key === "Enter") {
                                                window.location.href = `/jobs?search=${encodeURIComponent(e.target.value)}`;
                                            }
                                        }}
                                    />

                                    <Link to="/jobs" className="btn btn-primary px-4">
                                        Find Jobs
                                    </Link>
                                </div>
                            </div>

                            <p className="popular-search mt-3">
                                Popular: React Developer, Java Developer, Designer
                            </p>
                        </div>

                        <div className="col-lg-5 text-center mt-5 mt-lg-0">
                            <div className="hero-illustration">
                                <i className="bi bi-briefcase-fill"></i>

                                <div className="floating-card card-one">
                                    <i className="bi bi-check-circle-fill text-success me-2"></i>
                                    Job Opportunity
                                </div>

                                <div className="floating-card card-two">
                                    <i className="bi bi-graph-up-arrow text-primary me-2"></i>
                                    Grow Your Career
                                </div>
                            </div>
                        </div>

                    </div>
                </div>
            </section>

            <section className="stats-section">
                <div className="container">
                    <div className="row text-center g-4">
                        <div className="col-6 col-md-3">
                            <h3>Find</h3>
                            <p>New Opportunities</p>
                        </div>

                        <div className="col-6 col-md-3">
                            <h3>Explore</h3>
                            <p>Different Companies</p>
                        </div>

                        <div className="col-6 col-md-3">
                            <h3>Apply</h3>
                            <p>For Your Dream Job</p>
                        </div>

                        <div className="col-6 col-md-3">
                            <h3>Grow</h3>
                            <p>Your Career</p>
                        </div>
                    </div>
                </div>
            </section>

            <section className="category-section">
                <div className="container">

                    <div className="section-heading text-center">
                        <span className="section-label">Explore Opportunities</span>
                        <h2>Browse Jobs by Category</h2>
                        <p>Find opportunities that match your interests and skills.</p>
                    </div>

                    <div className="row g-4 mt-3">
                        {[
                            ["bi-code-slash", "IT & Software"],
                            ["bi-palette", "Design"],
                            ["bi-briefcase", "Business"],
                            ["bi-megaphone", "Marketing"]
                        ].map(([icon, name]) => (
                            <div className="col-sm-6 col-lg-3" key={name}>
                                <Link to={`/jobs?category=${encodeURIComponent(name)}`} className="category-card">
                                    <div className="category-icon">
                                        <i className={`bi ${icon}`}></i>
                                    </div>
                                    <h5>{name}</h5>
                                    <p>Explore opportunities</p>
                                </Link>
                            </div>
                        ))}
                    </div>

                </div>
            </section>

            <section className="featured-section text-center">
                <div className="container">
                    <span className="section-label">Career Opportunities</span>
                    <h2>Ready to Find Your Dream Job?</h2>
                    <p>Explore the latest jobs posted by our administrators.</p>

                    <Link to="/jobs" className="btn btn-primary px-4 py-2 mt-3">
                        Explore All Jobss
                        <i className="bi bi-arrow-right ms-2"></i>
                    </Link>
                </div>
            </section>
        </>
    );
}

export default Home;
