# Task 2 Analysis

1. What is the exact cause of ConcurrentModificationException in Java?

ConcurrentModificationException occurs when a collection is modified while it is being iterated using an Iterator or enhanced for-loop.

2. What code pattern at line 142 most likely triggered this error?

Most likely, an item was being removed or added inside a for-each loop.

Example:

for (Transaction tx : transactions) {
    transactions.remove(tx);
}

3. Provide the minimal code change (one or two lines) that resolves this safely.

Use Iterator.remove() instead of modifying the collection directly.

Example:

Iterator<Transaction> iterator = transactions.iterator();

while (iterator.hasNext()) {
    Transaction tx = iterator.next();
    iterator.remove();
}
