import React from "react";

const TodoItem = ({ todo, deleteTodo, updateTodo }) => {
  const handleCheckbox = () => {
    updateTodo(todo.id, { ...todo, completed: !todo.completed });
  };

  return (
    <div className={`todo-item ${todo.completed ? "completed" : ""}`}>
      <input
        type="checkbox"
        checked={todo.completed}
        onChange={handleCheckbox}
      />
      <div className="todo-text">
        <h3>{todo.title}</h3>
        <p>{todo.description}</p>
      </div>
      <button onClick={() => deleteTodo(todo.id)}>🗑 Delete</button>
    </div>
  );
};

export default TodoItem;
