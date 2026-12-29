export type Role = "USER" | "MANAGER" | "Monitor";
export type Branch = { id: number; name: string };
export type Employee = { id: number; employeeCode: string; username: string; name: string; branchId: number; department: string | null; position: string | null; role: Role; deviceUserId: string | null; active: boolean };
export type Log = { id: number; employeeId: number; branchId: number; occurredAt: string; source: "ZKT_K40" | "Manual" };
export type Report = { id: number; employeeId: number; branchId: number | null; reportDate: string; present: boolean; firstLog: string | null; lastLog: string | null; lateMinutes: number; accessCount: number };
export type Leave = { id: number; employeeId: number; type: "SICK" | "FAMILY_ISSUE"; startDate: string; endDate: string; reason: string; status: "PENDING" | "APPROVED" | "REJECTED"; reviewerId: number | null; reviewedAt: string | null; createdAt: string | null };
export type Manual = { id: number; employeeId: number; requestedAt: string; reason: string; status: "PENDING" | "APPROVED" | "REJECTED"; reviewerId: number | null; reviewedAt: string | null; reviewNote: string | null; createdAt: string | null };
export type Dashboard = { date: string; attendancePercentage: number; totalActiveEmployees: number; presentEmployees: number; lateEmployees: number; reports: (Report & { employeeCode: string; employeeName: string; department: string | null; position: string | null })[] };

async function request<T>(url: string, init: RequestInit = {}): Promise<T> {
  const response = await fetch(url, { ...init, credentials: "same-origin", headers: { ...(init.body ? { "Content-Type": "application/json" } : {}), ...init.headers } });
  if (response.status === 204) return undefined as T;
  const text = await response.text();
  let data: unknown;
  try { data = text ? JSON.parse(text) : undefined; } catch { data = text; }
  if (!response.ok) {
    const message = typeof data === "object" && data && "error" in data ? String((data as { error: unknown }).error) : typeof data === "string" && data ? data : `Request failed (${response.status})`;
    throw new Error(message);
  }
  return data as T;
}

export const api = {
  get: <T,>(url: string) => request<T>(url),
  post: <T,>(url: string, body?: unknown) => request<T>(url, { method: "POST", ...(body === undefined ? {} : { body: JSON.stringify(body) }) }),
  put: <T,>(url: string, body: unknown) => request<T>(url, { method: "PUT", body: JSON.stringify(body) }),
  delete: <T,>(url: string) => request<T>(url, { method: "DELETE" }),
};
export const query = (values: Record<string, string | number | undefined>) => {
  const params = new URLSearchParams();
  for (const [key, value] of Object.entries(values)) if (value !== undefined && value !== "") params.set(key, String(value));
  const result = params.toString(); return result ? `?${result}` : "";
};
export const localToday = () => { const date = new Date(); return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, "0")}-${String(date.getDate()).padStart(2, "0")}`; };
export const displayDate = (value?: string | null) => value ? new Date(value).toLocaleString() : "—";
