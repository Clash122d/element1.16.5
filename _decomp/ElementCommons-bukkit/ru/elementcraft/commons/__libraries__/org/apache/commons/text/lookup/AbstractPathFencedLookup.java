// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup;

import java.util.Optional;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.Objects;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.nio.file.Path;
import java.util.List;

abstract class AbstractPathFencedLookup extends AbstractStringLookup
{
    protected final List<Path> fences;
    
    AbstractPathFencedLookup(final Path... fences) {
        this.fences = (List<Path>)((fences != null) ? Arrays.stream(fences).map((Function<? super Path, ?>)Path::toAbsolutePath).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()) : Collections.emptyList());
    }
    
    protected Path getPath(final String fileName) {
        final Path path = Paths.get(fileName, new String[0]);
        if (this.fences.isEmpty()) {
            return path;
        }
        final Path pathAbs = path.normalize().toAbsolutePath();
        final Stream<Object> stream = this.fences.stream();
        final Path obj = pathAbs;
        Objects.requireNonNull(obj);
        final Optional<Path> first = stream.filter((Predicate<? super Path>)obj::startsWith).findFirst();
        if (first.isPresent()) {
            return path;
        }
        throw IllegalArgumentExceptions.format("[%s] -> [%s] not in %s", fileName, pathAbs, this.fences);
    }
}
