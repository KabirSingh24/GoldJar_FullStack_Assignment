import React, { useEffect, useState, useRef } from "react";
import SockJS from "sockjs-client";
import { Client } from "@stomp/stompjs";

export default function Chat() {
  const [connected, setConnected] = useState(false);
  const [messages, setMessages] = useState([]);
  const [message, setMessage] = useState("");
  const stompClientRef = useRef(null);

  useEffect(() => {
    const client = new Client({
      webSocketFactory: () => new SockJS("http://localhost:8080/chat-websocket"),
      reconnectDelay: 5000,
      onConnect: () => {
        setConnected(true);
        client.subscribe("/topic/public", (msg) =>
          setMessages((prev) => [...prev, JSON.parse(msg.body)])
        );
      },
    });

    client.activate();
    stompClientRef.current = client;

    return () => client.deactivate();
  }, []);


  const sendMessage = () => {
    if (!message.trim() || !connected) return;

    const chatMsg = { sender: "User", message: message };

    stompClientRef.current.publish({
      destination: "/app/sendMessage",
      body: JSON.stringify(chatMsg),
    });

    setMessage("");
  };

  return (
    <div style={container}>
      <h2>Realtime Chat</h2>
      <div style={chatBox}>
        {messages.map((m, i) => (
          <div key={i} style={bubble}>
            <b>{m.sender}:</b> {m.message}
            <span style={time}>{m.timestamp}</span>
          </div>
        ))}
      </div>

      <div style={inputRow}>
        <input
          value={message}
          onChange={(e) => setMessage(e.target.value)}
          style={input}
          placeholder="Type message..."
        />
        <button style={btn} onClick={sendMessage}>
          Send
        </button>
      </div>
    </div>
  );
}

// Styles
const container = { width: "350px", margin: "40px auto" };
const chatBox = { height: "300px", border: "1px solid #ccc", padding: 10, overflowY: "scroll" };
const bubble = { background: "#eee", padding: 8, marginBottom: 8, borderRadius: 6, position: "relative" };
const time = { fontSize: "10px", float: "right", opacity: 0.6 };
const inputRow = { display: "flex", marginTop: 10 };
const input = { flex: 1, padding: 8 };
const btn = { padding: "8px 12px", marginLeft: 6 };
