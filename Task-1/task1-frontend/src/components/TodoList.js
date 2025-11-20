import React from "react";
import TodoItem from "./TodoItem";

export default function TodoList({ todos, deleteTodo, toggleComplete, updateTodo }) {
  return (
    <div>
      {todos.map((t) => (
        <TodoItem
          key={t.id}
          todo={t}
          deleteTodo={deleteTodo}
          toggleComplete={toggleComplete}
          updateTodo={updateTodo}
        />
      ))}
    </div>
  );
}
