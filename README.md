# 💬 Java Socket Chat Application

### 🌐 Real-Time Two-Way Communication Using Java Sockets and Multithreading

**A terminal-based chat application built with Java TCP sockets, input/output streams, and multithreading.**

---

## 📖 Project Overview

The **Java Socket Chat Application** is a simple real-time messaging program that demonstrates client-server communication using Java networking and multithreading.

The application allows a **server** and a **client** to establish a TCP connection and exchange messages through their respective terminals.

Java's socket programming classes handle network communication, while separate threads allow both participants to send and receive messages concurrently.

This project provides hands-on experience with **Java Networking**, **Multithreading**, **Input/Output Streams**, and **Client-Server Architecture**.

> 💡 **Learning Project**
>
> This application is designed for educational purposes and local network testing. It supports one connected client per server run.

---

## 🎬 Project Demonstration

Watch the Java Socket Chat Application in action, including server initialization, client connection, and real-time two-way messaging.



https://github.com/user-attachments/assets/8079a654-01b3-4aa9-9dac-e94db2313655



---

## ✨ Key Features

| Feature | Description |
|---|---|
| 🖥️ **Server Application** | Starts a server and waits for an incoming client connection. |
| 💻 **Client Application** | Connects to the server using a hostname and port number. |
| 💬 **Real-Time Messaging** | Enables messages to be exchanged over an established TCP connection. |
| 🔄 **Two-Way Communication** | Allows both the server and client to send and receive messages. |
| 🧵 **Multithreading** | Handles sending and receiving concurrently using separate threads. |
| 🌐 **TCP Socket Communication** | Uses TCP to provide a reliable, ordered byte stream. |
| 📥 **Message Receiving** | Uses `DataInputStream` to receive incoming messages. |
| 📤 **Message Sending** | Uses `DataOutputStream` to send outgoing messages. |
| ⌨️ **Terminal Interface** | Allows users to communicate through command-line windows. |

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| ☕ **Java** | Core programming language |
| 🌐 **Socket Programming** | Establishes network communication |
| 🧵 **Multithreading** | Enables concurrent sending and receiving |
| 🔗 **TCP** | Provides reliable, ordered communication |
| 📥 **DataInputStream** | Reads data from the socket input stream |
| 📤 **DataOutputStream** | Writes data to the socket output stream |
| ⌨️ **Command Line** | Provides the terminal-based chat interface |

---

## 🏗️ System Architecture

The application follows a **Client-Server Architecture**.

The server listens for an incoming connection on port `6666`. The client connects to the server using `localhost` and the same port number.

Once the connection is established, both applications can exchange messages.

```text
┌───────────────────────────┐
│       SERVER APPLICATION  │
│                           │
│        Server2.java       │
│                           │
│  ┌─────────────────────┐  │
│  │   Sending Thread    │  │
│  ├─────────────────────┤  │
│  │  Receiving Thread   │  │
│  └─────────────────────┘  │
└─────────────┬─────────────┘
              │
              │ TCP Connection
              │ Port 6666
              │
              ↕
       Two-Way Messaging
              ↕
              │
              │
┌─────────────┴─────────────┐
│       CLIENT APPLICATION  │
│                           │
│        Client2.java       │
│                           │
│  ┌─────────────────────┐  │
│  │   Sending Thread    │  │
│  ├─────────────────────┤  │
│  │  Receiving Thread   │  │
│  └─────────────────────┘  │
└───────────────────────────┘
```

---

## ⚙️ How the Application Works

### 🖥️ 1. Server Initialization

The server application starts first and creates a `ServerSocket` on port `6666`.

It waits for an incoming client connection using the socket's `accept()` method.

**Responsibilities**

- Initialize the server socket.
- Listen for a client connection.
- Accept the incoming connection.
- Exchange messages with the connected client.

### 💻 2. Client Connection

The client application connects to the server using the hostname and port number.

**Connection Details**

| Parameter | Value |
|---|---|
| 🌐 **Hostname** | `localhost` |
| 🔢 **Port Number** | `6666` |
| 🔗 **Protocol** | TCP |

Once the connection is established, the client can send and receive messages.

### 📤 3. Sending Messages

When a participant types a message and presses Enter, the application sends the message through the socket using `DataOutputStream`.

The message travels over the TCP connection to the other participant.

### 📥 4. Receiving Messages

The receiving thread waits for incoming messages using `DataInputStream`.

When a message arrives, the application reads it and displays it in the terminal.

### 🧵 5. Concurrent Communication

Separate threads handle sending and receiving.

This allows a participant to receive an incoming message while preparing their own message.

---

## 🧵 Multithreading in the Chat Application

Multithreading is an important part of this project.

Network communication can involve waiting for incoming data. Using separate threads allows the application to handle keyboard input and incoming messages concurrently.

### 🔄 Thread Responsibilities

| Thread | Responsibility |
|---|---|
| 📤 **Sending Thread** | Reads user input and sends messages to the connected participant. |
| 📥 **Receiving Thread** | Waits for incoming messages and displays them in the terminal. |

### ✅ Benefits of Multithreading

- **Concurrent Communication** — Sending and receiving can happen at the same time.
- **Responsive Interface** — Incoming messages can be displayed while the user enters text.
- **Separation of Tasks** — Sending and receiving have distinct responsibilities.
- **Practical Learning** — Demonstrates how Java threads work with network streams.

---

## 🌐 Java Socket Programming Concepts

### 🔌 `ServerSocket`

The `ServerSocket` class allows the server to listen for incoming TCP connections.

### 🔗 `Socket`

The `Socket` class represents an established network connection used to exchange data.

### 📥 `DataInputStream`

The `DataInputStream` class provides methods for reading data from an input stream.

### 📤 `DataOutputStream`

The `DataOutputStream` class provides methods for writing data to an output stream.

### 🧵 `Thread`

Java threads allow separate tasks to run concurrently within the application.

---

## 📂 Project Structure

```text
Java-Socket-Chat/
│
├── Server2.java
├── Client2.java
└── README.md
```

### 📁 File Responsibilities

| File | Responsibility |
|---|---|
| 🖥️ **Server2.java** | Starts the server, accepts the client connection, and handles chat communication. |
| 💻 **Client2.java** | Connects to the server and participates in two-way messaging. |
| 📝 **README.md** | Documents the project, features, and execution steps. |

---

## ⚙️ Installation and Setup

Follow these steps to run the chat application on your computer.

### 📋 Prerequisites

| Requirement | Purpose |
|---|---|
| ☕ **Java Development Kit (JDK)** | Compiles and runs Java programs. |
| ⌨️ **Terminal or Command Prompt** | Runs the server and client applications. |
| 💻 **IntelliJ IDEA** | Optional IDE for running and editing the project. |

### 1️⃣ Verify Java Installation

Open your terminal and run

```bash
java -version
```

Check the Java compiler

```bash
javac -version
```

Both commands should display version information.

### 2️⃣ Open the Project Folder

Download the project files and open a terminal in the folder containing

```text
Server2.java
Client2.java
```

### 3️⃣ Compile the Java Files

Run the following command

```bash
javac Server2.java Client2.java
```

Successful compilation creates the corresponding `.class` files.

### 4️⃣ Start the Server

Open the first terminal and run

```bash
java Server2
```

The server will wait for a client connection on port `6666`.

### 5️⃣ Start the Client

Open a second terminal in the same project folder and run

```bash
java Client2
```

The client will attempt to connect to the server.

### 6️⃣ Start Chatting

After the connection is established

1. Type a message in the server terminal.
2. Press **Enter** to send it.
3. View the message in the client terminal.
4. Type a reply in the client terminal.
5. Press **Enter** to send the reply.

Both sides can continue exchanging messages.

> ⚠️ **Important**
>
> Always start `Server2` before `Client2` so the server is ready to accept the connection.

---

## 💻 Run Using IntelliJ IDEA

### 🚀 Execution Steps

1. Open the project in **IntelliJ IDEA**.
2. Make sure a JDK is configured for the project.
3. Confirm that the source files are named `Server2.java` and `Client2.java`.
4. Run the `Server2` class first.
5. Run the `Client2` class in a separate run window.
6. Enter messages in either console.

### 📝 Main Method Compatibility

For compatibility across Java versions and IDE configurations, use the standard main method signature in both classes.

```java
public static void main(String[] args)
```

The public class names should match their filenames.

---

## 💬 Example Chat Session

The following example illustrates the expected communication flow.

### 🖥️ Server Terminal

```text
Server started.
Waiting for client connection...

Client connected.

You: Hello Client!
Client: Hello Server!
```

### 💻 Client Terminal

```text
Connected to server.

Server: Hello Client!
You: Hello Server!
```

*The exact console messages may differ depending on the implementation.*

---

## 🔍 Common Errors and Solutions

| Error | Possible Solution |
|---|---|
| `Connection refused` | Start the server first and check that the client uses the correct port. |
| `Address already in use` | Check whether another process is using port `6666`. |
| `Could not find or load main class` | Compile the files and run the commands from the correct folder. |
| `javac is not recognized` | Install a JDK and configure the Java PATH. |
| `Main method not found` | Use the standard `public static void main(String[] args)` signature. |
| `Connection reset` | Check whether the other application has closed its socket or terminated. |

---

## 🎯 Concepts Practiced

This project demonstrates several important Java programming concepts.

### 🌐 Network Programming

- TCP communication
- Client-server architecture
- Socket creation
- Connection establishment
- Network data transmission

### 🧵 Multithreading

- Concurrent task execution
- Separate sending and receiving tasks
- Thread lifecycle fundamentals
- Coordination of network operations

### 📥 Input and Output Streams

- Reading data from sockets
- Writing data to sockets
- Using `DataInputStream`
- Using `DataOutputStream`

### ☕ Core Java

- Object-oriented programming
- Java classes and methods
- Exception handling
- Console input and output
- Application execution

---

## 🔐 Security Considerations

The application is intended for learning and local testing.

The TCP connection does not provide encryption or user authentication by itself.

Before extending the application for communication over untrusted networks, consider adding

- 🔒 **Encryption** — Protect messages in transit using TLS.
- 👤 **Authentication** — Verify the identity of connecting users.
- ✅ **Input Validation** — Validate incoming messages.
- 🛡️ **Connection Handling** — Handle unexpected disconnections and release resources safely.

> ⚠️ Avoid sending passwords, personal information, or other sensitive data through the current chat application.

---

## 🚀 Future Improvements

Possible enhancements for future versions include

| Improvement | Description |
|---|---|
| 👥 **Multiple Clients** | Allow several clients to connect to one server. |
| 🖼️ **Graphical Interface** | Build a desktop chat interface using Swing or JavaFX. |
| 🔐 **Secure Communication** | Add TLS encryption to protect network traffic. |
| 👤 **Usernames** | Identify participants with unique display names. |
| 📜 **Message History** | Save and display previous conversations. |
| 📁 **File Sharing** | Support transferring files between participants. |
| 🛑 **Graceful Shutdown** | Add a command to close connections and release resources cleanly. |
| 🔄 **Reconnection** | Allow clients to reconnect after a connection is lost. |
| 🌍 **Remote Connections** | Support connections across different machines with appropriate network configuration and security. |

---

## 💡 Project Highlights

- **Real-Time Communication** — Exchange messages through an established TCP connection.
- **Concurrent Processing** — Use separate threads for sending and receiving.
- **Simple Architecture** — Organize communication into server and client applications.
- **Lightweight Implementation** — Built using Java's standard networking and I/O classes.
- **Educational Value** — Practice networking and multithreading through a working application.

---

## 📚 Learning Outcomes

Building this project helped me understand

- ☕ **Java Networking** — Establishing communication using sockets.
- 🧵 **Multithreading** — Running sending and receiving tasks concurrently.
- 🌐 **TCP Protocol** — Understanding reliable, ordered data communication.
- 📥 **Java Streams** — Reading and writing data across a network connection.
- 🏗️ **Client-Server Architecture** — Understanding how clients connect to listening servers.
- 🛠️ **Debugging** — Identifying connection, compilation, and runtime errors.
- 💻 **Command-Line Execution** — Compiling and running Java applications from terminals.

---

## 👨‍💻 Author

**Tinesh Bhangale**

**Project** — Java Socket Chat Application

**Technologies** — Java, Socket Programming, Multithreading, TCP, and I/O Streams

---

## 💜 Thank You

Thank you for exploring this project!

The **Java Socket Chat Application** was built to strengthen my understanding of network programming, concurrent execution, and real-time communication in Java.

⭐ If you find this project useful for learning Java, consider giving the repository a star.

---

**💬 Java Socket Chat Application**

*Built with Java, Socket Programming, and Multithreading.*
