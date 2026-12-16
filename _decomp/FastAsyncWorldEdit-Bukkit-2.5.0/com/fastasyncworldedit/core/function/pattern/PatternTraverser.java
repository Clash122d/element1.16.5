// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import java.util.Iterator;
import java.lang.reflect.Field;
import java.util.Collection;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.Resettable;
import com.sk89q.worldedit.extent.Extent;

public class PatternTraverser
{
    private final Object pattern;
    
    public PatternTraverser(final Object start) {
        this.pattern = start;
    }
    
    public void reset(final Extent newExtent) {
        this.reset(this.pattern, newExtent);
    }
    
    private void reset(final Object pattern, final Extent newExtent) {
        if (pattern == null) {
            return;
        }
        if (pattern instanceof final Resettable resettable) {
            resettable.reset();
        }
        for (Class<?> current = pattern.getClass(); current.getSuperclass() != null; current = current.getSuperclass()) {
            if (newExtent != null) {
                try {
                    final Field field = current.getDeclaredField("extent");
                    field.setAccessible(true);
                    field.set(pattern, newExtent);
                }
                catch (final NoSuchFieldException | IllegalAccessException | ClassCastException ex) {}
            }
            try {
                final Field field = current.getDeclaredField("pattern");
                field.setAccessible(true);
                final Object next = field.get(pattern);
                this.reset(next, newExtent);
            }
            catch (final NoSuchFieldException | IllegalAccessException | ClassCastException ex2) {}
            try {
                final Field field = current.getDeclaredField("mask");
                field.setAccessible(true);
                final Object next = field.get(pattern);
                this.reset(next, newExtent);
            }
            catch (final NoSuchFieldException | IllegalAccessException ex3) {}
            try {
                final Field field = current.getDeclaredField("material");
                field.setAccessible(true);
                final Pattern next2 = (Pattern)field.get(pattern);
                this.reset(next2, newExtent);
            }
            catch (final NoSuchFieldException | IllegalAccessException | ClassCastException ex4) {}
            try {
                final Field field = current.getDeclaredField("patterns");
                field.setAccessible(true);
                final Collection<Pattern> patterns = (Collection<Pattern>)field.get(pattern);
                for (final Pattern next3 : patterns) {
                    this.reset(next3, newExtent);
                }
            }
            catch (final NoSuchFieldException | IllegalAccessException | ClassCastException ex5) {}
        }
    }
}
