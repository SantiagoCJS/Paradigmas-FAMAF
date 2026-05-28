
JAVAC=javac
JAVA=java
LIB_DIR=lib
OUT_DIR=out

# Directory where spark is installed - CORREGIR ESTA RUTA
SPARK_FOLDER=/home/usuario/Escritorio/Paradigmas/spark/spark-4.0.0-bin-hadoop3

# Extra libraries to include, replace with your own .jars
CLASSPATH=$(OUT_DIR):$(LIB_DIR)/json-20231013.jar:$(SPARK_FOLDER)/jars/*

# Find all Java source files
SOURCES=$(shell find src -name "*.java")

# Default target - now respects ARGS
all: build run

# Create output directory if it doesn't exist and compile
build:
	mkdir -p $(OUT_DIR)
	$(JAVA_PATH)$(JAVAC) -cp $(CLASSPATH) -d $(OUT_DIR) $(SOURCES)

# Run the application
run:
	$(JAVA_PATH)$(JAVA) -cp $(CLASSPATH) FeedReaderMain $(ARGS)


# List available classes
list-classes:
	@echo "Available compiled classes:"
	@find $(OUT_DIR) -name "*.class" -type f | sed 's|$(OUT_DIR)/||' | sed 's|\.class$||' | sed 's|/|.|g'

# Clean compiled files
clean:
	rm -rf $(OUT_DIR)

# Debug target to check variables
debug:
	@echo "JAVA_PATH: $(JAVA_PATH)"
	@echo "JAVAC: $(JAVAC)"
	@echo "JAVA: $(JAVA)"
	@echo "OUT_DIR: $(OUT_DIR)"
	@echo "SPARK_FOLDER: $(SPARK_FOLDER)"
	@echo "CLASSPATH: $(CLASSPATH)"
	@echo "SOURCES: $(SOURCES)"

# Help target
help:
	@echo "Available targets:"
	@echo "  all         - Build and run (default)"
	@echo "  build       - Compile Java sources"
	@echo "  run         - Run the application"
	@echo "  run-ne      - Run with -ne parameter"
	@echo "  run-normal  - Run without parameters"
	@echo "  clean       - Remove compiled files"
	@echo "  debug       - Show variable values"
	@echo "  list-classes- Show available compiled classes"
	@echo "  help        - Show this help"
	@echo ""
	@echo "Examples:"
	@echo "  make run                 # Run without parameters"
	@echo "  make run ARGS=\"-ne\"      # Run with -ne parameter"
	@echo "  make run -- -ne          # Run with -ne parameter (alternative)"
	@echo "  make run-ne              # Run with -ne parameter (direct)"
	@echo "  make run ARGS=\"-ne -other\" # Run with multiple parameters"

.PHONY: all build run clean debug help
