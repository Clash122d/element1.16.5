// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.flattener;

import net.kyori.adventure.text.format.Style;

@FunctionalInterface
public interface FlattenerListener
{
    default void pushStyle(final Style style) {
    }
    
    void component(final String text);
    
    default void popStyle(final Style style) {
    }
}
