import React, { useEffect, useState } from "react";
import { Box, Button, Card, CardContent, Chip, Divider, Stack, TextField, Typography } from "@mui/material";
import api from "../api/axios.js";
import NoteForm from "./NoteForm.jsx";

export default function NotesPanel() {
  const [notes, setNotes] = useState([]);
  const [query, setQuery] = useState("");
  const [showForm, setShowForm] = useState(false);

  const loadNotes = async () => {
    const { data } = await api.get("/notes", { params: { page: 0, size: 10 } });
    setNotes(data.data.content || []);
  };

  const search = async () => {
    const { data } = await api.get("/notes/search", { params: { q: query, page: 0, size: 10 } });
    setNotes(data.data.content || []);
  };

  useEffect(() => {
    loadNotes();
  }, []);

  return (
    <Card sx={{ minHeight: 500 }}>
      <CardContent>
        <Stack direction={{ xs: "column", sm: "row" }} spacing={2} justifyContent="space-between">
          <Typography variant="h6">Notes</Typography>
          <Button variant="contained" onClick={() => setShowForm(!showForm)}>
            {showForm ? "Close" : "New Note"}
          </Button>
        </Stack>
        {showForm && <NoteForm onSaved={loadNotes} />}
        <Box sx={{ mt: 2, display: "flex", gap: 1 }}>
          <TextField
            fullWidth
            placeholder="Search notes"
            value={query}
            onChange={(e) => setQuery(e.target.value)}
            size="small"
          />
          <Button variant="outlined" onClick={search}>Search</Button>
        </Box>
        <Divider sx={{ my: 2 }} />
        <Stack spacing={2}>
          {notes.map((note) => (
            <Card key={note.id} variant="outlined">
              <CardContent>
                <Stack direction="row" justifyContent="space-between" alignItems="center">
                  <Typography variant="subtitle1">{note.title}</Typography>
                  {note.favorite && <Chip label="Favorite" color="secondary" size="small" />}
                </Stack>
                <Typography variant="body2" color="text.secondary" sx={{ mt: 1 }}>
                  {note.content}
                </Typography>
                {note.category && (
                  <Chip label={note.category.name} size="small" sx={{ mt: 1 }} />
                )}
              </CardContent>
            </Card>
          ))}
        </Stack>
      </CardContent>
    </Card>
  );
}
