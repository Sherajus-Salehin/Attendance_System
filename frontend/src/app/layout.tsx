import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  title: "NJBL Attendance",
  description: "Attendance and employee management",
};

export default function RootLayout({ children }: Readonly<{ children: React.ReactNode }>) {
  return <html lang="en"><body>{children}</body></html>;
}
