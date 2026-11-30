# Java Data Structures and Algorithms

Academic Java project developed during Computer Science studies by Williams William Ikpe. Prepared for portfolio publication.

## Requirements

- JDK 21 (compilation verified with this version)
- Terminal with Bash or Zsh

## BST_Assignment

Interactive binary search tree with insertion, deletion and three traversal orders.

From the repository root:

```bash
cd binary-search-tree
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
```

## StateSearchApp

Interactive substring search over US state names using the bad-character search algorithm.

From the repository root:

```bash
cd string-search
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
```

## Verification

Source compilation was checked using JDK 21. No automated test suite is included.
