
import { useEffect, useState } from 'react';
import API from '../services/authService';
import Sidebar from '../components/Sidebar';

function Applications() {
    const [name, setName] = useState('');
    const [file, setFile] = useState(null);
    const [applications, setApplications] = useState([]);
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState('');
    const [error, setError] = useState('');

    const loadApplications = async () => {
        try {
            const token = localStorage.getItem('mtrace_token');

            const response = await API.get('/applications', {
                headers: {
                    Authorization: `Bearer ${token}`
                }
            });

            setApplications(response.data);
        } catch (err) {
            setError('Unable to load applications.');
        }
    };

    useEffect(() => {
        loadApplications();
    }, []);

    const handleUpload = async (e) => {
        e.preventDefault();

        if (!file) {
            setError('Please select a JAR file.');
            return;
        }

        if (!file.name.toLowerCase().endsWith('.jar')) {
            setError('Only JAR files are allowed.');
            return;
        }

        if (!name.trim()) {
            setError('Please enter an application name.');
            return;
        }

        const formData = new FormData();
        formData.append('name', name);
        formData.append('file', file);

        setLoading(true);
        setError('');
        setMessage('');

        try {
            const token = localStorage.getItem('mtrace_token');

            await API.post('/applications/upload', formData, {
                headers: {
                    Authorization: `Bearer ${token}`
                }
            });

            setMessage('Application uploaded successfully!');
            setName('');
            setFile(null);

            e.target.reset();
            await loadApplications();

        } catch (err) {
            setError(
                err.response?.data?.message ||
                'Upload failed. Please try again.'
            );
        } finally {
            setLoading(false);
        }
    };

    return (
        <div style={{
            display: 'flex',
            minHeight: '100vh',
            background: '#0f172a',
            color: 'white'
        }}>

            <Sidebar />

            <div style={{ flex: 1, padding: '35px' }}>

                <h2>My Applications</h2>

                <p style={{ color: '#94a3b8' }}>
                    Upload and manage your Java applications.
                </p>

                <div className="card p-4 mt-4">

                    <h4>Upload Java Application</h4>

                    <form onSubmit={handleUpload}>

                        <div className="mb-3">
                            <label className="form-label">
                                Application Name
                            </label>

                            <input
                                type="text"
                                className="form-control"
                                placeholder="e.g. Shopping Application"
                                value={name}
                                onChange={(e) => setName(e.target.value)}
                                required
                            />
                        </div>

                        <div className="mb-3">
                            <label className="form-label">
                                Select JAR File
                            </label>

                            <input
                                type="file"
                                className="form-control"
                                accept=".jar"
                                onChange={(e) =>
                                    setFile(e.target.files[0] || null)
                                }
                                required
                            />
                        </div>

                        {file && (
                            <p className="text-info">
                                Selected: {file.name}
                            </p>
                        )}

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

                        <button
                            type="submit"
                            className="btn btn-primary"
                            disabled={loading}
                        >
                            {loading ? 'Uploading...' : 'Upload Application'}
                        </button>

                    </form>
                </div>

                <div className="card p-4 mt-4">

                    <h4>Uploaded Applications</h4>

                    {applications.length === 0 ? (
                        <p className="text-secondary mt-3">
                            No applications uploaded yet.
                        </p>
                    ) : (
                        <div className="table-responsive mt-3">
                            <table className="table table-dark table-hover">
                                <thead>
                                    <tr>
                                        <th>ID</th>
                                        <th>Name</th>
                                        <th>JAR File</th>
                                        <th>Status</th>
                                    </tr>
                                </thead>

                                <tbody>
                                    {applications.map((app) => (
                                        <tr key={app.id}>
                                            <td>{app.id}</td>
                                            <td>{app.name}</td>
                                            <td>{app.jarFileName}</td>
                                            <td>{app.status}</td>
                                        </tr>
                                    ))}
                                </tbody>
                            </table>
                        </div>
                    )}

                </div>

            </div>
        </div>
    );
}

export default Applications;
