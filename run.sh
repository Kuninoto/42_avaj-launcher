#!/usr/bin/env bash 

mkdir -p bin

find * -name "*.java" > sources.txt
javac -d bin @sources.txt

java -cp bin ft.simulator.Simulator
