// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.utils;

import org.jetbrains.annotations.NotNull;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Optional;
import java.util.List;

public class CollectionUtils
{
    @NotNull
    public static Optional<?> findObjectWithType(final List<?> objects, final Class<?> type) {
        final Stream<Object> stream = objects.stream();
        Objects.requireNonNull(type);
        return stream.filter(type::isInstance).findFirst();
    }
}
