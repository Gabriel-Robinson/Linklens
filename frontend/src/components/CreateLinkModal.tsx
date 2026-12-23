import { X, Link2 } from "lucide-react";
import { useState } from "react";
import type { FormEvent } from "react";
import type { ShortenedUrl } from "../types/url";
import { shortenUrl } from "../services/urlService";

// Defines the properties accepted by the modal
interface CreateLinkModalProps {
    onClose: () => void;
}

function CreateLinkModal({ onClose }: CreateLinkModalProps) {

    // Stores the URL entered by the user
    const [originalUrl, setOriginalUrl] = useState<string>("");

    // Stores the shortened URL returned by the backend
    const [result, setResult] = useState<ShortenedUrl | null>(null);

    // Tracks whether an API request is in progress
    const [isLoading, setIsLoading] = useState<boolean>(false);

    // Stores an error message if the request fails
    const [error, setError] = useState<string>("");

    // Handles form submission and communicates with the backend
    async function handleSubmit(event: FormEvent<HTMLFormElement>) {
        console.log("Form submitted:", originalUrl);

        // Prevent the browser from refreshing the page
        event.preventDefault();

        // Reset previous feedback and begin loading
        setError("");
        setResult(null);
        setIsLoading(true);

        try {
            // Send the URL to our backend
            const shortenedUrl = await shortenUrl({
                originalUrl: originalUrl.trim(),
                expiresAt: null
            });

            // Store the successful response
            setResult(shortenedUrl);

        } catch (error) {

            // Display an error if the request fails
            setError(
                error instanceof Error
                    ? error.message
                    : "Something went wrong"
            );

        } finally {

            // Stop loading regardless of success or failure
            setIsLoading(false);
        }
    }

    return (
        // Dark overlay covering the entire screen
        <div className="fixed inset-0 z-50 flex items-center
                        justify-center bg-black/60 p-4">

            {/* Modal container */}
            <div className="w-full max-w-md bg-card border
                            border-border rounded-2xl p-6 shadow-xl">

                {/* Modal header */}
                <div className="flex items-center justify-between">

                    <h2 className="text-xl font-semibold">
                        Create Link
                    </h2>

                    {/* Close button */}
                    <button
                        type="button"
                        onClick={onClose}
                        aria-label="Close modal"
                        className="text-muted hover:text-white cursor-pointer"
                    >
                        <X size={22} />
                    </button>

                </div>
                <form onSubmit={handleSubmit}>
                    {/* URL input section */}
                    <div className="mt-6">

                        <label
                            htmlFor="originalUrl"
                            className="block text-sm font-medium mb-2"
                        >
                            Destination URL
                        </label>

                        <div className="relative">

                            {/* URL icon inside the input */}
                            <Link2
                                size={18}
                                className="absolute left-3 top-1/2
                                       -translate-y-1/2 text-muted"
                            />

                            <input
                                id="originalUrl"
                                type="url"
                                placeholder="https://example.com"
                                value={originalUrl}
                                onChange={(event) => setOriginalUrl(event.target.value)}
                                required
                                className="w-full bg-background border
                                        border-border rounded-lg
                                        pl-10 pr-4 py-3 text-white
                                        placeholder:text-muted
                                        focus:outline-none
                                        focus:border-primary"
                            />

                        </div>
                    </div>

                    {/* Display an error message if the request fails */}
                    {error && (
                        <p className="text-red-400 text-sm mt-3">
                            {error}
                        </p>
                    )}

                    {/* Display the generated link after successful creation */}
                    {result && (
                        <div className="mt-4 bg-background border
                    border-border rounded-lg p-4">

                            <p className="text-success text-sm mb-2">
                                Link created successfully!
                            </p>

                            <a
                                href={`http://localhost:8080/${result.shortCode}`}
                                target="_blank"
                                rel="noopener noreferrer"
                                className="text-primary hover:underline break-all"
                            >
                                http://localhost:8080/{result.shortCode}
                            </a>

                        </div>
                    )}
                    {/* Modal action buttons */}
                    <div className="flex justify-end gap-3 mt-6">

                        <button
                            type="button"
                            onClick={onClose}
                            className="px-4 py-2 rounded-lg border
                                   border-border hover:bg-background
                                   transition-colors cursor-pointer"
                        >
                            Cancel
                        </button>

                        <button
                            type="submit"
                            className="px-4 py-2 rounded-lg bg-primary
                                   hover:bg-violet-500 text-white
                                   transition-colors cursor-pointer"
                        >
                            Shorten URL
                        </button>

                    </div>
                </form>
            </div>
        </div>
    );
}

export default CreateLinkModal;