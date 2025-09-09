import { postCsv } from "../apis/apis";
import { useState } from "react";
import {
  Upload,
  CheckCircle,
  XCircle,
} from "lucide-react";


// New component for CSV upload functionality. Now accepts the user role.
const CsvUploadForm = ({ onUploadSuccess, userRole }) => {
  const [file, setFile] = useState(null);
  const [loading, setLoading] = useState(false);
  const [uploadStatus, setUploadStatus] = useState(null); // 3 States: 'success', 'error', 'uploading'
  const [message, setMessage] = useState("");

  const handleFileChange = (e) => {
    const selectedFile = e.target.files[0];
    if (selectedFile && selectedFile.type === "text/csv") {
      setFile(selectedFile);
      setMessage(`Selected: ${selectedFile.name}`);
      setUploadStatus(null);
    } else {
      setFile(null);
      setMessage("");
      setUploadStatus("error");
      setMessage("Please select a valid CSV file.");
    }
  };

  const handleUpload = async () => {
    if (!file) {
      setUploadStatus("error");
      setMessage("No file selected.");
      return;
    }

    setLoading(true);
    setUploadStatus("uploading");
    setMessage("Uploading file...");

    const formData = new FormData();
    formData.append("file", file);

    try {
      const response = await postCsv(userRole, formData);
      if (!response.ok) {
        throw new Error("Upload failed.");
      }

      setUploadStatus("success");
      setMessage("File upload accepted. Processing in the background.");
      onUploadSuccess(); // Trigger a data refresh in the parent component.
    } catch (e) {
      console.error("Upload error:", e);
      setUploadStatus("error");
      setMessage(`Upload failed: ${e.message}`);
    } finally {
      setLoading(false);
      setFile(null);
    }
  };

  return (
    <div className="flex flex-col sm:flex-row items-center space-y-4 sm:space-y-0 sm:space-x-4">
      <label
        htmlFor="csv-upload"
        className="cursor-pointer flex items-center px-4 py-2 border border-gray-300 text-sm font-medium rounded-full text-gray-700 bg-white hover:bg-gray-100 transition-colors"
      >
        <Upload className="mr-2 h-5 w-5" />
        {file ? "Change File" : "Select CSV File"}
      </label>
      <input
        id="csv-upload"
        type="file"
        accept=".csv"
        onChange={handleFileChange}
        className="hidden"
        onClick={(e) => {
          e.target.value = null;
        }}
      />
      <button
        onClick={handleUpload}
        disabled={loading || !file}
        className="flex items-center px-6 py-3 border border-transparent text-sm font-medium rounded-full shadow-sm text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 transition-colors disabled:opacity-50 disabled:cursor-not-allowed"
      >
        {loading ? "Processing..." : "Upload"}
      </button>
      {uploadStatus === "uploading" && (
        <p className="flex items-center text-sm font-medium text-gray-600">
          <span className="animate-spin rounded-full h-4 w-4 border-b-2 border-indigo-600 mr-2"></span>{" "}
          {message}
        </p>
      )}
      {uploadStatus === "success" && (
        <p className="flex items-center text-sm font-medium text-green-600">
          <CheckCircle className="mr-1 h-4 w-4" /> {message}
        </p>
      )}
      {uploadStatus === "error" && (
        <p className="flex items-center text-sm font-medium text-red-600">
          <XCircle className="mr-1 h-4 w-4" /> {message}
        </p>
      )}
    </div>
  );
};

export default CsvUploadForm;