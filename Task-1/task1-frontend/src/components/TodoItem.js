import React, { useState } from "react";
import "./TodoItem.css";

export default function TodoItem({ todo, deleteTodo, toggleComplete, updateTodo }) {
  const [editMode, setEditMode] = useState(false);
  const [text, setText] = useState(todo.text);

  const handleSave = () => {
    updateTodo(todo.id, text);
    setEditMode(false);
  };

  return (
    <div className="todo-item">
      {editMode ? (
        <input
          className="edit-input"
          value={text}
          onChange={(e) => setText(e.target.value)}
        />
      ) : (
        <span
          className={`todo-text ${todo.completed ? "completed" : ""}`}
          onClick={() => toggleComplete(todo.id)}
        >
          {todo.text}
        </span>
      )}

      {editMode ? (
        <button className="todo-btn save-btn" onClick={handleSave}>Save</button>
      ) : (
        <button className="todo-btn edit-btn" onClick={() => setEditMode(true)}>Edit</button>
      )}

      <button className="todo-btn delete-btn" onClick={() => deleteTodo(todo.id)}>
        Delete
      </button>
    </div>
  );
}
