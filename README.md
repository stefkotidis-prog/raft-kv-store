
# Raft KV Store

A learning-focused distributed key-value store being built from scratch in Java, with the goal of implementing the Raft consensus algorithm.

> **Current version: v0.2.0**
>
> The project currently provides an in-memory key-value store with an interactive command-line interface. Distributed functionality is under development.

## Overview

The goal of this project is to design and implement a distributed key-value database that maintains consistent replicated data across multiple nodes, even when individual nodes fail.

The planned implementation will use the Raft consensus algorithm to coordinate nodes, elect a leader, replicate logs, and agree on committed operations.

Rather than relying on an existing distributed database, the core storage and consensus mechanisms will be implemented as part of this project.

## Implemented Features

- In-memory key-value storage.
- PUT, GET and DELETE operations.
- Interactive command-line interface.
- Command parsing and validation.
- Support for multi-word values.
- Error handling for invalid commands.
- Automated unit and integration-style CLI tests.

## Planned Features

- Multi-node cluster communication.
- Automatic Raft leader election.
- Heartbeats and leader failover.
- Log replication and consistency.
- Write-Ahead Logging (WAL).
- Persistent storage and crash recovery.
- Linearizable reads.
- Automated fault injection and chaos testing.

## Architecture

The planned system will consist of four main components:

1. **Network / RPC Layer:** Handles communication between clients and cluster nodes.
2. **Raft Consensus Engine:** Manages leader election, heartbeats, log replication and commitment.
3. **Storage Engine:** Applies committed commands to an in-memory key-value state machine.
4. **Persistence Layer:** Stores Raft state and log entries through a Write-Ahead Log (WAL).

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21+ | Programming language and runtime compatibility |
| Maven | Build and dependency management |
| JUnit 6 | Automated testing |
| gRPC | Planned node-to-node communication |
| Protocol Buffers | Planned RPC message definitions |
| Docker | Planned containerization |
| Python | Planned chaos testing and benchmarking |

The project is developed using JDK 25 and compiled with Java 21 compatibility.

## Requirements

- JDK 21 or newer
- Maven 3.9 or newer

## Build and Run

Clone the repository:

```bash
git clone https://github.com/stefkotidis-prog/raft-kv-store.git
cd raft-kv-store
```

Run the automated tests:

```bash
mvn clean test
```

Start the interactive CLI:

```bash
mvn exec:java
```

## CLI Usage

Available commands:

| Command | Description |
|---|---|
| `PUT <key> <value>` | Store a value |
| `GET <key>` | Retrieve a value |
| `DELETE <key>` | Delete a key |
| `HELP` | Display available commands |
| `EXIT` | Exit the application |

Example:

```text
raft-kv-store> PUT name John
OK: Key stored successfully.

raft-kv-store> GET name
John

raft-kv-store> DELETE name
OK: Key deleted.

raft-kv-store> EXIT
Goodbye!
```

For additional examples, see [CLI Documentation](docs/CLI.md).

## Development Roadmap

| Version | Milestone | Status |
|---|---|---|
| v0.1.0 | Basic in-memory key-value store | Completed |
| v0.2.0 | Interactive command-line interface | Completed |
| v0.3.0 | Networking and gRPC | Planned |
| v0.4.0 | Multi-node cluster | Planned |
| v0.5.0 | Raft leader election | Planned |
| v0.6.0 | Heartbeats and failover | Planned |
| v0.7.0 | Log replication | Planned |
| v0.8.0 | WAL and crash recovery | Planned |
| v0.9.0 | Linearizable reads | Planned |
| v1.0.0 | Testing, Docker, benchmarks and documentation | Planned |

## Testing

The project uses JUnit 6 for automated testing.

Run all tests:

```bash
mvn clean test
```

Current test coverage includes:

- Key-value storage operations.
- Command parsing and validation.
- CLI execution and error handling.

## Current Limitations

This is an early development version.

- The application runs as a single process.
- Data is stored only in memory.
- Data is lost when the application terminates.
- Networking and distributed consensus are not implemented yet.
- The project is not intended for production use.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
