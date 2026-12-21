#!/bin/bash
set -eu
core=${1:?Supply the absolute path to the Processing 4 core jar}
out=$(mktemp -d)
mkdir -p "$out/TurnTrace/library" "$out/classes"
javac --release 17 -cp "$core" -d "$out/classes" src/turntrace/*.java
jar cf "$out/TurnTrace/library/TurnTrace.jar" -C "$out/classes" .
cp -R src examples LICENSE README.md library.properties "$out/TurnTrace/"
javac --release 17 -cp "$core:$out/TurnTrace/library/TurnTrace.jar" -d "$out/test" tests/Check.java
java -ea -Djava.awt.headless=true -cp "$core:$out/TurnTrace/library/TurnTrace.jar:$out/test" Check
javadoc -quiet -Xdoclint:all,-missing -classpath "$core" -d "$out/TurnTrace/reference" src/turntrace/*.java
(cd "$out" && zip -qr TurnTrace.zip TurnTrace)
cp "$out/TurnTrace.zip" ../TurnTrace.zip
cp ../TurnTrace.zip ../TurnTrace.pdex
cp library.properties ../TurnTrace.txt
