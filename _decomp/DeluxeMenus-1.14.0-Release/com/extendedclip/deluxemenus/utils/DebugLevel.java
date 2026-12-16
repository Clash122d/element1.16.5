// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.utils;

import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.stream.Stream;
import org.jetbrains.annotations.Nullable;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import java.util.Map;

public enum DebugLevel
{
    LOWEST(0, new String[] { "LOWEST" }), 
    LOW(1, new String[] { "LOW" }), 
    MEDIUM(2, new String[] { "MEDIUM" }), 
    HIGH(3, new String[] { "HIGH" }), 
    HIGHEST(4, new String[] { "HIGHEST" });
    
    private final String[] names;
    private final int priority;
    private static final Map<String, DebugLevel> LEVELS;
    
    private DebugLevel(final int priority, final String[] names) {
        this.priority = priority;
        this.names = names;
    }
    
    public int getPriority() {
        return this.priority;
    }
    
    @Nullable
    public static DebugLevel getByName(@NotNull final String name) {
        return DebugLevel.LEVELS.get(name.toLowerCase(Locale.ROOT));
    }
    
    static {
        LEVELS = Arrays.stream(values()).flatMap(level -> Arrays.stream(level.names).map(name -> Map.entry(name.toLowerCase(Locale.ROOT), level))).collect(Collectors.toMap((Function<? super Object, ? extends String>)Map.Entry::getKey, (Function<? super Object, ? extends DebugLevel>)Map.Entry::getValue));
    }
}
