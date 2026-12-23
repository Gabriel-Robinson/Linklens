import {
    Link2,
    LayoutDashboard,
    ChartColumn,
    Settings
} from "lucide-react";

import type { LucideIcon } from "lucide-react";
import { NavLink } from "react-router-dom";

// Defines the structure of each navigation item
interface NavItem {
    name: string;
    icon: LucideIcon;
    path: string;
}

// Stores the navigation items displayed in the sidebar
const navItems: NavItem[] = [
    {
        name: "Dashboard",
        icon: LayoutDashboard,
        path: "/"
    },
    {
        name: "My Links",
        icon: Link2,
        path: "/links"
    },
    {
        name: "Analytics",
        icon: ChartColumn,
        path: "/analytics"
    }
];

// <aside> is a semantic HTML element commonly used for sidebars
// w-64          -> Width of 256px
// min-h-screen  -> Minimum height of the entire browser viewport
// bg-sidebar    -> Custom background color defined in index.css
// border-r      -> Adds a border to the right side
// border-border -> Uses our custom border color
// p-6           -> Adds 24px of padding on all sides


function Sidebar() {
    return (

        <aside className="flex flex-col w-64 min-h-screen bg-sidebar border-r border-border p-6">

            {/* Application logo container
                flex         -> Places children horizontally by default
                items-center -> Vertically centers the children
                gap-3        -> Adds 12px of space between children
                mb-10        -> Adds 40px of margin below the container
            */}
            <div className="flex items-center gap-3 mb-10">

                {/* Purple background surrounding the link icon
                    bg-primary -> Uses our custom purple color
                    p-2        -> Adds 8px of padding around the icon
                    rounded-lg -> Rounds the corners of the container
                */}
                <div className="bg-primary p-2 rounded-lg">
                    {/* The link icon */}
                    <Link2 size={24} />
                </div>

                {/* Application name
                    text-xl    -> Sets font size to 20px
                    font-bold  -> Sets font weight to bold
                    text-white -> Sets text color to white
                */}

                <h1 className="text-xl font-bold text-white">
                    LinkLens
                </h1>
            </div>

            {/* Navigation menu
                flex-col -> Stacks navigation items vertically
                gap-2    -> Adds 8px between navigation items
            */}
            <nav className="flex flex-col gap-2">

                {/* Iterate through the navigation array and render each item */}
                {navItems.map((item) => {

                    // Store the icon component
                    const Icon = item.icon;

                    return (
                        <NavLink
                            key={item.path}
                            to={item.path}
                            end={item.path === "/"}
                            className={({ isActive }) =>
                                `flex items-center gap-3 px-4 py-3 rounded-lg
                                transition-colors
                                ${isActive
                                    ? "bg-primary/15 text-primary"
                                    : "text-muted hover:bg-card hover:text-white"
                                }`
                            }
                        >
                            <Icon size={20} />
                            <span>{item.name}</span>
                        </NavLink>
                    );
                })}

            </nav>

            {/* Settings button positioned at the bottom of the sidebar */}
            <NavLink
                to="/settings"
                className={({ isActive }) =>
                    `mt-auto flex items-center gap-3 px-4 py-3 rounded-lg
                                transition-colors
                                ${isActive
                        ? "bg-primary/15 text-primary"
                        : "text-muted hover:bg-card hover:text-white"
                    }`
                }
            >
                <Settings size={20} />
                <span>Settings</span>
            </NavLink>

        </aside>
    );
}

export default Sidebar;