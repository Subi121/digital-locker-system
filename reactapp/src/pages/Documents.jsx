
import React, { useEffect, useState } from "react";
import { fetchFolders, fetchDocumentsMetadata } from "../services/api";
import { useNavigate } from "react-router-dom";
import "./Documents.css"; // Import your CSS file

export default function Documents() {
  const [folders, setFolders] = useState([]);
  const [docs, setDocs] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [openFolder, setOpenFolder] = useState(null);

  
const navigate=useNavigate();
  useEffect(() => {
    const loadData = async () => {
      try {
        const [folderRes, docsRes] = await Promise.all([
          fetchFolders(),
          fetchDocumentsMetadata(),
        ]);
        setFolders(folderRes.data || []);
        setDocs(docsRes.data || []);
      } catch (err) {
        console.error("Error fetching data:", err);
        setError("Failed to load documents or folders");
      } finally {
        setLoading(false);
      }
    };
    loadData();
  }, []);

  // Get documents by folderId
  const getDocsByFolder = (folderId) =>
    docs.filter((doc) => doc.folderId === folderId);

  if (loading) return <p className="loading">Loading...</p>;
  if (error) return <p className="error">{error}</p>;

  return (
    <div className="documents-page">
      <h1 className="page-title">📂 Your Folders</h1>

      {folders.length === 0 ? (
        <p className="no-folders">No folders available.</p>
      ) : (
        <div className="folders-list">
          {folders.map((folder) => {
            const folderDocs = getDocsByFolder(folder.fol_id);

            return (
              <div key={folder.fol_id} className="folder-card">
                {/* Folder Header */}
                <div
                  className="folder-header"
                  onClick={() =>
                    setOpenFolder(
                      openFolder === folder.fol_id ? null : folder.fol_id
                    )
                  }
                >
                  <span className="folder-name">📁 {folder.fol_name}</span>
                  <span className="folder-count">
                    {folderDocs.length} file(s)
                  </span>
                </div>

                {/* Documents inside folder */}
                {openFolder === folder.fol_id && (
                  <ul className="docs-list">
                    {folderDocs.length === 0 ? (
                      <li className="no-files">No files in this folder.</li>
                    ) : (
                      folderDocs.map((doc) => (
                        <li key={doc.doc_id} className="doc-item">
                          <span>📄 {doc.doc_name}</span>
                          <button
                            onClick={() =>
                              navigate(`/documentsfetch/${doc.doc_id}`)
                            }
                            className="open-doc-btn"
                          >
                            Open Document
                          </button>
                        </li>
                      ))
                    )}
                  </ul>
                )}
              </div>
            );
          })}
        </div>
      )}
    </div>
  );
}
