# Java Competitive Programming Practice

See [ROADMAP.md](ROADMAP.md) for the full learning path and
[LEARNING_RESOURCES.md](LEARNING_RESOURCES.md) for curated external
tutorials/videos/references per stage. This repo is the hands-on half of
it: judged problems with test cases, checked by a verify script — no
server/DB needed, just a JDK.

All 18 stages (0–17) are built (see below) — the full CP roadmap is covered.

## How it works

- `questions/<stage>/qNN.md` — the problem statement, one file per question.
- `answers/<stage>/QNN.java` — **you write your solution here.** Templates
  start as a class with a `// your code here` method body.
- `tests/<stage>/qNN/` — one or more `input*.txt` / `expected*.txt` pairs per
  question.
- `reference/<stage>/QNN.java` — a reference solution, for after you've
  genuinely tried.
- `scripts/setup.sh` — checks your JDK is installed and working.
- `scripts/verify.sh` — compiles every answer file you've touched, runs it
  against each test case's stdin, and diffs stdout. Untouched templates are
  reported as `SKIP`, not `FAIL`.

```bash
./scripts/setup.sh                 # one-time: checks java/javac are on PATH
./scripts/verify.sh                 # check everything you've attempted
./scripts/verify.sh 01-arrays-strings    # check just one stage
./scripts/verify.sh 01-arrays-strings q03  # check just one question
```

## Workflow

1. Open a question in `questions/01-.../`.
2. Write your solution in the matching file under `answers/01-.../`.
3. Run `./scripts/verify.sh` — fix and re-run until it's `PASS`.
4. If you get stuck, a reference solution is in `reference/01-.../` — try not
   to peek until you've genuinely tried.

## What's here so far

- **Stage 0 — Java for CP Speed** (fast I/O with `BufferedReader`/
  `StreamTokenizer`, batching output with `StringBuilder`, the "T test
  cases" input shape, 5 questions)
- **Stage 1 — Arrays & Strings** (prefix sums, difference arrays, two
  pointers, sliding window — fixed and variable size, in-place rotation,
  the Dutch National Flag partition, anagrams, palindrome check, longest
  substring without repeating characters, 10 questions)
- **Stage 2 — Sorting & Binary Search** (stable sort and custom
  `Comparator`s, binary search for an exact value, lower/upper bound,
  counting occurrences, search in a rotated sorted array, finding a peak,
  and binary-search-on-the-answer for "minimize the maximum" problems
  (Koko eating bananas, split-array-largest-sum), 9 questions)
- **Stage 3 — Recursion & Backtracking** (subsets, permutations and
  combinations via explicit recursion/backtracking, N-Queens and word
  search with pruning, generating valid parentheses, combination sum, and
  a memoized binomial coefficient as the segue into DP, 8 questions)
- **Stage 4 — Linked Lists** (singly linked list reversal, the fast/slow
  pointer for finding the middle, Floyd's cycle detection and removal,
  one-pass removal of the K-th node from the end, merging two sorted
  lists, reversing in groups of K, and a doubly linked list built from
  scratch, 8 questions)
- **Stage 5 — Stacks & Queues** (valid parentheses, monotonic stacks for
  next-greater-element and daily temperatures, largest rectangle in a
  histogram, sliding window maximum via a monotonic deque, evaluating
  postfix expressions, infix-to-postfix conversion, and a
  precedence-aware calculator, 8 questions)
- **Stage 6 — Trees & BSTs** (all three traversals implemented iteratively
  with an explicit stack, BST insert/search/delete, validating a BST
  against ancestor bounds (not just the immediate parent), lowest common
  ancestor via the BST property, and `TreeSet`'s floor/ceiling/higher/lower,
  8 questions)
- **Stage 7 — Heaps / Priority Queues** (Kth largest via a bounded
  min-heap, top-K frequent elements, K closest points (the max-heap
  eviction trick), K-way merge of sorted arrays, the two-heap running
  median, greedy rope-connecting, Kth smallest in a sorted matrix, and
  Last Stone Weight, 8 questions)
- **Stage 8 — Hashing** (two sum via HashMap, grouping anagrams,
  subarray-sum-equals-K via prefix sums, longest consecutive sequence,
  a HashSet with a correctly overridden `hashCode`/`equals`, an LRU cache
  built two ways (`LinkedHashMap`, then by hand with a doubly linked list
  + HashMap), and counting distinct elements per sliding window, 8
  questions)
- **Stage 9 — Graphs I: Traversal** (BFS and DFS done both recursively and
  iteratively with matching visit order, counting connected components,
  number of islands on a grid, a bipartite check across all components,
  and topological sort via Kahn's algorithm — both feasibility-only
  (course schedule) and the actual order with a deterministic min-heap
  tie-break, 8 questions)
- **Stage 10 — Graphs II: Shortest Paths & MST** (Dijkstra, Bellman-Ford
  (plus negative-cycle detection), Floyd-Warshall all-pairs, the
  cheapest-flights-within-K-stops snapshot-per-round trick, union-find
  with path compression and union by rank, and a minimum spanning tree
  built two ways — Kruskal and Prim — to cross-check the same answer,
  8 questions)
- **Stage 11 — Dynamic Programming I** (1D DP: climbing stairs, house
  robber; 2D DP: unique paths through a grid with obstacles, edit
  distance; 0/1 knapsack and unbounded knapsack (coin change); longest
  increasing subsequence done two ways — the classic `O(n²)` DP, then the
  `O(n log n)` patience-sorting technique, both verified to agree —
  8 questions)
- **Stage 12 — Dynamic Programming II** (tree DP: diameter, maximum
  weight independent set; bitmask DP: traveling salesman and the
  assignment problem; digit DP with two different state shapes (a running
  sum, then a "seen this digit" flag); and the rolling-array space
  optimization applied to both a string DP (LCS) and a grid DP (minimum
  path sum), 8 questions)
- **Stage 13 — Greedy** (interval scheduling and merging, minimum
  platforms via a two-pointer sweep, minimum removals for a non-overlapping
  set; Huffman coding and a cooldown-based Task Scheduler, both solved with
  a priority-queue greedy; fractional knapsack and the circular Gas
  Station problem as two exchange-argument-flavored greedies, 8 questions)
- **Stage 14 — Bit Manipulation** (XOR tricks for Single Number — pairs
  and triples — and Missing Number; the `dp[i]=dp[i>>1]+(i&1)` counting-bits
  trick; the `n&(n-1)` power-of-two check; `Integer.bitCount` for Hamming
  distance; `Integer.numberOfTrailingZeros` for the lowest set bit; and
  bitmask enumeration for subset sum, 8 questions)
- **Stage 15 — Math & Number Theory** (GCD/LCM via the Euclidean
  algorithm, binary modular exponentiation, sieve-based prime counting and
  trial-division primality testing, modular inverse via Fermat's little
  theorem, nCr mod p with precomputed factorials, the negative-modulo
  gotcha in Java's `%` operator, and fast prime factorization via a
  smallest-prime-factor sieve, 8 questions)
- **Stage 16 — Advanced Data Structures** (Fenwick tree for point-update
  range-sum queries and for counting inversions over compressed ranks; a
  segment tree for point-update range-minimum queries; a segment tree with
  lazy propagation for range-update range-sum queries; a sparse table for
  O(1) static range-minimum and range-GCD queries; and a trie for
  prefix counting and for Word-Search-II-style multi-pattern search on a
  grid, 8 questions)
- **Stage 17 — String Algorithms** (KMP prefix function and pattern
  matching; the Z-function and its own pattern-matching use; Rabin-Karp
  rolling-hash pattern matching; longest repeated substring via binary
  search + rolling hash; suffix array construction by prefix doubling; and
  longest repeated substring again, this time via the suffix array +
  Kasai's LCP algorithm — a second technique on the same problem Q06
  solves with hashing, 8 questions)

That's the full roadmap — 18 stages, 144 questions, all verified.
