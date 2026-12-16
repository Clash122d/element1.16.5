// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Arrays;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Collection;
import java.util.Set;

public class MaskIntersection2D implements Mask2D
{
    protected final Set<Mask2D> masks;
    
    public MaskIntersection2D(final Collection<Mask2D> masks) {
        this.masks = new HashSet<Mask2D>();
        Preconditions.checkNotNull((Object)masks);
        this.masks.addAll(masks);
    }
    
    public MaskIntersection2D(final Mask2D... mask) {
        this(Arrays.asList((Mask2D[])Preconditions.checkNotNull((Object)mask)));
    }
    
    public void add(final Collection<Mask2D> masks) {
        Preconditions.checkNotNull((Object)masks);
        this.masks.addAll(masks);
    }
    
    public void add(final Mask2D... mask) {
        this.add(Arrays.asList((Mask2D[])Preconditions.checkNotNull((Object)mask)));
    }
    
    public Collection<Mask2D> getMasks() {
        return this.masks;
    }
    
    @Override
    public boolean test(final BlockVector2 vector) {
        if (this.masks.isEmpty()) {
            return false;
        }
        for (final Mask2D mask : this.masks) {
            if (!mask.test(vector)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public Mask2D copy2D() {
        final Set<Mask2D> masksCopy = this.masks.stream().map((Function<? super Object, ?>)Mask2D::copy2D).collect((Collector<? super Object, ?, Set<Mask2D>>)Collectors.toSet());
        return new MaskIntersection2D(masksCopy);
    }
}
