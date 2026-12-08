
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import Dashboard from './pages/Dashboard';
import Login from './pages/Login';
import Register from './pages/Register';
import Applications from './pages/Applications';
import Monitoring from './pages/Monitoring';
function App() {
    return (
        <BrowserRouter>
           <Routes>
               <Route path="/" element={<Login />} />
               <Route path="/register" element={<Register />} />
               <Route path="/dashboard" element={<Dashboard />} />
               <Route path="/applications" element={<Applications />} />
               <Route path="/monitoring" element={<Monitoring />} />
               <Route path="*" element={<Navigate to="/" />} />
           </Routes>
        </BrowserRouter>
    );
}

export default App;
