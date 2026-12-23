import type { LucideIcon } from "lucide-react";

// Defines the properties that the StatCard component accepts
interface StatCardProps {
    title: string;
    value: number;
    icon: LucideIcon;
}

// Destructure the properties passed into the component
function StatCard({ title, value, icon: Icon }: StatCardProps) {
    return (
        // Card container with background, border and rounded corners
        <div className="bg-card border border-border rounded-xl p-6">

            {/* Align the title and icon on opposite sides */}
            <div className="flex items-center justify-between">

                <p className="text-sm font-medium text-muted">
                    {title}
                </p>

                {/* Icon with a subtle purple background */}
                <div className="bg-primary/10 p-2 rounded-lg">
                    <Icon size={20} className="text-primary" />
                </div>

            </div>

            {/* Display the formatted numerical value */}
            <h2 className="text-3xl font-bold mt-4">
                {value.toLocaleString()}
            </h2>

        </div>
    );
}

export default StatCard;