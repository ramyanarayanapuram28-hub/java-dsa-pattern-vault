# Java DSA & Pattern Vault

Daily habit repository tracking Java DSA patterns, time/space complexity, and core problem-solving takeaways.

## Pattern Progress

| Pattern | Core Focus | Solved | Key Rule |
| :--- | :--- | :---: | :--- |
| `arrays-hashing` | Frequency maps, prefix sums, sorting | 1 | Trade O(n) space for O(1) average lookup |
| `sliding-window` | Fixed/variable windows, substring/subarray bounds | 0 | Move pointers cleanly while preserving window validity |
| `trees-graphs` | DFS, BFS, recursion, graph traversal | 0 | Track visited nodes to avoid cycles |
| `dp` | State definition, base cases, memoization/tabulation | 0 | Define state meaning before writing transitions |

## Daily Habit
- Commit a solved Java problem or a meaningful refactor most days.
- Include time and space complexity plus one takeaway per solution.

# Java DSA & Pattern Vault

Daily habit repository in VS Code focused on mastering core DSA patterns, writing clean Java solutions, documenting time and space complexity, and maintaining a steady GitHub commit habit.

## Repository Structure

```text
java-dsa-pattern-vault/
├── README.md
├── .gitignore
├── arrays-hashing/
│   └── TwoSum.java
├── sliding-window/
│   └── LongestSubstringWithoutRepeating.java
├── trees-graphs/
│   └── NumberOfIslands.java
└── dp/
    └── CoinChange.java

    javac arrays-hashing\TwoSum.java
java -cp arrays-hashing TwoSum

javac sliding-window\LongestSubstringWithoutRepeating.java
java -cp sliding-window LongestSubstringWithoutRepeating

javac trees-graphs\NumberOfIslands.java
java -cp trees-graphs NumberOfIslands

javac dp\CoinChange.java
java -cp dp CoinChange


