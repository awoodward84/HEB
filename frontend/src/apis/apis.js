const API_BASE_URL = "http://localhost:8080/api/v1";

const getScores = async (params, userRole) => {
  try {
    // Add the X-User-Role header to the fetch call.
    const response = await fetch(
      `${API_BASE_URL}/scores?${params.toString()}`,
      {
        headers: { "X-User-Role": userRole },
      }
    );
    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }
    const result = await response.json();

    return result;
  } catch (e) {
    console.error("Error fetching scores:", e);
    throw new Error("Failed to fetch scores. Please try again later.");
  }
};

const getPlayers = async (userRole, playerSearchTerm) => {
  try {
    const response = await fetch(
      `${API_BASE_URL}/players/search?name=${playerSearchTerm}`,
      {
        headers: { "X-User-Role": userRole },
      }
    ); // Adding the Auth header to the backend API call
    const result = await response.json();
    return result;
  } catch (e) {
    console.error("Error fetching players:", e);
    throw new Error("Failed to get players. Please try again later.");
  }
};

const getCourses = async (userRole, courseSearchTerm) => {
  try {
    const response = await fetch(
      `${API_BASE_URL}/courses/search?name=${courseSearchTerm}`,
      {
        headers: { "X-User-Role": userRole },
      }
    ); // Adding the Auth header to the backend API call
    const result = await response.json();
    return result;
  } catch (e) {
    console.error("Error fetching courses:", e);
    throw new Error("Failed to fetch courses. Please try again later.");
  }
};

const postCsv = async (userRole, formData) => {
  try {
    const response = await fetch(`${API_BASE_URL}/upload-csv`, {
      method: "POST",
      body: formData,
      // Add the X-User-Role header to the fetch call
      headers: { "X-User-Role": userRole },
    });

    if (!response.ok) {
      throw new Error("Upload failed.");
    }
    return response;
  } catch (e) {
    console.error("Upload error:", e);
    throw new Error("Failed to upload CSV. Please try again later.");
  }
};

export { getScores, getPlayers, getCourses, postCsv };
