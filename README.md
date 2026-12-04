# DSA Quick Prep

**Learn the fundamentals. Practise the patterns. Prepare for technical interviews.**

[![Language: Java](https://img.shields.io/badge/Language-Java-E76F00?style=flat-square)](https://dev.java/)
[![JDK: 26](https://img.shields.io/badge/JDK-26-007396?style=flat-square)](https://jdk.java.net/26/)
[![License: MIT](https://img.shields.io/badge/License-MIT-green?style=flat-square)](LICENSE)
![Focus: DSA and placements](https://img.shields.io/badge/Focus-DSA%20%26%20Placements-24292f?style=flat-square)

## Overview

DSA Quick Prep is a Java-based learning repository for revising programming fundamentals, data structures and algorithms, and preparing for campus placements and technical coding interviews.

It brings together topic-wise examples, algorithm implementations, problem-solving exercises and revision material in one lightweight repository. The aim is to build intuition through hands-on practice rather than simply memorising solutions.

This is a learning collection, not a production library or an exhaustive DSA curriculum.

## Explore the topics

| Topic | What to practise | Source |
| --- | --- | --- |
| Java fundamentals | Conditional statements, switch, functions and numerical exercises | [Java basics](src/JAVA_Basics) |
| Patterns | Nested loops, star patterns and advanced pattern exercises | [Patterns](src/Patterns) |
| Arrays | One-dimensional arrays, two-dimensional arrays and matrix transposition | [Arrays](src/Arrays) |
| Strings | String operations, reversal, substrings, replacement and StringBuilder | [Strings](src/Strings) |
| Bit manipulation | Get, set, clear, update and toggle bits; binary conversion, set-bit counting and powers of two | [Bit manipulation](src/Bit_Manipulation) |
| Sorting | Bubble sort, selection sort and insertion sort | [Sorting techniques](src/Sorting_Techniques) |
| Recursion | Factorial and progressively more challenging recursive exercises | [Recursion](src/Recursion) |
| Placement preparation | A collection of coding practice exercises for revision | [Quick placement prep](src/Quick_Placement_Preps) |

## Repository structure

```text
DSA_Quick_Prep/
├── src/
│   ├── JAVA_Basics/
│   │   └── Functions/
│   ├── Patterns/
│   ├── Arrays/
│   ├── Strings/
│   ├── Bit_Manipulation/
│   ├── Sorting_Techniques/
│   ├── Recursion/
│   ├── Quick_Placement_Preps/
│   └── Main.java
├── .idea/
├── APNC.iml
├── .gitignore
├── LICENSE
└── README.md
```

## Getting started

### Prerequisites

- Git (optional if you download the repository as a ZIP).
- JDK 26, matching the checked-in IntelliJ project configuration. Some examples use the no-argument `static void main()` entry point, so older Java releases may not run them unchanged.
- IntelliJ IDEA or a Java-compatible editor. A terminal and the JDK are sufficient for individual examples.

### 1. Clone the repository

```bash
git clone https://github.com/saileshchikkam/DSA_Quick_Prep.git
cd DSA_Quick_Prep
```

### 2. Run an example

Open the project in IntelliJ IDEA, select JDK 26, and run a class containing an executable main method.

Alternatively, compile and run the bubble sort example from the repository root:

```bash
javac -d out src/Sorting_Techniques/Bubble_Sort.java
java -cp out Sorting_Techniques.Bubble_Sort
```

Expected output from the example's current input:

```text
[1, 2, 3, 7, 8]
```

Choose an individual example rather than relying on `src/Main.java` as a central launcher.

## Suggested learning path

1. **Strengthen fundamentals:** revise Java syntax, control flow, functions and nested loops.
2. **Practise data handling:** work through arrays, matrices and strings.
3. **Build algorithmic thinking:** understand the sorting algorithms and their complexity.
4. **Explore problem-solving techniques:** practise bit manipulation and recursion.
5. **Prepare for interviews:** revisit the placement exercises, solve them without looking at the solutions, then explain your approach aloud.

For each exercise, identify the input and expected output, try a solution independently, dry-run it, test edge cases, and analyse time and space complexity.

## Sorting complexity reference

| Algorithm | Best case | Average case | Worst case | Auxiliary space |
| --- | --- | --- | --- | --- |
| Bubble sort (without early exit, as in this repository) | O(n²) | O(n²) | O(n²) | O(1) |
| Selection sort | O(n²) | O(n²) | O(n²) | O(1) |
| Insertion sort (standard implementation) | O(n) | O(n²) | O(n²) | O(1) |

These are standard algorithmic complexity bounds, not measured benchmarks.

## Learning repository status

The repository includes work-in-progress exercises, commented-out alternatives and standalone examples. For instance, the spiral-order matrix file is currently a scaffold. Not every source file is a complete runnable solution, and the repository does not currently include an automated test suite.

## Contributing

Corrections and improvements are welcome. If you contribute:

- Keep examples focused and readable.
- Include a concise explanation of the approach and complexity where relevant.
- Test normal inputs and edge cases.
- Preserve attribution and applicable licenses for any external material.
- Open an issue or pull request describing the proposed change.

## License

Original repository code and documentation are available under the [MIT License](LICENSE). Third-party material, if any, remains subject to its applicable rights and terms.

## Maintainer

**[Sailesh Chikkam](https://github.com/saileshchikkam)**

A personal learning collection for Java, algorithms, problem-solving and technical interview preparation.
