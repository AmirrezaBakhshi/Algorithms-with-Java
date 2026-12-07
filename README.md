# Algorithms with Java

[![CI](https://github.com/AmirrezaBakhshi/Algorithms-with-Java/actions/workflows/ci.yml/badge.svg)](https://github.com/AmirrezaBakhshi/Algorithms-with-Java/actions/workflows/ci.yml)

A focused Java implementation of classic algorithms from *Introduction to Algorithms (CLRS)*, with paired top-down and bottom-up dynamic-programming solutions and automated tests.

## Implemented algorithms

| Topic | Implementations | Time complexity |
|---|---|---|
| Rod cutting | Top-down with memoization, bottom-up tabulation | O(n²) |
| Matrix-chain multiplication | Top-down with memoization, bottom-up tabulation | O(n³) |
| 0/1 knapsack | Top-down with memoization, bottom-up tabulation | O(nW) |
| Binary counter | In-place bit increment | O(b) worst case per increment |

Here, **n** is the problem size, **W** is the knapsack capacity, and **b** is the number of bits.

## Requirements

- Java 17+
- Maven 3.8+

## Run the tests

```bash
mvn clean verify
```

GitHub Actions runs the same Maven verification on pushes and pull requests.

## Project layout

```text
src/
├── main/java/dev/amirreza/algorithms/
│   ├── amortized/BinaryCounter.java
│   └── dp/
│       ├── Knapsack01.java
│       ├── MatrixChainMultiplication.java
│       └── RodCutting.java
└── test/java/dev/amirreza/algorithms/
    ├── amortized/BinaryCounterTest.java
    └── dp/
        ├── Knapsack01Test.java
        ├── MatrixChainMultiplicationTest.java
        └── RodCuttingTest.java
```

## Design notes

- Top-down implementations use memoization; bottom-up implementations use iterative tabulation.
- Public methods validate inputs and use `long` for computed costs and revenues.
- Matrix-chain arithmetic uses checked operations to report overflow rather than silently wrap.
- Bottom-up 0/1 knapsack iterates capacity downward, ensuring each item is selected at most once.

This is an algorithm study/reference project, not a general-purpose algorithms framework.
