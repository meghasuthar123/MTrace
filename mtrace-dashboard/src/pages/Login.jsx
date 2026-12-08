
import { useState } from 'react';
import { loginUser } from '../services/authService';
import { Link } from 'react-router-dom';
function Login() {
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState('');

    const handleLogin = async (e) => {
        e.preventDefault();
        setError('');

        try {
            const token = await loginUser({ email, password });

            // Backend returns JWT as a plain string
            localStorage.setItem('mtrace_token', token);

            alert('Login successful!');
        } catch (err) {
            setError(
                err.response?.data?.message || 'Login failed. Please check your credentials.'
            );
        }
    };

    return (
        <div className="container mt-5">
            <div className="row justify-content-center">
                <div className="col-md-5">
                    <div className="card shadow p-4">
                        <h2 className="text-center mb-4">MTrace Login</h2>

                        <form onSubmit={handleLogin}>
                            <div className="mb-3">
                                <label className="form-label">Email</label>
                                <input
                                    type="email"
                                    className="form-control"
                                    value={email}
                                    onChange={(e) => setEmail(e.target.value)}
                                    required
                                />
                            </div>

                            <div className="mb-3">
                                <label className="form-label">Password</label>
                                <input
                                    type="password"
                                    className="form-control"
                                    value={password}
                                    onChange={(e) => setPassword(e.target.value)}
                                    required
                                />
                            </div>

                            {error && (
                                <div className="alert alert-danger">{error}</div>
                            )}

                            <button className="btn btn-primary w-100">
                                Login
                            </button>
                            <p className="text-center mt-3">
                                Don't have an account? <Link to="/register">Register</Link>
                            </p>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    );
}

export default Login;
