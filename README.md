# Assignment 4 — Graph Analysis (SCC → DAG → Critical Path)

## Results

| File        | V | E | #SCC | TopoLen | CriticalLen | CriticalPath (components) |
|-------------|---|---|------:|--------:|-------------:|---------------------------|
| small1.json | 5 | 5 | 5 | 5 | 10 | [4, 2, 1, 0] |
| small2.json | 6 | 6 | 4 | 4 | 8 | [3, 2, 1, 0] |
| small3.json | 5 | 5 | 3 | 3 | 6 | [2, 1, 0] |
| medium1.json | 10 | 9 | 10 | 10 | 18 | [9, 8, 7, 6, 5, 4, 3] |
| medium2.json | 10 | 10 | 8 | 8 | 18 | [7, 6, 5, 4, 3, 2, 1, 0] |
| large1.json | 15 | 14 | 15 | 15 | 35 | [14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0] |

## Analysis and Conclusion

- **SCC behaviour:** small graphs had few SCCs, while larger DAGs produced one component per vertex.
- **Complexity:** Tarjan and Kahn run in O(V + E), and DAG shortest path also O(V + E).
- **Trends:** Critical path length increases with number of vertices and edge weights.
- **Conclusion:** The implemented pipeline correctly identifies SCCs, builds condensation DAG, and finds both shortest and longest (critical) paths efficiently.
