
package io.github.stefanoskotidis.raftkvstore;

import io.github.stefanoskotidis.raftkvstore.cli.CommandParser;
import io.github.stefanoskotidis.raftkvstore.cli.KeyValueStoreCli;
import io.github.stefanoskotidis.raftkvstore.storage.InMemoryKeyValueStore;

import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public class Main {

    public static void main(String[] args) {

        InMemoryKeyValueStore store =
                new InMemoryKeyValueStore();

        CommandParser parser =
                new CommandParser();

        KeyValueStoreCli cli =
                new KeyValueStoreCli(
                        store,
                        parser,
                        new InputStreamReader(
                                System.in,
                                StandardCharsets.UTF_8
                        ),
                        new OutputStreamWriter(
                                System.out,
                                StandardCharsets.UTF_8
                        )
                );

        cli.run();
    }
}
