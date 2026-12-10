.PHONY: build run clean

build: Playground.java
	javac -cp out -sourcepath . -d out Playground.java;

run: out/Playground.class
	java -cp out Playground;

out/Playground.class: build;

clean:
	rm -rf out;