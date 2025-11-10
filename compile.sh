#!/bin/bash
echo "Compiling Java Quiz Application..."
javac src/*.java
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Run with: java -cp src QuizApp"
else
    echo "Compilation failed!"
fi
