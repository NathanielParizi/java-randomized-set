# Insert Delete GetRandom O(1) in Java

RandomizedSet stores each distinct integer in one array-list slot. A hash map records the index of each value.

- **insert(value)** appends a new value and records its index. It returns false if the value already exists.
- **remove(value)** returns false if the value is absent. Otherwise, fill its slot with the last value, update the moved value's index, and remove the final slot. Removing the last value itself needs no move.
- **getRandom()** selects a uniformly random index. Every current value occupies exactly one slot, so each has probability 1/n in a set of size n. An empty set throws NoSuchElementException.

## Big O complexity

| Operation | Time |
| --- | --- |
| insert | O(1) expected amortized, including array and hash table growth |
| remove | O(1) expected, with no shifting of later elements |
| getRandom | O(1) expected |

The two structures store O(n) live entries. Their backing arrays can retain O(m) capacity after deletions, where m is the largest size reached.

## Run

```sh
javac RandomizedSet.java
java RandomizedSet
```

The example rejects a duplicate 10, removes 10, and samples the sole remaining value.

```text
false
true
20
```
