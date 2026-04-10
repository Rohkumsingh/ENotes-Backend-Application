import React, { useEffect, useState } from "react";
import { Box, Button, Card, CardContent, Chip, Divider, Stack, Typography } from "@mui/material";
import api from "../api/axios.js";
import TodoForm from "./TodoForm.jsx";

export default function TodosPanel() {
  const [todos, setTodos] = useState([]);
  const [showForm, setShowForm] = useState(false);

  const loadTodos = async () => {
    const { data } = await api.get("/todos", { params: { page: 0, size: 10 } });
    setTodos(data.data.content || []);
  };

  useEffect(() => {
    loadTodos();
  }, []);

  return (
    <Card sx={{ minHeight: 500 }}>
      <CardContent>
        <Stack direction={{ xs: "column", sm: "row" }} spacing={2} justifyContent="space-between">
          <Typography variant="h6">Todos</Typography>
          <Button variant="contained" onClick={() => setShowForm(!showForm)}>
            {showForm ? "Close" : "New Task"}
          </Button>
        </Stack>
        {showForm && <TodoForm onSaved={loadTodos} />}
        <Divider sx={{ my: 2 }} />
        <Stack spacing={2}>
          {todos.map((todo) => (
            <Card key={todo.id} variant="outlined">
              <CardContent>
                <Stack direction="row" justifyContent="space-between" alignItems="center">
                  <Typography variant="subtitle1">{todo.title}</Typography>
                  <Chip label={todo.status} size="small" />
                </Stack>
                {todo.description && (
                  <Typography variant="body2" color="text.secondary" sx={{ mt: 1 }}>
                    {todo.description}
                  </Typography>
                )}
                <Box sx={{ mt: 1 }}>
                  <Chip label={`Priority: ${todo.priority}`} size="small" color="secondary" />
                </Box>
              </CardContent>
            </Card>
          ))}
        </Stack>
      </CardContent>
    </Card>
  );
}
