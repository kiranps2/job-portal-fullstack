
function Footer() {
    return (
        <footer className="footer-section">
            <div className="container">

                <div className="row">
                    <div className="col-md-6">
                        <h3 className="fw-bold">
                            <span className="brand-color">Mini</span>Job
                        </h3>

                        <p className="footer-description">
                            Connecting talented people with exciting career opportunities.
                        </p>
                    </div>

                    <div className="col-md-6 text-md-end">
                        <p>
                            <a href="/">Home</a>
                            <span className="mx-2">|</span>
                            <a href="/jobs">Find Jobs</a>
                        </p>
                    </div>
                </div>

                <hr />

                <p className="text-center copyright mb-0">
                    © 2026 MiniJob. All rights reserved.
                </p>

            </div>
        </footer>
    );
}

export default Footer;
