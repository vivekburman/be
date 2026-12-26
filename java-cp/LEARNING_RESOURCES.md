# Learning Resources — java-cp

You already know backend development (Go), so this skips "what is a loop"
and focuses on two things: (1) Java-specific syntax/idioms Go doesn't have
(classes, interfaces, generics, checked exceptions, the Collections
Framework), and (2) the DSA/competitive-programming content itself, which
is mostly language-agnostic — the same algorithm, implemented in Java.

Read a stage's resources before attempting its `questions/`. Everything
here is free unless marked otherwise.

## Java-for-Go-developers primer (do this first, ~2-3 hours)

Go has no classes, no inheritance, no method overloading, no checked
exceptions, and a very different generics model — that gap is where to
spend your first few hours, not on control flow or types, which you
already know.

- **[Oracle's official "Learning the Java Language" trail](https://docs.oracle.com/javase/tutorial/java/index.html)**
  — skim variables/control-flow, slow down on "Classes and Objects",
  "Interfaces and Inheritance", and "Generics".
- **Coding with John** (YouTube) — short, single-concept videos. Watch
  "Interfaces", "Abstract Classes vs Interfaces", "Generics Explained",
  and "Java Collections Framework in 10 Minutes" early.
- **[Baeldung](https://www.baeldung.com)** — bookmark this site. Every
  stage below will hit some Java feature you don't recognize; search
  "baeldung \<topic\>" and you'll almost always get a clear, practical
  article with runnable examples. This is the single most useful
  resource in this whole list.

## Stage 0 — Java for CP Speed

- Baeldung: "Guide to the Java 8 Collections Framework", "Arrays in Java"
- Fast I/O for competitive programming: search "Java fast IO competitive
  programming BufferedReader StreamTokenizer" — Codeforces blog posts
  cover the exact `Scanner`-is-too-slow problem this stage is about.
- Baeldung: "Guide to Java StringBuilder"

## Stage 1 — Arrays & Strings

- **[Striver's A2Z DSA Course](https://takeuforward.org/strivers-a2z-dsa-course/strivers-a2z-dsa-course-sheet-2)**
  (takeUforward, YouTube + website) — the most popular free structured
  DSA course right now; Arrays and Strings sections. Explanations are
  language-agnostic, code demos are C++/Java — patterns translate
  directly.
- **[NeetCode roadmap](https://neetcode.io/roadmap)** — Arrays & Hashing
  section, pattern-based.

## Stage 2 — Sorting & Binary Search

- Striver A2Z — Binary Search playlist (unusually thorough: dozens of
  short videos covering every binary-search variant you'll meet).
- GeeksforGeeks — binary search tutorial, good as a written reference.

## Stage 3 — Recursion & Backtracking

- Striver A2Z — Recursion & Backtracking section.
- **Back To Back SWE** (YouTube) — strong at building recursion/
  backtracking intuition specifically (why the recursion tree looks the
  way it does), complements Striver's problem coverage.

## Stage 4 — Linked Lists

- Striver A2Z — Linked List section.
- NeetCode — Linked List patterns (fast/slow pointers, reversal, cycle
  detection).

## Stage 5 — Stacks & Queues

- Striver A2Z — Stack & Queue section.
- Baeldung: "Guide to Deque", "ArrayDeque vs. LinkedList" (Java-specific:
  which interface to reach for).

## Stage 6 — Trees & BSTs

- Striver A2Z — Binary Trees / BST playlists. Widely considered one of
  the best free tree series available.
- NeetCode — Trees section.

## Stage 7 — Heaps / Priority Queues

- Striver A2Z — Heaps section.
- Baeldung: "Guide to PriorityQueue in Java" (Java-specific: it's a
  min-heap by default, custom `Comparator` for max-heap).

## Stage 8 — Hashing

- Striver A2Z — Hashing section.
- Baeldung: "Guide to HashMap in Java", "HashMap vs. Hashtable vs.
  ConcurrentHashMap" (Java-specific internals: load factor, collision
  handling).

## Stage 9 — Graphs I: Traversal

- Striver A2Z — Graphs playlist. His graph series is frequently cited as
  one of the best free resources anywhere for this topic.
- NeetCode — Graphs section.

## Stage 10 — Graphs II: Shortest Paths & MST

- Striver A2Z — continue the graphs playlist (Dijkstra, Bellman-Ford,
  Floyd-Warshall, Prim's, Kruskal's).
- **WilliamFiset** (YouTube) — rigorous, well-animated graph theory
  videos; especially strong for shortest-path algorithms and MST, good
  second source if Striver's pace doesn't land.

## Stage 11 — Dynamic Programming I

- Striver A2Z — DP playlist, pattern-based (his "DP on Subsequences"
  series is excellent).
- **Aditya Verma** (YouTube) — teaches DP through pattern families
  ("0/1 Knapsack is the father of DP"); extremely popular for building
  DP intuition rather than memorizing solutions.

## Stage 12 — Dynamic Programming II

- Continue Striver + Aditya Verma into the advanced patterns: DP on
  strings, DP on trees, bitmask DP.

## Stage 13 — Greedy

- Striver A2Z — Greedy section.
- GeeksforGeeks — Greedy algorithms tutorial.

## Stage 14 — Bit Manipulation

- Striver A2Z — Bit Manipulation section.
- Baeldung: "Bitwise and Bit Shift Operators in Java".

## Stage 15 — Math & Number Theory

- **[cp-algorithms.com](https://cp-algorithms.com)** — THE reference site
  for competitive-programming math (GCD/extended Euclid, sieve of
  Eratosthenes, modular arithmetic, combinatorics). Language-agnostic,
  precise, no fluff.
- Striver A2Z — Math section.

## Stage 16 — Advanced Data Structures

- cp-algorithms.com — segment trees, Fenwick/BIT, trie, and DSU
  (disjoint-set-union) sections.
- WilliamFiset — Union-Find and segment tree videos.

## Stage 17 — String Algorithms

- cp-algorithms.com — string algorithms section (KMP, Z-function,
  Rabin-Karp, suffix arrays/automata).
- Striver A2Z — String algorithms playlist.

## Practice platforms (use throughout, not just at the end)

- **[LeetCode](https://leetcode.com)** — pick Java as your language;
  great for matching problems to whatever NeetCode/Striver topic you just
  watched.
- **[Codeforces](https://codeforces.com)** — for actual timed competitive
  programming once the fundamentals (through roughly Stage 10-11) feel
  solid; also has excellent editorial blogs per problem.
