import React, { useEffect, useState } from "react";
import { fetchFolders, createFolder, uploadDocument } from "../services/api";
import "./Upload.css";

export default function Upload() {
  const [folders, setFolders] = useState([]);
  const [loadingFolders, setLoadingFolders] = useState(true);
  const [selectedFile, setSelectedFile] = useState(null);
  const [selectedFolder, setSelectedFolder] = useState("");
  const [newFolderName, setNewFolderName] = useState("");
  const [creatingFolder, setCreatingFolder] = useState(false);
  const [uploading, setUploading] = useState(false);
  const [userId, setUserId] = useState("");
  const [folderIdInput, setFolderIdInput] = useState("");

  useEffect(() => {
    loadFolders();
  }, []);

  const loadFolders = async () => {
    try {
      const response = await fetchFolders();
      setFolders(Array.isArray(response.data) ? response.data : []);
    } catch (err) {
      console.error("Error fetching folders:", err);
      setFolders([]);
    } finally {
      setLoadingFolders(false);
    }
  };

  const handleFileChange = (e) => setSelectedFile(e.target.files[0]);
  const handleFolderChange = (e) => setSelectedFolder(e.target.value);

  const handleCreateFolder = async () => {
    if (!newFolderName.trim()) return alert("Enter a folder name");
    try {
      setCreatingFolder(true);
      const response = await createFolder({
        fol_name: newFolderName.trim(),
        description: "New folder",
      });
      setFolders((prev) => [...prev, response.data]);
      setNewFolderName("");
      setSelectedFolder(response.data.fol_id);
    } catch (err) {
      console.error("Error creating folder:", err);
      alert("Failed to create folder.");
    } finally {
      setCreatingFolder(false);
    }
  };

  const handleUpload = async () => {
    if (!userId) return alert("Enter User ID!");
    if (!folderIdInput) return alert("Enter Folder ID!");
    if (!selectedFile) return alert("Select a file!");
    try {
      setUploading(true);
      const formData = new FormData();
      formData.append("file", selectedFile);
      formData.append("userId", userId);
      formData.append("folderId", folderIdInput);
      await uploadDocument(formData);
      alert("File uploaded successfully!");
      setSelectedFile(null);
    } catch (err) {
      console.error("Upload failed:", err.response || err);
      alert("Upload failed. Check User ID and Folder ID.");
    } finally {
      setUploading(false);
    }
  };

  return (
    <div className="upload-page">
      <div className="upload-header">
        <h1>📂 Ready to Upload?</h1>
        <p>
          Securely store your important documents in your personal digital
          locker. Choose a folder, upload files, or create a new folder to keep
          things organized.
        </p>
      </div>

      <div className="upload-sections">
        {/* Left Side */}
        <div className="upload-card">
          <h2>User & Folder Details</h2>
          <input
            type="text"
            value={userId}
            onChange={(e) => setUserId(e.target.value)}
            placeholder="Enter User ID"
          />
          <input
            type="text"
            value={folderIdInput}
            onChange={(e) => setFolderIdInput(e.target.value)}
            placeholder="Enter Folder ID"
          />

          {loadingFolders ? (
            <p>Loading folders...</p>
          ) : (
            <select value={selectedFolder} onChange={handleFolderChange}>
              <option value="">-- Select Folder --</option>
              {folders.map((folder) => (
                <option key={folder.fol_id} value={folder.fol_id}>
                  {folder.fol_name}
                </option>
              ))}
            </select>
          )}
        </div>

        {/* Right Side */}
        <div className="upload-card">
          <h2>Create New Folder</h2>
          <input
            type="text"
            value={newFolderName}
            onChange={(e) => setNewFolderName(e.target.value)}
            placeholder="New folder name"
          />
          <button onClick={handleCreateFolder} disabled={creatingFolder}>
            {creatingFolder ? "Creating..." : "Create Folder"}
          </button>

          <h2>Select File</h2>
          <input type="file" onChange={handleFileChange} />
          <button onClick={handleUpload} disabled={uploading}>
            {uploading ? "Uploading..." : "Upload File"}
          </button>



        </div>
      </div>
    </div>
  );
}


