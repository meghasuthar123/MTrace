
import { useEffect, useState } from 'react';
import API from '../services/authService';
import Sidebar from '../components/Sidebar';

function Monitoring() {
    const [applications, setApplications] = useState([]);
    const [selectedApp, setSelectedApp] = useState('');
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState('');
    const [error, setError] = useState('');
    const [session, setSession] = useState(null);

    const token = localStorage.getItem('mtrace_token');

    useEffect(() => {
        const fetchApplications = async () => {
            try {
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

        fetchApplications();
    }, []);

    const startMonitoring = async () => {
        if (!selectedApp) {
            setError('Please select an application.');
            return;
        }

        setLoading(true);
        setError('');
        setMessage('');
        setSession(null);

        try {
            const response = await API.post(
                `/sessions/start/${selectedApp}`,
                {},
                {
                    headers: {
                        Authorization: `Bearer ${token}`
                    }
                }
            );

            setSession(response.data);
            setMessage('Monitoring session created successfully!');
        } catch (err) {
            setError(
                err.response?.data?.message ||
                'Unable to start monitoring session.'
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
                <h2>Application Monitoring</h2>

                <p style={{ color: '#94a3b8' }}>
                    Select an uploaded Java application to create a
                    monitoring session.
                </p>

                <div className="card p-4 mt-4">
                    <h4>Start New Monitoring Session</h4>

                    <label className="form-label mt-3">
                        Select Application
                    </label>

                    <select
                        className="form-select"
                        value={selectedApp}
                        onChange={(e) => setSelectedApp(e.target.value)}
                    >
                        <option value="">Choose an application</option>

                        {applications.map((app) => (
                            <option key={app.id} value={app.id}>
                                {app.name} ({app.jarFileName})
                            </option>
                        ))}
                    </select>

                    <button
                        className="btn btn-primary mt-4"
                        onClick={startMonitoring}
                        disabled={loading || applications.length === 0}
                    >
                        {loading ? 'Creating Session...' : 'Start Monitoring'}
                    </button>

                    {message && (
                        <div className="alert alert-success mt-3">
                            {message}
                        </div>
                    )}

                    {error && (
                        <div className="alert alert-danger mt-3">
                            {error}
                        </div>
                    )}

                    {session && (
                        <div className="mt-3">
                            <h5>Session Details</h5>
                            <p>Session ID: {session.id}</p>
                            <p>Status: {session.status}</p>
                        </div>
                    )}
                </div>
            </div>
        </div>
    );
}

export default Monitoring;
