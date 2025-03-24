<div align="center">

# 💬 Java Socket Chat

**Multi-client chat application: threaded TCP server, Swing client, serialisable message protocol.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Java Swing](https://img.shields.io/badge/Java%20Swing-5382A1?style=for-the-badge) ![TCP Sockets](https://img.shields.io/badge/TCP%20Sockets-444444?style=for-the-badge) ![Computer Networks](https://img.shields.io/badge/Computer%20Networks-8250df?style=for-the-badge) ![2025](https://img.shields.io/badge/2025-2ea44f?style=for-the-badge)

</div>

---

## 📖 Overview

A client/server chat. Every client connection is handled by its own thread on the server; messages are typed objects (`Message` + `MessageType`) sent over object streams.

## ✨ Features

- Threaded server (`Server`, `SClient`) broadcasting to all connected clients
- Swing client UI (`AppMain`, `CClient`)
- Shared, serialisable message model

## 🚀 Getting Started

```bash
mvn compile
java -cp target/classes server.AppMain
java -cp target/classes client.AppMain
```

## 📁 Project Structure

```text
java-socket-chat/
└── src/
    └── main/
```

## 🎓 Context

Lab project — Computer Networks, Fatih Sultan Mehmet Vakıf University, March 2025.

---

<div align="center">

Made by **[Yunus Emre Coşkun](https://github.com/yunusemrecskn)** · Computer Engineering @ Fatih Sultan Mehmet Vakıf University

</div>
