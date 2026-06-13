#!/usr/bin/env bash
set -e

mkdir -p out
javac -d out $(find src/main/java -name "*.java")
java -cp out com.careertrack.Main

