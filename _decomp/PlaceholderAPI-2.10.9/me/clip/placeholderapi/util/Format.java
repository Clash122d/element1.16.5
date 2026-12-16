// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.util;

import java.util.stream.IntStream;
import java.util.function.ToIntFunction;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Optional;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class Format
{
    private Format() {
    }
    
    @NotNull
    public static Optional<List<String>> tablify(@NotNull final Align align, @NotNull final List<List<String>> rows) {
        return findSpacing(rows).map(spacing -> buildFormat(align, spacing)).map(format -> rows.stream().map(row -> String.format(format, row.toArray()).substring((align == Align.RIGHT) ? 2 : 0)).collect(Collectors.toList()));
    }
    
    @NotNull
    private static String buildFormat(@NotNull final Align align, @NotNull final int[] spacing) {
        return Arrays.stream(spacing).mapToObj(space -> "%" + ((align == Align.LEFT) ? "-" : "") + (space + 2) + "s").collect((Collector<? super Object, ?, String>)Collectors.joining());
    }
    
    @NotNull
    private static Optional<int[]> findSpacing(@NotNull final List<List<String>> rows) {
        return rows.stream().map(row -> row.stream().mapToInt(String::length).toArray()).reduce((l, r) -> IntStream.range(0, Math.min(l.length, r.length)).map(i -> Math.max(l[i], r[i])).toArray());
    }
    
    public enum Align
    {
        LEFT, 
        RIGHT;
    }
}
