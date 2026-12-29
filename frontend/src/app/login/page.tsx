import Image from "next/image";
import { ShieldAlert } from "lucide-react";

export default function LoginPage() {
  return <main className="login-wrap"><section className="login-card"><div className="brand" style={{ padding: 0, color: "#18232d", marginBottom: 24 }}><Image className="brand-logo" src="/njbl_logo.webp" alt="NJBL logo" width={40} height={40} unoptimized /><span>NJBL Attendance</span></div><h1 style={{ fontSize: 24 }}>Sign in unavailable</h1><p className="subtitle" style={{ lineHeight: 1.6, marginBottom: 22 }}>This backend does not currently provide a login, logout, or current-user endpoint. The frontend will not simulate authentication or store pretend credentials.</p><div className="error"><ShieldAlert size={17} style={{ display: "inline", verticalAlign: "-3px", marginRight: 7 }} />All current API routes are configured as public. Add a real backend authentication flow before using this system with sensitive employee data.</div><a className="button" href="/" style={{ marginTop: 22 }}>Return to dashboard</a></section></main>;
}
