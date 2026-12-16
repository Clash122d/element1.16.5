// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io.file;

import java.util.Arrays;
import com.google.common.collect.Streams;
import java.util.Spliterator;
import java.util.Deque;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayDeque;
import java.util.stream.Stream;
import java.io.IOException;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Comparator;

public class MorePaths
{
    public static Comparator<Path> oldestFirst() {
        return Comparator.comparing(x -> {
            try {
                return Files.getLastModifiedTime(x, new LinkOption[0]);
            }
            catch (final IOException e) {
                return FileTime.from(Instant.EPOCH);
            }
        });
    }
    
    public static Comparator<Path> newestFirst() {
        return oldestFirst().reversed();
    }
    
    public static Stream<Path> iterPaths(final Path path) {
        final Deque<Path> parents = new ArrayDeque<Path>(path.getNameCount());
        for (Path next = path; next != null; next = next.getParent()) {
            parents.addFirst(next);
        }
        return ImmutableList.copyOf((Collection)parents).stream();
    }
    
    public static Spliterator<Path> optimizedSpliterator(final Path path) {
        return Arrays.spliterator((Path[])Streams.stream((Iterable)path).toArray(Path[]::new));
    }
    
    private MorePaths() {
    }
}
