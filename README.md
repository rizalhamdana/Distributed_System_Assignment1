Java RMI Calculator Project
===========================

Overview
--------
This project implements a remote calculator using Java RMI with the following features:

- pushValue(int)      : Push a number onto the stack
- pushOperation(String): Perform max, min, gcd, or lcm on the stack
- pop()               : Remove and return the top value
- delayPop(int)       : Pop with delay in milliseconds
- isEmpty()           : Check if the stack is empty

The system supports multiple clients accessing a shared stack concurrently.

------------------------------------------------------------
## 1. Navigate to Project Root
------------------------------------------------------------
Change directory to your project root
```
cd ~/path/to/DistributedSystem_Assignment1
```
Replace `~/path/to/DistributedSystem_Assignment1` with the actual path on your system.


------------------------------------------------------------
## 2. Compile Java Files
------------------------------------------------------------
Compile all Java source files, outputting classes to target/classes
```
javac -d target/classes -cp src/main/java src/main/java/*.java
```

- `-d target/classes` specifies where compiled .class files go
- `-cp src/main/java` sets the classpath to resolve packages

------------------------------------------------------------
## 3. Launch the Server
------------------------------------------------------------
Run the server from the project root
```
java -cp target/classes CalculatorServer
```

Expected output:
```
Calculator server ready
```

Note: The server automatically creates the RMI registry on port 1099, so no manual rmiregistry command is needed.

------------------------------------------------------------
## 4. Run the Client(s)
------------------------------------------------------------
Run a client from the project root
```
java -cp target/classes CalculatorClient
```
You should see the results of your operations printed to the terminal.

------------------------------------------------------------
## 5. Simulate Multiple Clients
------------------------------------------------------------
To simulate multiple clients:

1. Open multiple terminal windows or tabs.
2. Run the client in each terminal:
```
java -cp target/classes CalculatorClient
```
Each client connects to the shared stack on the server.
Concurrent operations are protected using a semaphore in the server implementation.

------------------------------------------------------------
## 6. Run Unit Tests
------------------------------------------------------------


Run tests
```
mvn clean test
```
This will verify all remote methods, including concurrency with shared stack.

-----------------------------------------

## 7. Run Via Makefile
------------------------------------------------------------
Run
```
# Compile main classes
make compile

# Run the server
make run-server

# Run a client
make run-client

# Compile and run tests
make test

# Clean build files
make clean

```
This will verify all remote methods, including concurrency with shared stack.



-------------------
## 8. Notes
------------------------------------------------------------
- Ensure Java 11 or above is installed.
- Ensure Maven is installed and already added to the PATH of your computer
- Running via Makefile requires `make` installation in your computer
- Make sure CalculatorImplementation uses a semaphore to prevent race conditions.
- All client terminals must connect to the same RMI registry host and port.
- Always run commands from the project root for correct paths.
