# Task 2 Analysis

## 1. What is the exact cause of ConcurrentModificationException in Java?

ConcurrentModificationException occurs when a collection such as ArrayList is structurally modified while it is being iterated using an Iterator or enhanced for-loop.

---

## 2. What code pattern at line 142 most likely triggered this error?

Most likely, the code was modifying the collection directly during iteration.

Example:

```java
for (Transaction t : transactions) {
    if (condition) {
        transactions.remove(t);
    }
}
```

This causes ConcurrentModificationException because the collection is modified while the iterator is traversing it.

---

## 3. Provide the minimal code change (one or two lines) that resolves this safely.

Use Iterator.remove() instead of modifying the collection directly.

Example:

```java
Iterator<Transaction> iterator = transactions.iterator();

while (iterator.hasNext()) {
    Transaction t = iterator.next();

    if (condition) {
        iterator.remove();
    }
}
```

This safely removes elements during iteration without throwing ConcurrentModificationException.