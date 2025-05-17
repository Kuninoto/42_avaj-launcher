#!/usr/bin/env bash 

if [ $# -ne 1 ]; then
    echo "Usage: $0 <scenario_file>"
    exit 1
fi

mkdir -p bin

find * -name "*.java" > sources.txt
javac -d bin @sources.txt

java -cp bin ft.simulator.Simulator "$1"
