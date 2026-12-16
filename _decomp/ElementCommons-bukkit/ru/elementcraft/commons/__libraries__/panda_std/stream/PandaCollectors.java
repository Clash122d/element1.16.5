// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.stream;

import java.util.Collections;
import java.util.stream.Collectors;
import java.util.List;
import java.util.stream.Collector;
import java.util.Random;
import java.util.function.BinaryOperator;

public final class PandaCollectors
{
    private PandaCollectors() {
    }
    
    public static <T> BinaryOperator<T> throwingMerger() {
        return (u, v) -> {
            new IllegalStateException(String.format("Duplicate key %s", u));
            throw;
        };
    }
    
    public static <T> Collector<T, Object, List<T>> shufflingCollector(final Random random) {
        return (Collector<T, Object, List<T>>)Collectors.collectingAndThen((Collector<T, Object, List<T>>)Collectors.toList(), list -> {
            Collections.shuffle(list, random);
            return list;
        });
    }
}
