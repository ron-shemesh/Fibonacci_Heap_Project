This project was developed as part of the Data Structures course at TAU.

Overview
--------
This project implements a Fibonacci Heap in Java 21.  
It includes two parts:
1. Practical: Implementation of the Fibonacci Heap data structure.
2. Experimental/Theoretical: Running experiments on the heap and analyzing performance.

Heap Details
------------
Each node stores:
- key: a natural number (keys are not necessarily unique)
- info: a string

The following operations are implemented:
- insert(k, info): insert an element and return a pointer to its node
- findMin(): return the element with the minimum key
- deleteMin(): delete the minimum element
- decreaseKey(x, d): decrease the key of node x by d and fix the heap
- delete(x): delete node x
- totalLinks(): return the number of performed links
- totalCuts(): return the number of performed cuts
- meld(heap2): merge with another heap
- size(): return the number of elements
- numTrees(): return the number of trees in the heap

Implementation Notes
--------------------
- Implemented in a single file: FibonacciHeap.java
- No external data structure libraries allowed

Experimental Part
-----------------
Three experiments are required:
1. Insert elements 1..n in random order, then delete the minimum.
2. Insert elements 1..n in random order, then delete the minimum n/2 times.
3. Insert elements 1..n in random order, delete the minimum, then repeatedly delete the maximum using stored pointers until only 2^5 - 1 elements remain.

For each experiment:
- Use input sizes n = 3^(i+7) - 1 for i = 1..5
- Repeat each experiment 20 times
- Measure runtime, number of links, number of cuts, and number of trees












