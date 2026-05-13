# Targilon5
https://github.com/Shalev-Avraham/Targilon5.git

Explenation for TASKS:

Task 3: Anonymous Class vs. Lambda Expressions
  the threads printed the messages in the console.
  there are multiple ways to define the execution logic of a thread.

  Anonymous Class: implementation of the Runnable interface.

  Lambda Expression: using the () -> { ... } syntax. 
  Both methods achieve the same result: defining the run() method that the thread will execute when start() is called.

  Task 4: The Race Condition Problem
    the final value of bar was less than the expected total instead of 10,000,000, the result was 8472192.
    this happen because of the Race Condition. The operation bar++ is not atomic. It consists of three distinct CPU steps:
    Read: Fetch the current value of bar from memory.
    Modify: Increment the value by 1.
    Write: Store the new value back into memory.
    When multiple threads execute this simultaneously, Thread A and Thread B might both read the value 10 at the same time.       Both   increment it to 11 and write it back. As a result, two increments happened, but the value only increased by one.        This leads to the wrong number because of lost updates.

  Task 5: Fixing with Synchronization
    the final value of bar was exactly 10,000,000.
    the issue was fixed by adding the synchronized keyword to the baz() method.
    In Java, every object has a monitor lok). By marking the method as synchronized, we ensure that only one thread can hold     the lock of the object f at any given time. Any other thread attempting to call baz() is placed in a "Blocked" state         until the current thread releases the lock. This makes the increment operation thread-safe and ensures no updates are        lost.

  Task 6: Performance Analysis (Unsynchronized)
    check the time for 100,000,000 increments without locks.
    the execution was very fast but the result was incorrect.
    the performance is high because of no overhead for locking or thread management. the lack of sync leads to inconsistent      data because of the way it use memory access.

  Task 7: Performance Analysis (Synchronized)
    check the time for 100,000,000 increments with sync.
    the execution was slower but the result was correct.
    the performance "penalty" is caused by Lock Overhead. The JVM must manage the thread to ensure visibility and atomicity.     it demonstrates that while locks are safer, they come with a computational cost.
