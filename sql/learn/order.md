Step	Clause	What it does
1	FROM (and subqueries/CTEs it uses)	Picks the source tables
2	ON	Applies the join conditions
3	JOIN	Combines the tables (for outer joins, adds back unmatched rows)
4	WHERE	Filters individual rows
5	GROUP BY	Groups rows into buckets
6	HAVING	Filters the groups
7	Window functions (OVER(...))	Calculated on the grouped/filtered result
8	SELECT	Works out the output columns and aliases
9	DISTINCT	Removes duplicate rows
10	UNION / INTERSECT / EXCEPT	Combines result sets
11	ORDER BY	Sorts the result
12	LIMIT / OFFSET (or TOP, FETCH)	Keeps only the requested rows

A correlated subquery isn't a step of its own — it's an expression embedded inside one of the steps above, re-evaluated once per row (or per group) at whichever step it's embedded in, using that row's own column values:

Embedded in	Runs at step	Per-row job
WHERE	4	returns true/false to decide if that row survives
HAVING	6	returns true/false to decide if that group survives
SELECT	8	computes one extra output value for that surviving row