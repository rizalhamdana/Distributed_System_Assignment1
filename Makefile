# Makefile for Java RMI Calculator Project

# Directories
SRC_DIR := src/main/java
TEST_DIR := src/test/java
TARGET_CLASSES := target/classes
TARGET_TEST_CLASSES := target/test-classes

# JUnit 5 standalone jar (adjust path if necessary)
JUNIT_JAR := junit-platform-console-standalone-1.10.2.jar

# Java commands
JAVAC := javac
JAVA := java

# Default target
all: compile

# Create target directories if they don't exist
$(TARGET_CLASSES):
	mkdir -p $(TARGET_CLASSES)

$(TARGET_TEST_CLASSES):
	mkdir -p $(TARGET_TEST_CLASSES)

# Compile main Java source files
compile: $(TARGET_CLASSES)
	$(JAVAC) -d $(TARGET_CLASSES) -cp $(SRC_DIR) $(SRC_DIR)/*.java

# Run the RMI server
run-server: compile
	$(JAVA) -cp $(TARGET_CLASSES) CalculatorServer

# Run the client
run-client: compile
	$(JAVA) -cp $(TARGET_CLASSES) CalculatorClient

# Compile test classes

# Run all tests using Maven (preferred)
test:
	mvn clean test

# Clean compiled classes
clean:
	rm -rf $(TARGET_CLASSES) $(TARGET_TEST_CLASSES)

# Help
help:
	@echo "Makefile commands:"
	@echo "  make compile        - Compile main Java classes"
	@echo "  make run-server     - Run the Calculator RMI server"
	@echo "  make run-client     - Run a client"
	@echo "  make compile-tests  - Compile test classes"
	@echo "  make test           - Run unit tests via Maven"
	@echo "  make clean          - Remove compiled classes"

