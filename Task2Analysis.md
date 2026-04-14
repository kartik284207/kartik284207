### 1. Cause of ConcurrentModificationException
It occurs when a collection is structurally modified while iterating over it.

### 2. Likely Code Pattern
for (Transaction t : transactions) {
    transactions.remove(t);
}

### 3. Minimal Fix
Iterator<Transaction> it = transactions.iterator();
while (it.hasNext()) {
    Transaction t = it.next();
    it.remove();
}