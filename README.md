# Concurrent Transaction Processing System

## Overview
A multi-threaded Java application that processes transaction data using worker threads, synchronized shared resources, and queue-based task distribution.

## Features
- Multi-threaded transaction processing
- Shared transaction queue
- Thread-safe total aggregation
- Category quantity tracking
- File-based transaction loading
- Input validation for worker creation

## Technologies Used
- Java
- Threads
- Queue
- Map / HashMap
- LinkedList
- Synchronization
- File I/O

## Concepts Demonstrated
- Concurrency
- Thread synchronization
- Shared resources
- Queue-based processing
- Object-oriented programming
- Exception handling
- Collection interfaces

## How It Works
1. Transactions are loaded from a text file into a shared queue.
2. Worker threads continuously retrieve transactions from the queue.
3. Each worker processes transaction data and updates shared totals.
4. Synchronized methods prevent race conditions between threads.

## Example Output

```text
[Transaction Tallier]

Enter file name: transactions.txt
Transactions loaded.
Create how many workers? 4

Starting workers...
Worker-1 is about to start...
Worker-2 is about to start...

All workers are done working.
Transaction total is $15230