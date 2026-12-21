# Threads, Race Conditions and Locks (Java and C++)

Experiments that reproduce a **race condition**, fix it with a lock, and measure what the lock costs.

| File                                                                                                                   | What it does                                                                             |
| ---------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------- |
| [`cpp/mutex_threads.cpp`](cpp/mutex_threads.cpp)                                                                       | 20 `std::thread`s, with a `std::mutex` guarding the shared output (the critical section) |
| [`java/Main.java`](java/Main.java)                                                                                     | Defining a thread with an anonymous `Runnable` versus a lambda                           |
| [`java/CounterTask.java`](java/CounterTask.java)                                                                       | 100 threads × 100,000 unsynchronized `bar++`, showing lost updates                       |
| [`java/SynchronizedTask.java`](java/SynchronizedTask.java)                                                             | The same workload with a `synchronized` method, giving exactly 10,000,000                |
| [`java/PerformanceUnsync.java`](java/PerformanceUnsync.java), [`java/PerformanceSync.java`](java/PerformanceSync.java) | Timing 100,000,000 increments with and without a lock                                    |

## Run it

```bash
g++ -std=c++17 -pthread cpp/mutex_threads.cpp -o mutex_threads && ./mutex_threads

cd java
javac CounterTask.java && java CounterTask          # each file declares its own helper class Foo,
javac SynchronizedTask.java && java SynchronizedTask  # so compile and run them one at a time
```

## Findings

**Anonymous class vs. lambda.** Both define the `run()` method the thread executes after `start()`. The lambda `() -> { ... }` is shorter syntax for the same `Runnable`.

**The race condition.** The expected total was 10,000,000, but one run ended at **8,472,192**. `bar++` is not atomic. It is three CPU steps:

1. **Read** the current value from memory.
2. **Modify**: add 1.
3. **Write** the new value back.

If threads A and B both read 10, both write 11: two increments happened, but the value rose by one. Those are lost updates.

**The fix.** With `synchronized` on `baz()` the result is exactly 10,000,000. Every Java object has a monitor lock, and only one thread can hold the lock of `f` at a time. The others are _blocked_ until it is released, so the read-modify-write sequence runs as one unit.

**The cost.** Without a lock the run is fast but wrong. With a lock it is correct but slower, because of lock overhead: the JVM has to guarantee atomicity and visibility on every increment. Correctness has a price, which is why critical sections should stay as small as possible.

Screenshots of the runs are in [`proof/`](proof).
