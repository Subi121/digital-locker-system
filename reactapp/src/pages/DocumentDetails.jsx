
import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { downloadDocument, fetchDocumentById,deleteDocument } from "../services/api";
import "./DocumentDetails.css";

import { useNavigate } from "react-router-dom";
export default function DocumentDetails() {
  const { id } = useParams(); // get document ID from URL
  const [doc, setDoc] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
   const navigate = useNavigate();

  // Load the selected document metadata
  useEffect(() => {
  const loadDocument = async () => {
    try {
      console.log("Fetching document with ID:", id);
      const res = await fetchDocumentById(id);
      console.log("Backend response:", res);

      if (!res.data) {
        setError("Document response empty");
      } else {
        setDoc(res.data);
      }
    } catch (err) {
      console.error("Error fetching document:", err.response?.data || err.message);
      setError("Failed to load document");
    } finally {
      setLoading(false);
    }
  };

  loadDocument();
}, [id]);


  // Download document
  const handleDownload = async () => {
    try {
      const res = await downloadDocument(id);
      const url = window.URL.createObjectURL(new Blob([res.data]));
      const link = document.createElement("a");
      link.href = url;
      link.setAttribute("download", doc.doc_name);
      document.body.appendChild(link);
      link.click();
      link.remove();
    } catch (err) {
      alert("Download failed");
    }
  };

  // Optional: handleDelete can be added if needed
// 🔥 Delete handler
  const handleDelete = async () => {
    if (window.confirm("Are you sure you want to delete this document?")) {
      try {
        await deleteDocument(id);
        alert("Document deleted successfully.");
        navigate("/"); // redirect to homepage or documents list
      } catch (err) {
        alert("Failed to delete document.");
      }
    }
  };

  if (loading) return <p>Loading...</p>;
  if (error) return <p className="text-red-500">{error}</p>;

  return (
    
    
 
    <div className="doc-container">
    <div className="doc-card">
      <h1>📄 {doc.doc_name}</h1>
      <p><strong>Folder ID:</strong> {doc.folderId}</p>
      <p><strong>Uploaded by User ID:</strong> {doc.userId}</p>
      {/* <p><strong>Uploaded on:</strong> {doc.uploadDate || "N/A"}</p> */}
<div className="doc-actions">
      <button className="doc-btn" onClick={handleDownload}>
        ⬇ Download
      </button>
     

<button className="doc-btn doc-btn-delete" onClick={handleDelete} >
  🗑 Delete
</button>
</div>
      {doc.doc_type?.startsWith("image") && (
        <div className="doc-preview">
          <p>🔍 Preview:</p>
          {/* <img
            src={`http://localhost:8080/documents/download/${id}`}
            alt={doc.doc_name}
          /> */}
        </div>
      )}
    </div>
  </div>
);


}
