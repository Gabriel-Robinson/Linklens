import StatCard from "../components/StatCard";
import { Link2, MousePointerClick, Activity } from "lucide-react";
import { useState } from "react";
import { Plus } from "lucide-react";
import CreateLinkModal from "../components/CreateLinkModal";

function Dashboard() {
    // Tracks whether the Create Link modal is open or closed
    const [isModalOpen, setIsModalOpen] = useState<boolean>(false);

    return (
        <div>
            {/* Only render the modal when isModalOpen is true */}
            {isModalOpen && (
                <CreateLinkModal onClose={() => setIsModalOpen(false)} />
            )}
            {/* Dashboard header */}
            <div className="flex items-center justify-between">

                {/* Title and description */}
                <div>
                    <h1 className="text-3xl font-bold">
                        Dashboard
                    </h1>

                    <p className="text-muted mt-2">
                        An overview of your links and performance.
                    </p>
                </div>

                {/* Opens the Create Link modal when clicked */}
                <button
                    type="button"
                    onClick={() => setIsModalOpen(true)}
                    className="flex items-center gap-2 bg-primary
                   hover:bg-violet-500 text-white font-medium
                   px-5 py-3 rounded-lg transition-colors
                   cursor-pointer"
                >
                    <Plus size={20} />
                    Create Link
                </button>

            </div>

            {/* Responsive statistics card grid */}
            <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mt-8">

                <StatCard
                    title="Total Links"
                    value={24}
                    icon={Link2}
                />

                <StatCard
                    title="Total Clicks"
                    value={1284}
                    icon={MousePointerClick}
                />

                <StatCard
                    title="Active Links"
                    value={21}
                    icon={Activity}
                />

            </div>
        </div>
    );
}

export default Dashboard;