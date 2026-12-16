// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.text.flattener;

import org.jetbrains.annotations.NotNull;
import me.lucko.spark.lib.adventure.text.format.Style;

@FunctionalInterface
public interface FlattenerListener
{
    default void pushStyle(@NotNull final Style style) {
    }
    
    void component(@NotNull final String text);
    
    default void popStyle(@NotNull final Style style) {
    }
}
