import React, { useState } from "react";
import { Button, MenuItem, Stack, TextField } from "@mui/material";
import api from "../api/axios.js";

export default function TodoForm({ onSaved }) {
  const [form, setForm] = useState({
    title: "",
    description: "",
    status: "TODO",
    priority: "MEDIUM"
  });

  const onChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const onSubmit = async (e) => {
    e.preventDefault();
    await api.post("/todos", form);
    setForm({ title: "", description: "", status: "TODO", priority: "MEDIUM" });
    onSaved();
  };

  return (
    <form onSubmit={onSubmit}>
      <Stack spacing={2} sx={{ mt: 2 }}>
        <TextField name="title" label="Title" value={form.title} onChange={onChange} required />
        <TextField name="description" label="Description" value={form.description} onChange={onChange} />
        <TextField name="status" select label="Status" value={form.status} onChange={onChange}>
          <MenuItem value="TODO">To-Do</MenuItem>
          <MenuItem value="IN_PROGRESS">In Progress</MenuItem>
          <MenuItem value="COMPLETED">Completed</MenuItem>
        </TextField>
        <TextField name="priority" select label="Priority" value={form.priority} onChange={onChange}>
          <MenuItem value="LOW">Low</MenuItem>
          <MenuItem value="MEDIUM">Medium</MenuItem>
          <MenuItem value="HIGH">High</MenuItem>
        </TextField>
        <Button type="submit" variant="contained">Save Task</Button>
      </Stack>
    </form>
  );
}
