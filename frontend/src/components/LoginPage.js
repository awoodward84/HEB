import { useState } from "react";
import { LogIn } from "lucide-react";
import { Box, Grid, Typography, TextField, Button, Alert } from "@mui/material";

const LoginPage = ({ onLogin }) => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");

  // Hardcoded user creds for demo
  const USERS = {
    admin: "admin123",
    user: "user123",
  };

  const handleLogin = (e) => {
    e.preventDefault();
    setError("");
    if (USERS[username] && USERS[username] === password) {
      onLogin(username, username === "admin" ? "admin" : "user");
    } else {
      setError("Invalid username or password.");
    }
  };

    return (
    <Grid container justifyContent="center" alignItems="center" sx={{ minHeight: "100vh", bgcolor: "grey.100", p: 2 }}>
      <Grid item xs={12} sm={8} md={4}>
        <Box sx={{ bgcolor: "white", p: 4, borderRadius: 2, boxShadow: 3 }}>
          <Box textAlign="center" mb={3}>
            <LogIn size={48} color="#4f46e5" />
          </Box>

          <Typography variant="h5" fontWeight="bold" textAlign="center" mb={3}>
            Sign In
          </Typography>

          {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}

          <Box component="form" onSubmit={handleLogin}>
            <TextField
              label="Username"
              fullWidth
              margin="normal"
              value={username}
              onChange={(e) => setUsername(e.target.value)}
              placeholder="e.g., admin or user"
            />
            <TextField
              label="Password"
              type="password"
              fullWidth
              margin="normal"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
            />
            <Button type="submit" variant="contained" fullWidth sx={{ mt: 2 }}>
              Login
            </Button>
          </Box>
        </Box>
      </Grid>
    </Grid>
  );
}
export default LoginPage;
