// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Set;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.function.mask.Mask2D;
import java.util.Collection;
import com.sk89q.worldedit.function.mask.MaskIntersection2D;

public class MaskUnion2D extends MaskIntersection2D
{
    public MaskUnion2D(final Collection<Mask2D> masks) {
        super(masks);
    }
    
    public MaskUnion2D(final Mask2D... mask) {
        super(mask);
    }
    
    @Override
    public boolean test(final BlockVector2 vector) {
        final Collection<Mask2D> masks = this.getMasks();
        for (final Mask2D mask : masks) {
            if (mask.test(vector)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Mask2D copy2D() {
        final Set<Mask2D> masksCopy = this.masks.stream().map((Function<? super Object, ?>)Mask2D::copy2D).collect((Collector<? super Object, ?, Set<Mask2D>>)Collectors.toSet());
        return new MaskUnion2D(masksCopy);
    }
}
