
# Command Line Interface

## Overview

The Raft KV Store currently provides an interactive command-line interface for interacting with its in-memory key-value storage engine.

The CLI accepts user commands, parses them into structured Command objects and executes them through the storage engine.

## Starting the CLI

From the repository root, execute:

```bash
mvn exec:java
```

The application displays:

```text
Welcome to Raft KV Store!
Type HELP to see available commands.
raft-kv-store>
```

## Available Commands

### PUT

Stores a new key-value pair or updates an existing key.

Syntax:

```text
PUT <key> <value>
```

Example:

```text
PUT name John
```

Expected response:

```text
OK: Key stored successfully.
```

Values can contain multiple words:

```text
PUT full-name John Smith
```

### GET

Retrieves the value associated with a key.

Syntax:

```text
GET <key>
```

Example:

```text
GET name
```

Expected response:

```text
John
```

If the key does not exist:

```text
NOT FOUND
```

### DELETE

Removes an existing key-value pair.

Syntax:

```text
DELETE <key>
```

Example:

```text
DELETE name
```

Possible responses:

```text
OK: Key deleted.
```

or:

```text
NOT FOUND: Key does not exist.
```

### HELP

Displays the available commands and their syntax.

```text
HELP
```

### EXIT

Terminates the CLI session.

```text
EXIT
```

## Command Validation

The command parser:

- Accepts command names regardless of letter case.
- Handles extra whitespace between command arguments.
- Preserves spaces inside multi-word values.
- Rejects unknown commands.
- Rejects missing or unexpected arguments.

Invalid commands produce an error message without terminating the application.

## Data Storage

The current implementation uses an in-memory HashMap.

All stored data exists only while the application process is running.

Restarting or terminating the application clears the stored data.

Persistent storage and crash recovery are planned for a future version.

## Running Tests

Execute all automated tests:

```bash
mvn clean test
```

The tests cover storage operations, command parsing and CLI execution.
