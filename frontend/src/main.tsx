import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import { BrowserRouter } from "react-router-dom";
import "./index.css";
import App from "./App.tsx";

// Mount the React application into the root HTML element
createRoot(document.getElementById("root")!).render(
    <StrictMode>

        {/* Provides routing functionality to the entire application */}
        <BrowserRouter>
            <App />
        </BrowserRouter>

    </StrictMode>
);