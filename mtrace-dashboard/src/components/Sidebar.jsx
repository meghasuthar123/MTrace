
import { NavLink, useNavigate } from 'react-router-dom';

function Sidebar() {
    const navigate = useNavigate();

    const handleLogout = () => {
        localStorage.removeItem('mtrace_token');
        navigate('/');
    };

    const linkStyle = ({ isActive }) => ({
        display: 'block',
        padding: '12px 16px',
        marginBottom: '8px',
        borderRadius: '8px',
        textDecoration: 'none',
        color: isActive ? '#ffffff' : '#94a3b8',
        background: isActive ? '#7c3aed' : 'transparent'
    });

    return (
        <div style={{
            width: '250px',
            minHeight: '100vh',
            background: '#111827',
            padding: '25px 15px',
            display: 'flex',
            flexDirection: 'column'
        }}>

            <h3 style={{ color: '#a78bfa', marginBottom: '40px' }}>
                MTrace
            </h3>

            <NavLink to="/dashboard" style={linkStyle}>
                Dashboard
            </NavLink>

            <NavLink to="/applications" style={linkStyle}>
                Applications
            </NavLink>

            <NavLink to="/monitoring" style={linkStyle}>
                Monitoring
            </NavLink>

            <div style={{ marginTop: 'auto' }}>
                <button
                    className="btn btn-outline-light w-100"
                    onClick={handleLogout}
                >
                    Logout
                </button>
            </div>
        </div>
    );
}

export default Sidebar;
