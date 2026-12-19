# Java Socket Chat

A simple two-way chat program built with Java socket programming. A server and one client connect over TCP and can send messages to each other through their terminals.

## How it works

- `Server2.java` starts a server on port `6666` and waits for a client connection.
- `Client2.java` connects to the server using `localhost` and port `6666`.
- `DataInputStream` and `DataOutputStream` receive and send messages.
- Separate threads handle sending and receiving, so both sides can chat at the same time.

This project is a learning exercise in basic networking and multithreading. It supports one client connection per server run and is designed for local testing.

## Requirements

- Java Development Kit (JDK)
- An IDE such as IntelliJ IDEA, or a terminal for compiling and running Java files

## Run in IntelliJ IDEA

1. Open the project and make sure the files are named `Server2.java` and `Client2.java`, matching their public class names.
2. Run `Server2` first. It will wait for a client.
3. Run `Client2` in a separate run window.
4. Type a message in either window and press Enter to send it.

If your Java setup does not recognize `static void main()`, change each entry point to the standard signature:

```java
public static void main(String[] args)
```

## Run from a terminal

From the folder containing both source files:

```bash
javac Server2.java Client2.java
```

Then open two terminals. Start the server in the first:

```bash
java Server2
```

Start the client in the second:

```bash
java Client2
```

Start the server before the client so it is ready to accept the connection.

## Concepts practiced

- TCP sockets with `ServerSocket` and `Socket`
- Sending and receiving data with input and output streams
- Running concurrent tasks with Java threads
- Client-server communication

## Possible next steps

Add support for multiple clients, a way to close the connection cleanly, and a graphical user interface.
