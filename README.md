# Raft KV Store

A learning-focused distributed key-value store built from scratch in Java 21, using the Raft consensus algorithm.

> **Project status:** Work in progress. The current milestone is `v0.1.0`. This project is being developed incrementally, starting with a simple in-memory key-value store.

## Overview

The goal of this project is to design and implement a distributed key-value database that can maintain consistent replicated data across multiple nodes, even when individual nodes fail.

The system will use the **Raft consensus algorithm** to coordinate nodes, elect a leader, replicate logs, and agree on committed operations.

Rather than relying on an existing distributed database, the core storage and consensus mechanisms will be implemented as part of this project.

## Planned Features

- In-memory key-value storage.
- PUT, GET, and DELETE operations.
- Multi-node cluster communication.
- Automatic leader election.
- Heartbeats and leader failover.
- Raft log replication and consistency.
- Write-Ahead Logging (WAL).
- Persistent storage and crash recovery.
- Linearizable reads.
- Automated failure and network partition testing.

**Note:** These are project goals. Features will be marked as implemented as development progresses.

## Architecture

The planned system consists of four main components:

1. **Network / RPC Layer:** Handles communication between clients and cluster nodes.
2. **Raft Consensus Engine:** Manages leader election, heartbeats, log replication, and commitment.
3. **Storage Engine:** Applies committed commands to an in-memory key-value state machine.
4. **Persistence Layer:** Stores Raft state and log entries through a Write-Ahead Log (WAL).

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Main programming language |
| Maven | Build and dependency management |
| gRPC | Communication between nodes |
| Protocol Buffers | RPC message definitions |
| JUnit 5 | Automated testing |
| Docker | Containerization |
| Docker Compose | Multi-node cluster orchestration |
| Python | Chaos testing and benchmarking |

## Development Roadmap

| Version | Milestone | Status |
|---|---|---|
| v0.1.0 | Basic in-memory key-value store | In progress |
| v0.2.0 | Command-line interface | Planned |
| v0.3.0 | Networking and gRPC | Planned |
| v0.4.0 | Multi-node cluster | Planned |
| v0.5.0 | Raft leader election | Planned |
| v0.6.0 | Heartbeats and failover | Planned |
| v0.7.0 | Log replication | Planned |
| v0.8.0 | WAL and crash recovery | Planned |
| v0.9.0 | Linearizable reads | Planned |
| v1.0.0 | Testing, Docker, benchmarks and documentation | Planned |

## Learning Objectives

This project is also intended as a practical exploration of:

- Distributed systems and consensus algorithms.
- Network programming and RPC.
- Concurrency and synchronization.
- Data persistence and crash recovery.
- Fault tolerance and consistency guarantees.
- Software testing and performance benchmarking.

## Build and Run

Build and execution instructions will be added as the initial implementation is completed.

## Project Status

This is an educational project under active development. It is not intended for production use.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
