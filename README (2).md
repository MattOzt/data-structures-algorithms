# Data Structures and Algorithms

Coursework exercises from a Data Structures and Algorithms module, implemented in Java and Python. Includes performance analysis of core data structures and two programming tasks.

## Contents

### Task 1 — Performance Analysis
Benchmarked three Java data structures across 10,000 and 500,000 iterations:

| Structure | Underlying Implementation | Time Complexity |
|-----------|--------------------------|-----------------|
| TreeSet | Red-Black Tree | O(log n) |
| HashMap | Hash Table with buckets | O(1) average, O(log n) worst |
| ListSet | Sequential list | O(n) |

Results matched theoretical expectations — TreeSet showed logarithmic growth, HashMap remained near-constant, and ListSet showed clear linear growth.

### Task 2 — Java: WikiFetcher Unique Word Finder (`java/DATATASK2.java`)
Fetches 5 random Wikipedia pages using the WikiFetcher library and identifies words that are **unique to each page** (not appearing in any other fetched page).

**Approach:**
- Words per page stored in a `TreeSet` (sorted, deduped)
- Cross-page comparison to filter out shared words
- Results stored in a `TreeMap` keyed by URL

**Key concepts:** TreeSet, TreeMap, Iterator, IOException handling

### Task 3 — Python: Pseudo-Random Repeat Finder (`python/pseudo_random.py`)
Implements a **Linear Congruential Generator (LCG)** seeded with a user-provided number. Counts how many calls are needed before 10 unique repeated numbers are found in the range 0–999.

**Key concepts:** LCG algorithm, sets, while loops, global state

## Tech Stack

- **Java** — TreeSet, TreeMap, Iterator
- **Python 3** — sets, LCG implementation
- **Tools:** IntelliJ IDEA, Jupyter Notebook / Anaconda

## Running the Code

### Java
Requires the `wikifetcher` library JAR on your classpath:
```bash
javac -cp wikifetcher.jar DATATASK2.java
java -cp .:wikifetcher.jar dsa.cw2425.DATATASK2
```

### Python
```bash
python python/pseudo_random.py
# Enter any integer when prompted to seed the generator
```
