// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.util.Iterator;
import java.lang.reflect.Field;
import java.util.Collection;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;
import com.fastasyncworldedit.core.function.mask.ResettableMask;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.Mask;

public class MaskTraverser
{
    private final Mask mask;
    
    public MaskTraverser(final Mask start) {
        this.mask = start;
    }
    
    public void reset(final Extent newExtent) {
        this.reset(this.mask, newExtent);
    }
    
    private void reset(final Mask mask, final Extent newExtent) {
        if (mask == null) {
            return;
        }
        if (mask instanceof final ResettableMask resettableMask) {
            resettableMask.reset();
        }
        for (Class<?> current = mask.getClass(); current.getSuperclass() != null; current = current.getSuperclass()) {
            if (mask instanceof final AbstractExtentMask mask2) {
                mask2.setExtent(newExtent);
            }
            else {
                try {
                    final Field field = current.getDeclaredField("extent");
                    field.setAccessible(true);
                    field.set(mask, newExtent);
                }
                catch (final NoSuchFieldException | IllegalAccessException ex) {}
            }
            if (mask instanceof final MaskIntersection mask3) {
                try {
                    final Field field2 = mask3.getClass().getDeclaredField("masks");
                    field2.setAccessible(true);
                    final Collection<Mask> masks = (Collection<Mask>)field2.get(mask);
                    for (final Mask next : masks) {
                        this.reset(next, newExtent);
                    }
                }
                catch (final NoSuchFieldException | IllegalAccessException ex2) {}
            }
            try {
                final Field field = current.getDeclaredField("mask");
                field.setAccessible(true);
                final Mask next2 = (Mask)field.get(mask);
                this.reset(next2, newExtent);
            }
            catch (final NoSuchFieldException | IllegalAccessException ex3) {}
            try {
                final Field field = current.getDeclaredField("masks");
                field.setAccessible(true);
                final Collection<Mask> masks2 = (Collection<Mask>)field.get(mask);
                for (final Mask next3 : masks2) {
                    this.reset(next3, newExtent);
                }
            }
            catch (final NoSuchFieldException | IllegalAccessException ex4) {}
        }
    }
    
    public void setNewExtent(final Extent newExtent) {
        this.setNewExtent(this.mask, newExtent);
    }
    
    private void setNewExtent(final Mask mask, final Extent newExtent) {
        if (mask == null) {
            return;
        }
        for (Class<?> current = mask.getClass(); current.getSuperclass() != null; current = current.getSuperclass()) {
            if (mask instanceof final AbstractExtentMask mask2) {
                mask2.setExtent(newExtent);
            }
            else {
                try {
                    final Field field = current.getDeclaredField("extent");
                    field.setAccessible(true);
                    field.set(mask, newExtent);
                }
                catch (final NoSuchFieldException | IllegalAccessException ex) {}
            }
            if (mask instanceof final MaskIntersection mask3) {
                try {
                    final Field field2 = mask3.getClass().getDeclaredField("masks");
                    field2.setAccessible(true);
                    final Collection<Mask> masks = (Collection<Mask>)field2.get(mask);
                    for (final Mask next : masks) {
                        this.setNewExtent(next, newExtent);
                    }
                }
                catch (final NoSuchFieldException | IllegalAccessException ex2) {}
            }
            try {
                final Field field = current.getDeclaredField("mask");
                field.setAccessible(true);
                final Mask next2 = (Mask)field.get(mask);
                this.setNewExtent(next2, newExtent);
            }
            catch (final NoSuchFieldException | IllegalAccessException ex3) {}
            try {
                final Field field = current.getDeclaredField("masks");
                field.setAccessible(true);
                final Collection<Mask> masks2 = (Collection<Mask>)field.get(mask);
                for (final Mask next3 : masks2) {
                    this.setNewExtent(next3, newExtent);
                }
            }
            catch (final NoSuchFieldException | IllegalAccessException ex4) {}
        }
    }
}
