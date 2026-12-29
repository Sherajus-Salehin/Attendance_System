import type { NextConfig } from "next";

const developmentProxy: Partial<NextConfig> = process.env.NODE_ENV === "development" ? {
  async rewrites() {
    return [{ source: "/api/:path*", destination: "http://localhost:8080/api/:path*" }];
  },
} : {};

const nextConfig: NextConfig = {
  output: "export",
  trailingSlash: true,
  ...developmentProxy,
};

export default nextConfig;
