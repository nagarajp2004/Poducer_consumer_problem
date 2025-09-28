# Producer-Consumer Problem in Java

## Overview
This project demonstrates the classical **Producer-Consumer problem** using **Java multithreading** and **synchronization**.  
It simulates multiple threads producing and consuming items in a **shared buffer**, highlighting key **OS concepts** such as:

- Process synchronization
- Race condition prevention
- Inter-thread communication
- Critical sections
- Wait-Notify mechanism

---

## **Project Structure**

| File Name       | Description |
|-----------------|-------------|
| `Buffer.java`   | Shared resource class (synchronized buffer) that handles producing and consuming items. |
| `Producer.java` | Producer thread that adds items to the buffer. |
| `Consumer.java` | Consumer thread that removes items from the buffer. |
| `Pro_con.java`  | Main class to start the program and run Producer and Consumer threads. |

---

## **Features**
1. **Thread-safe buffer**: Uses `synchronized` methods to prevent race conditions.  
2. **Inter-thread communication**: Uses `wait()` and `notify()` to coordinate Producer and Consumer.  
3. **Circular buffer implementation**: Efficiently reuses array space.  
4. **Customizable buffer size**: Easily change buffer capacity in the `Pro_con` main method.  
5. **Demonstrates OS concepts**: Ideal for learning process synchronization and multithreading.

---

## **How it Works**

1. **Buffer**:
   - Stores produced items in a fixed-size array.
   - `produce(int item)` → Adds an item if buffer is not full; otherwise waits.
   - `consume()` → Removes an item if buffer is not empty; otherwise waits.

2. **Producer**:
   - Thread that produces items (e.g., numbers 1 to 10).
   - Waits when buffer is full, notifies Consumer after producing.

3. **Consumer**:
   - Thread that consumes items from buffer.
   - Waits when buffer is empty, notifies Producer after consuming.

4. **Main Class (`Pro_con`)**:
   - Creates a shared `Buffer`.
   - Starts `Producer` and `Consumer` threads.

**Sample Output:**
