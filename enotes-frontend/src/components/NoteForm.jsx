import React, { useState } from "react";
import { Box, Button, MenuItem, Stack, TextField } from "@mui/material";
import api from "../api/axios.js";

export default function NoteForm({ onSaved }) {
  const [form, setForm] = useState({ title: "", content: "", favorite: false });
  const [files, setFiles] = useState([]);

  const onChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const onSubmit = async (e) => {
    e.preventDefault();
    const payload = new Blob([JSON.stringify(form)], { type: "application/json" });
    const formData = new FormData();
    formData.append("note", payload);
    Array.from(files).forEach((file) => formData.append("files", file));
    await api.post("/notes", formData, { headers: { "Content-Type": "multipart/form-data" } });
    setForm({ title: "", content: "", favorite: false });
    setFiles([]);
    onSaved();
  };

  return (
    <Box component="form" onSubmit={onSubmit} sx={{ mt: 2 }}>
      <Stack spacing={2}>
        <TextField name="title" label="Title" value={form.title} onChange={onChange} required />
        <TextField
          name="content"
          label="Content"
          value={form.content}
          onChange={onChange}
          required
          multiline
          rows={3}
        />
        <TextField name="favorite" select label="Favorite" value={form.favorite} onChange={onChange}>
          <MenuItem value={false}>No</MenuItem>
          <MenuItem value={true}>Yes</MenuItem>
        </TextField>
        <Button variant="outlined" component="label">
          Upload attachments
          <input hidden multiple type="file" onChange={(e) => setFiles(e.target.files)} />
        </Button>
        <Button type="submit" variant="contained">Save Note</Button>
      </Stack>
    </Box>
  );
}
