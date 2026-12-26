# Java Competitive Programming Roadmap

Goal: go from Java-for-CP basics to contest-ready, covering the data structures,
algorithms and Java-specific speed tricks that show up across LeetCode,
Codeforces and AtCoder style problems.

How to use this roadmap: work top to bottom. Each stage lists concepts + a
practice task. Don't move on until you can write the patterns for a stage
without looking things up.

---

## Stage 0 — Java for CP Speed
- [ ] Single-file execution: `java Main.java` (no explicit `javac` step, JEP 330)
- [ ] Fast input: `BufferedReader` + `StringTokenizer`/`split`, vs. why `Scanner`
      is often too slow for large inputs
- [ ] Fast output: batch into a `StringBuilder`, one final `System.out.print`
- [ ] Core toolbox: `Arrays.sort`, `Collections.sort` + `Comparator`,
      `ArrayDeque` as stack/queue, `PriorityQueue`, `HashMap`/`HashSet`
- [ ] Primitive vs. boxed gotchas: `Integer` caching, autoboxing cost, `long`
      overflow

**Practice:** Solve 3–5 trivial I/O problems (read N ints, print sum/sorted/etc.)
using only `BufferedReader` + `StringBuilder`, timing them against a `Scanner`
version on a large generated input.

---

## Stage 1 — Arrays & Strings
- Prefix sums, difference arrays
- Two pointers, sliding window
- In-place array manipulation, rotation, partitioning
- `StringBuilder` mutation, `char[]` vs `String` immutability cost
- Common string patterns: anagram check, palindrome, substring search

**Practice:** 10–15 problems mixing prefix sums, two pointers and sliding window.

---

## Stage 2 — Sorting & Binary Search
- `Arrays.sort` (dual-pivot quicksort for primitives vs. TimSort for objects)
  and when stability matters
- Custom `Comparator`/`Comparable`
- Binary search on a sorted array, and binary search on the answer
- `Arrays.binarySearch`, `Collections.binarySearch`

**Practice:** Classic binary-search-on-answer problems (minimize the maximum,
maximize the minimum).

---

## Stage 3 — Recursion & Backtracking
- Base cases, recursion depth limits / stack overflow in Java
- Permutations, combinations, subsets
- Backtracking with pruning (N-Queens, Sudoku-style)
- Memoizing recursive calls (segue into DP)

**Practice:** Generate all permutations/subsets; solve one classic backtracking
puzzle with pruning.

---

## Stage 4 — Linked Lists
- Singly/doubly linked list implementation from scratch
- Fast/slow pointer (cycle detection, middle of list)
- Reversal (iterative and recursive)
- When to use `LinkedList` vs `ArrayDeque` vs `ArrayList` in CP

**Practice:** Reverse a list in groups of k; detect and remove a cycle.

---

## Stage 5 — Stacks & Queues
- `ArrayDeque` as the go-to stack/queue (faster than `Stack`/`LinkedList`)
- Monotonic stack / monotonic queue patterns
- Expression evaluation (infix → postfix, calculator problems)
- Sliding window maximum via deque

**Practice:** Next greater element, largest rectangle in histogram, sliding
window maximum.

---

## Stage 6 — Trees & BSTs
- Binary tree traversals (recursive + iterative with explicit stack)
- BST insert/delete/search, validate BST
- Lowest common ancestor
- `TreeMap`/`TreeSet` (red-black tree under the hood) and their ordered
  operations (`floor`, `ceiling`, `higher`, `lower`)

**Practice:** Implement all traversals iteratively; solve 3–4 LCA/BST problems
using `TreeMap`/`TreeSet` directly instead of a hand-rolled tree.

---

## Stage 7 — Heaps / Priority Queues
- `PriorityQueue` with custom comparators, min-heap vs max-heap trick
- Top-K problems, k-way merge
- Two-heap pattern (running median)

**Practice:** K closest points, merge K sorted lists, running median from a
stream.

---

## Stage 8 — Hashing
- `HashMap`/`HashSet` internals (hashCode/equals contract), load factor
- Frequency counting, grouping (anagrams, subarray sum = K)
- `LinkedHashMap` for LRU-style problems

**Practice:** Implement an LRU cache with `LinkedHashMap` (and again by hand
with a doubly linked list + map).

---

## Stage 9 — Graphs I: Traversal
- Graph representation: adjacency list (`List<List<Integer>>`) vs matrix
- BFS, DFS (recursive and iterative)
- Connected components, bipartite check
- Topological sort (Kahn's algorithm + DFS-based)

**Practice:** Number of islands, course schedule (topo sort), bipartite check.

---

## Stage 10 — Graphs II: Shortest Paths & MST
- Dijkstra (with `PriorityQueue`)
- Bellman-Ford (negative weights), detecting negative cycles
- Floyd-Warshall (all-pairs)
- MST: Kruskal (with Union-Find) and Prim
- Union-Find / Disjoint Set with path compression + union by rank

**Practice:** Network delay time (Dijkstra), cheapest flights with K stops
(Bellman-Ford variant), minimum spanning tree.

---

## Stage 11 — Dynamic Programming I
- Identifying overlapping subproblems + optimal substructure
- 1D DP (climbing stairs, house robber), 2D DP (grid paths, edit distance)
- Knapsack (0/1 and unbounded)
- Longest increasing subsequence (O(n²) then O(n log n))

**Practice:** 10+ problems across 1D/2D DP and both knapsack variants.

---

## Stage 12 — Dynamic Programming II
- DP on trees (diameter, max independent set)
- Bitmask DP (traveling salesman style, small N)
- Digit DP
- DP with state compression / rolling arrays for memory limits

**Practice:** One tree DP, one bitmask DP, one digit DP problem.

---

## Stage 13 — Greedy
- Proving greedy correctness (exchange argument, matroid intuition)
- Interval scheduling, interval merging
- Huffman-style priority-queue greedy

**Practice:** Activity selection, merge intervals, minimum platforms/meeting
rooms.

---

## Stage 14 — Bit Manipulation
- Bitwise ops, `Integer`/`Long` bit utilities (`bitCount`, `numberOfTrailingZeros`)
- XOR tricks (single number, missing number)
- Bitmasking for subsets

**Practice:** Single number variants, subset-sum via bitmask for small N.

---

## Stage 15 — Math & Number Theory
- Modular arithmetic (mod add/sub/mul, modular inverse via Fermat's little
  theorem)
- GCD/LCM (Euclidean algorithm)
- Sieve of Eratosthenes, primality testing
- Combinatorics basics (nCr with precomputed factorials + mod inverse)

**Practice:** Modular exponentiation, sieve-based prime counting, nCr mod p
for large n.

---

## Stage 16 — Advanced Data Structures
- Fenwick tree / Binary Indexed Tree (point update, range sum)
- Segment tree (range sum/min/max, lazy propagation)
- Trie (prefix matching, word search)
- Sparse table (static range min/max queries)

**Practice:** Range sum with point updates (BIT), range minimum query (sparse
table), implement a Trie for a word-search problem.

---

## Stage 17 — String Algorithms
- KMP (prefix function) for pattern matching
- Z-function
- Rolling hash (Rabin-Karp)
- Suffix array basics (conceptual + simple construction)

**Practice:** Pattern matching with KMP, longest repeated substring with
rolling hash.

---

## Ongoing: Practice Sources & Contest Habits
- Rotate between Codeforces (Div 3/4 for fundamentals, Div 2 once comfortable),
  LeetCode (topic-tagged practice), AtCoder Beginner Contests.
- Virtual-contest old rounds under time pressure once per week.
- Upsolve every problem you didn't finish within 48 hours while it's fresh.
- Keep a personal "template" file (fast I/O scaffold, common imports) to paste
  at contest start.

---

## Suggested Pace
| Week | Focus |
|------|-------|
| 1 | Stage 0–2 (CP-Java setup, arrays/strings, sorting/binary search) |
| 2 | Stage 3–5 (recursion/backtracking, linked lists, stacks/queues) |
| 3 | Stage 6–8 (trees, heaps, hashing) |
| 4 | Stage 9–10 (graphs: traversal, shortest paths/MST) |
| 5 | Stage 11–13 (DP I & II, greedy — spend extra time on DP) |
| 6 | Stage 14–17 (bit manipulation, math, advanced DS, strings) + contest reps |

Adjust pace freely — the stage order matters more than the week numbers.
