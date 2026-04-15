#!/bin/bash

echo "Installing CLI Task Tracker..."

# Set install location
INSTALL_DIR="/usr/local/bin"
JAR_NAME="cli.jar"

# Copy jar
cp target/clitasktracker-1.0-SNAPSHOT.jar $INSTALL_DIR/$JAR_NAME

# Create executable wrapper
echo '#!/bin/bash
java -jar /usr/local/bin/cli.jar "$@"' > $INSTALL_DIR/cli

# Make executable
chmod +x $INSTALL_DIR/cli

echo "✅ Installed! You can now run: cli"