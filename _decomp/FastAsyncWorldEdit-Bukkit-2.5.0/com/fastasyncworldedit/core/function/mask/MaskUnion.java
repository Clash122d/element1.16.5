// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import com.sk89q.worldedit.function.mask.Mask2D;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import java.util.function.Function;
import java.util.Set;
import com.sk89q.worldedit.function.mask.Masks;
import java.util.LinkedHashSet;
import com.sk89q.worldedit.function.mask.Mask;
import java.util.Collection;
import com.sk89q.worldedit.function.mask.MaskIntersection;

public class MaskUnion extends MaskIntersection
{
    public MaskUnion(final Collection<Mask> masks) {
        super(masks);
    }
    
    public MaskUnion(final Mask... mask) {
        super(mask);
    }
    
    public static Mask of(final Mask... masks) {
        final Set<Mask> set = new LinkedHashSet<Mask>();
        for (final Mask mask : masks) {
            if (mask == Masks.alwaysTrue()) {
                return mask;
            }
            if (mask != null) {
                if (mask.getClass() == MaskUnion.class) {
                    set.addAll(((MaskUnion)mask).getMasks());
                }
                else {
                    set.add(mask);
                }
            }
        }
        return switch (set.size()) {
            case 0 -> Masks.alwaysTrue();
            case 1 -> set.iterator().next();
            default -> new MaskUnion(masks).optimize();
        };
    }
    
    @Override
    public Function<Map.Entry<Mask, Mask>, Mask> pairingFunction() {
        return (Function<Map.Entry<Mask, Mask>, Mask>)(input -> input.getKey().tryOr(input.getValue()));
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        final Mask[] masksArray;
        final Mask[] masks = masksArray = this.getMasksArray();
        for (final Mask mask : masksArray) {
            if (mask.test(vector)) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        final List<Mask2D> mask2dList = new ArrayList<Mask2D>();
        for (final Mask mask : this.getMasks()) {
            final Mask2D mask2d = mask.toMask2D();
            if (mask2d == null) {
                return null;
            }
            mask2dList.add(mask2d);
        }
        return new MaskUnion2D(mask2dList);
    }
    
    @Override
    public Mask copy() {
        final Set<Mask> masksCopy = this.masks.stream().map((Function<? super Object, ?>)Mask::copy).collect((Collector<? super Object, ?, Set<Mask>>)Collectors.toSet());
        return new MaskUnion(masksCopy);
    }
    
    @Override
    public boolean replacesAir() {
        for (final Mask mask : this.getMasksArray()) {
            if (mask.replacesAir()) {
                return true;
            }
        }
        return false;
    }
}
