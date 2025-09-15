import axios from "axios";

const API_BASE = "http://localhost:8080";

// Axios instance
const http = axios.create({
  baseURL: API_BASE,
  headers: { "Content-Type": "application/json" },

});

// ==================== AUTH ====================

export const loginUser = (data) =>
  http.post("/auth/login", data);

export const registerUser = (data) =>
  http.post("/auth/register", data);

export const logoutUser = (accessToken, refreshToken) =>
  http.post(
    "/auth/logout",
    { refreshToken },
    { headers: { Authorization: `Bearer ${accessToken}` } }
  );

export const refreshToken = (refreshToken) =>
  http.post("/auth/refresh", { refreshToken });

export default http;


// ==================== USERS ====================
export const createUser = (userData) => http.post("/users/create", userData);
export const fetchUsers = () => http.get("/users/fetch");
export const updateUser = (id, updatedData) => http.put(`/users/update/${id}`, updatedData);
export const deleteUser = (id) => http.delete(`/users/delete/${id}`);

// ==================== FOLDERS ====================
export const fetchFolders = () => http.get("/folders/fetch");
export const createFolder = (folder) => http.post("/folders/create", folder);
export const updateFolder = (id, updatedData) => http.put(`/folders/update/${id}`, updatedData);
export const deleteFolder = (id) => http.delete(`/folders/delete/${id}`);

// ==================== DOCUMENTS ====================
export const uploadDocument = (formData) =>
  http.post("/documents/upload", formData, { headers: { "Content-Type": "multipart/form-data" } });
export const fetchDocumentsMetadata = () => http.get("/documents");
export const downloadDocument = (id) => http.get(`/documents/download/${id}`, { responseType: "blob" });
export const fetchDocumentById = (id) => http.get(`/documents/getById/${id}`);
export const deleteDocument = (id) => http.delete(`/documents/delete/${id}`);

// ==================== ACTIVITY LOGS ====================
export const createActivityLog = (log) => http.post("/activity-logs/create", log);
export const fetchActivityLogs = () => http.get("/activity-logs/fetch");
export const deleteActivityLog = (id) => http.delete(`/activity-logs/delete/${id}`);





// ==================== ADMIN (if needed) ====================
// These don't exist in your controllers yet, so comment/remove if unused
// export const getAdminDashboard = () => http.get("/admin/dashboard");
// export const deleteAdminUser = (id) => http.delete(`/admin/user/${id}`);

