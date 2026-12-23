import type { ShortenedUrl, ShortenUrlRequest } from "../types/url";

// Sends a POST request to our Spring Boot backend
export async function shortenUrl(
    request: ShortenUrlRequest
): Promise<ShortenedUrl> {

    const response = await fetch("/api/urls", {
        method: "POST",

        // Inform the backend that we're sending JSON
        headers: {
            "Content-Type": "application/json"
        },

        // Convert our JavaScript object into JSON
        body: JSON.stringify(request)
    });

    // Check whether the request was successful
    if (!response.ok) {
        throw new Error("Failed to shorten URL");
    }

    // Convert the JSON response into a JavaScript object
    return response.json();
}