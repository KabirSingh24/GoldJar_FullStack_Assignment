import React, { useState } from "react";
import "./TodoInput.css";

export default function TodoInput({ addTodo }) {
  const [text, setText] = useState("");

  const handleAdd = () => {
    if (!text.trim()) return;
    addTodo(text);
    setText("");
  };

  return (
    <div className="todo-input-row">
      <input
        className="todo-input-field"
        value={text}
        onChange={(e) => setText(e.target.value)}
        placeholder="Add new task..."
      />
      <button className="todo-add-btn" onClick={handleAdd}>
        Add
      </button>
    </div>
  );
}
