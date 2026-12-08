
import Sidebar from '../components/Sidebar';

function Dashboard() {

    const stats = [
        { title: 'Total Applications', value: '0', icon: '📦' },
        { title: 'Monitoring Sessions', value: '0', icon: '📊' },
        { title: 'Slow Methods', value: '0', icon: '🐢' },
        { title: 'Exceptions', value: '0', icon: '⚠️' }
    ];

    return (
        <div style={{
            display: 'flex',
            background: '#0f172a',
            minHeight: '100vh',
            color: 'white'
        }}>

            <Sidebar />

            <div style={{ flex: 1, padding: '35px' }}>

                <h2>Dashboard Overview</h2>

                <p style={{ color: '#94a3b8' }}>
                    Monitor your Java applications with MTrace.
                </p>

                <div className="row mt-4">

                    {stats.map((stat, index) => (
                        <div className="col-md-6 col-xl-3 mb-4" key={index}>
                            <div className="card p-4 h-100">
                                <h3>{stat.icon}</h3>

                                <h2>{stat.value}</h2>

                                <p className="mb-0">
                                    {stat.title}
                                </p>
                            </div>
                        </div>
                    ))}

                </div>

                <div className="card p-4 mt-3">
                    <h4>Recent Activity</h4>

                    <p className="text-secondary mt-3">
                        No monitoring activity yet.
                    </p>
                </div>

            </div>
        </div>
    );
}

export default Dashboard;
