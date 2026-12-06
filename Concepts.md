# Concepts

- Scaling: how much does the algorithm slow down when the input size gets larger
    - Adding to a dynamic array/list is usually O(1) amortized
    - Checking/iterating over every item in a list is O(n)
    - Creating a new string over and over does not scale well (strings are immutable)
    - Geometric growth = good and linear total work
    - Arithmetic growth = bad and quadratic total work

- The answer to any question can be **it depends** but you have to say what it depends on

- The sum of all numbers 1 to n is n * (n+1) / 2

- The sum of all powers of 2 from 2^0 to 2^n is 2^(n+1) - 1

- 2^10 = 1024

- O-notation: O(1), O(log n), O(n), O(n log n), O(n^2), etc.
    - Describes how runtime/space scales as input grows
    - Ignore constants and lower-order terms
    - 1 = constant, log n = logarithmic, n = linear, n^2 = quadratic
    - Nested loops often multiply; consecutive operations usually add
    - Start from the inside and work out

```java
// O(n^2)
public int nested(int n) {
    int result = 0;
    for(int i = 0; i < n; i++) {
        for (int j = 0; j < i; j++) {
            result += 1; // Runs ~n(n-1)/2 times
        }
    }

    return result;
}
```

- Hashing
    - HashMaps and HashSets use `hashCode`
    - HashMap stores key → value pairs
    - O(1) average lookup and addition
    - Doesn't maintain sorted order

- Recursion: often shorter implementations; a function calls itself on a smaller version of the problem
    - Requires a **base case** with no recursion
    - Useful when the problem itself has recursive structure (directories, trees, etc.)
    - Each recursive call is stored on the call stack

- Linked Lists
    - Each node holds data and a pointer/reference to the next node
    - O(n) retrieval, O(1) insert at front

- Queues and Stacks
    - Stacks are LIFO (last in, first out)
    - Queues are FIFO (first in, first out)
    - PriorityQueue uses a heap and removes elements by priority

- Sorting
    - Efficient comparison sorts are generally O(n log n)
    - Examples: merge sort, Timsort, Powersort; Quicksort is O(n log n) average
    - Compare using comparators, then rearrange elements

```java
// Merge sort idea
List<Integer> mergeSort(List<Integer> arr) {
    if (arr.size() <= 1) return arr;

    int mid = arr.size() / 2;
    return merge(
        mergeSort(arr.subList(0, mid)),
        mergeSort(arr.subList(mid, arr.size()))
    );
}
```

- Searching
    - Binary search: O(log n) - repeatedly eliminate half of a **sorted** array
    - Trees and hashing can also be used for efficient searching

- Trees
    - Nodes can have children; binary trees have at most left and right children
    - Binary search tree (BST): left < root < right
        - Search/insert is O(log n) when balanced, O(n) worst case
    - Every child is the root of another subtree
    - Traversals:
        - Pre-order: root, left, right
        - In-order: left, root, right
        - Post-order: left, right, root

- Graphs
    - Vertices/nodes connected by edges
    - Can be directed/undirected and weighted/unweighted
    - Usually represented using adjacency lists

- BFS (Breadth-First Search)
    - Explores a graph **level by level**
    - Uses a **queue**
    - Finds shortest paths in an unweighted graph
    - Mark nodes visited so cycles don't cause infinite loops
    - O(V + E)

- DFS (Depth-First Search)
    - Explores one path as deeply as possible before returning
    - Uses **recursion or a stack**
    - Useful for traversal, connected components, cycle detection, etc.
    - Mark nodes visited
    - O(V + E)

- Union-Find / Disjoint Sets
    - Tracks groups of connected elements
    - `find(x)` → which group/root contains x
    - `union(a, b)` → combine the groups containing a and b
    - Useful for checking whether two things are connected
    - Represented as trees where each node points toward a root
    - **Path compression** makes `find` faster by pointing nodes directly toward the root
    - **Union by size/rank** attaches the smaller tree under the larger tree
    - With both optimizations, operations are effectively O(1) amortized

- Greedy Algorithms
    - Repeatedly make the **best local choice** without reconsidering previous choices
    - Usually simple and efficient, but only works when local choices guarantee a globally optimal answer
    - Example: repeatedly choosing the cheapest/shortest available valid option
    - Often involves sorting or a PriorityQueue

- Backtracking
    - Systematically tries possible choices until one works
    - Usually implemented with recursion/DFS
    - Pattern:
        1. Make a choice
        2. Recurse
        3. Undo the choice ("backtrack")
    - Stop exploring a branch when it cannot lead to a valid solution (**pruning**)
    - Often exponential in the worst case
    - Examples: maze solving, permutations, Sudoku, N-Queens

- Dynamic Programming
    - Used when recursive problems repeatedly solve the **same subproblems**
    - Save previous answers instead of recomputing them
    - **Memoization** = recursive/top-down + cache
    - **Tabulation** = iterative/bottom-up table
    - Often turns exponential recursive algorithms into polynomial ones

- Recurrence = describes runtime in terms of smaller inputs
    - T(n) = T(n-1) + O(1) = O(n)
    - T(n) = 2T(n/2) + O(1) = O(n)
    - T(n) = 2T(n/2) + O(n) = O(n log n) (merge sort)