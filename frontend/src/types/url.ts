// Represents a shortened URL returned by the backend
export interface ShortenedUrl {
  originalUrl: string;
  shortCode: string;
  clickCount: number;
  createdAt: string;
  expiresAt: string | null;
}

// Represents a Shortened url request sent to the backened
export interface ShortenUrlRequest {
    originalUrl: string;
    expiresAt: string | null;
}