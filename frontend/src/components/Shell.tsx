import Image from "next/image";
import { CalendarCheck2, CalendarDays, ClipboardCheck, LayoutDashboard, LogIn, Users } from "lucide-react";
import type { ReactNode } from "react";

const nav = [["dashboard", "/", "Dashboard", LayoutDashboard], ["employees", "/employees/", "Employees", Users], ["attendance", "/attendance/", "Attendance", CalendarCheck2], ["leave", "/leave/", "Leave requests", CalendarDays], ["manual", "/manual-attendance/", "Manual attendance", ClipboardCheck]] as const;

export function Shell({ active, children }: { active: string; children: ReactNode }) {
  return <div className="app-shell"><aside className="sidebar"><a href="/" className="brand"><Image className="brand-logo" src="/njbl_logo.webp" alt="NJBL logo" width={40} height={40} unoptimized /><span>NJBL Attendance</span></a><nav className="side-nav">{nav.map(([key, href, label, Icon]) => <a key={key} className={`nav-link ${active === key ? "active" : ""}`} href={href}><Icon size={17} />{label}</a>)}</nav><div className="side-foot">Attendance operations<br />Role-aware tools for your team</div></aside><main className="main-area"><header className="topbar"><span className="topbar-title">People operations / {nav.find(item => item[0] === active)?.[2] ?? active}</span><div className="topbar-right"><a href="/login/" aria-label="Login"><LogIn size={17} /></a><span>Backend auth unavailable</span><span className="avatar">NJ</span></div></header>{children}</main></div>;
}

export function PageHead({ title, subtitle, children }: { title: string; subtitle: string; children?: ReactNode }) { return <div className="page-head"><div><h1>{title}</h1><div className="subtitle">{subtitle}</div></div>{children}</div>; }
export function Message({ error, children }: { error?: boolean; children: ReactNode }) { return <div className={error ? "error" : "notice"}>{children}</div>; }
