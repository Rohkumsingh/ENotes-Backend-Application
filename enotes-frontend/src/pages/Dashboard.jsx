import React from "react";
import { Box, Button, Container, Grid, Typography } from "@mui/material";
import { useAuth } from "../context/AuthContext.jsx";
import NotesPanel from "../components/NotesPanel.jsx";
import TodosPanel from "../components/TodosPanel.jsx";

export default function Dashboard() {
  const { logout } = useAuth();

  return (
    <Container maxWidth="xl" sx={{ py: 4 }}>
      <Box sx={{ display: "flex", alignItems: "center", justifyContent: "space-between", mb: 3 }}>
        <Box>
          <Typography variant="h4">E-Notes Dashboard</Typography>
          <Typography variant="body2" color="text.secondary">Your notes and tasks at a glance.</Typography>
        </Box>
        <Button variant="outlined" onClick={logout}>Logout</Button>
      </Box>
      <Grid container spacing={3}>
        <Grid item xs={12} lg={7}>
          <NotesPanel />
        </Grid>
        <Grid item xs={12} lg={5}>
          <TodosPanel />
        </Grid>
      </Grid>
    </Container>
  );
}
