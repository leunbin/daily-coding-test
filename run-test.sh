#!/bin/zsh

export JAVA_HOME="/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"

solution_dir="$1"

if [[ -z "$solution_dir" ]]; then
    echo "Solution directory is required."
    exit 1
fi

cd "$solution_dir" || exit 1

if ! javac Main.java; then
    echo
    echo "COMPILE ERROR!"
    exit 1
fi

if ! java Main < input.txt > output.txt; then
    echo
    echo "RUNTIME ERROR!"
    exit 1
fi

expected="$(sed 's/\r$//' expected.txt)"
actual="$(sed 's/\r$//' output.txt)"

if [[ "$expected" == "$actual" ]]; then
    echo
    echo "SAME!"
else
    echo
    echo "DIFFERENT!"
    echo
    diff -u \
        <(printf '%s\n' "$expected")
        <(printf '%s\n' "$actual")
    exit 1
fi