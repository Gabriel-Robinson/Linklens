import { Routes, Route } from "react-router-dom";
import Sidebar from "./components/Sidebar";

import Dashboard from "./pages/Dashboard";
import MyLinks from "./pages/MyLinks";
import Analytics from "./pages/Analytics";
import Settings from "./pages/Settings";

function App() {
    return (
        <div className="flex min-h-screen bg-background">

            {/* Sidebar remains visible across all pages */}
            <Sidebar />

            {/* Main content changes depending on the current URL */}
            <main className="flex-1 p-8">

                <Routes>
                    <Route path="/" element={<Dashboard />} />
                    <Route path="/links" element={<MyLinks />} />
                    <Route path="/analytics" element={<Analytics />} />
                    <Route path="/settings" element={<Settings />} />
                </Routes>

            </main>
        </div>
    );
}

export default App;