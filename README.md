# sandbox-hpj

A Java sandbox for experimenting with **high-performance Java (HPJ)** techniques: lock-free concurrency, off-heap memory, and the LMAX Disruptor.

## Overview

This project contains small, runnable examples and data structures that demonstrate:

- **Atomic / lock-free concurrency** — `AtomicStampedReference`, `AtomicMarkableReference`, and a lock-free queue
- **Off-heap memory** — `ByteBuffer`, `sun.misc.Unsafe`, and the Foreign Function & Memory API (Arena / `MemorySegment`)
- **LMAX Disruptor** — a ring-buffer producer/consumer example

## Project structure

```
src/main/java/org/personal/
├── atomic/           # Lock-free primitives
│   ├── MarkableReference.java   # AtomicMarkableReference demo (reference + boolean mark)
│   └── StampedAccount.java      # AtomicStampedReference-based account (ABA-safe)
├── lockless/         # Lock-free data structures
│   └── NonBlockingQueue.java    # CAS-based concurrent queue
├── disruptor/        # LMAX Disruptor
│   └── DisruptorExample.java   # Ring buffer producer/consumer
└── offheap/          # Off-heap memory
    ├── OffHeapExample.java         # ByteBuffer and Unsafe usage
    ├── OffHeapArenaExample.java    # FFM API (Arena, MemorySegment)
    └── UnsafeMemoryAllocation.java # Unsafe allocate/free
```

Tests live under `src/test/java/` (e.g. `StampedAccountTest`, `NonBlockingQueueTest`).

## Requirements

- **Java 25** (see `pom.xml`: `maven.compiler.source` / `target` 25)
- **Maven** for building and running

`OffHeapArenaExample` uses the Foreign Function & Memory API (e.g. `Arena`, `MemorySegment`), which is available in recent JDKs (e.g. Java 21+).

## Build and test

```bash
mvn clean compile
mvn test
```

## Running examples

Each package has `main` methods you can run from your IDE or via Maven:

| Class | Description |
|-------|-------------|
| `org.personal.atomic.MarkableReference` | Demonstrates `AtomicMarkableReference` with concurrent updates. |
| `org.personal.atomic.StampedAccount` | Run via tests; shows stamped reference for an ABA-safe account. |
| `org.personal.lockless.NonBlockingQueue` | Use from tests or wrap in a small `main`; lock-free queue. |
| `org.personal.disruptor.DisruptorExample` | Disruptor ring buffer: publishes events, consumer prints them. |
| `org.personal.offheap.OffHeapExample` | ByteBuffer read/write; includes commented Unsafe usage. |
| `org.personal.offheap.OffHeapArenaExample` | FFM API: `Arena`, `MemorySegment`, layout-based access. |
| `org.personal.offheap.UnsafeMemoryAllocation` | Allocate/free raw memory with `Unsafe` and read/write an int. |

Example with Maven (replace `DisruptorExample` with any class above):

```bash
mvn exec:java -Dexec.mainClass="org.personal.disruptor.DisruptorExample"
```

(You may need to add the `exec-maven-plugin` to `pom.xml` for this; otherwise run the class from your IDE.)

## Dependencies

- **LMAX Disruptor** (3.4.4) — high-throughput ring buffer
- **Log4j 2** (2.25.1) — logging (used in Disruptor example)
- **JUnit Jupiter** (5.10.0) — tests only

## License

Personal/sandbox project; no formal license specified.

