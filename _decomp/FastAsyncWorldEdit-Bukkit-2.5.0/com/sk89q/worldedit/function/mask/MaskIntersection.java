// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import java.util.List;
import java.util.ArrayList;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Collections;
import java.util.Map;
import java.util.function.Function;
import java.util.Arrays;
import java.util.LinkedHashSet;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Set;
import org.apache.logging.log4j.Logger;

public class MaskIntersection extends AbstractMask
{
    private static final Logger LOGGER;
    protected final Set<Mask> masks;
    protected Mask[] masksArray;
    protected boolean defaultReturn;
    
    public MaskIntersection(final Collection<Mask> masks) {
        Preconditions.checkNotNull((Object)masks);
        this.masks = new LinkedHashSet<Mask>(masks);
        this.formArray();
    }
    
    public static Mask of(final Mask... masks) {
        final Set<Mask> set = new LinkedHashSet<Mask>();
        for (final Mask mask : masks) {
            if (mask == Masks.alwaysFalse()) {
                return mask;
            }
            if (mask != null && mask != Masks.alwaysTrue()) {
                if (mask.getClass() == MaskIntersection.class) {
                    set.addAll(((MaskIntersection)mask).getMasks());
                }
                else {
                    set.add(mask);
                }
            }
        }
        switch (set.size()) {
            case 0: {
                return Masks.alwaysTrue();
            }
            case 1: {
                return set.iterator().next();
            }
            default: {
                return new MaskIntersection(set).optimize();
            }
        }
    }
    
    public MaskIntersection(final Mask... mask) {
        this(Arrays.asList((Mask[])Preconditions.checkNotNull((Object)mask)));
    }
    
    private void formArray() {
        if (this.masks.isEmpty()) {
            this.masksArray = new Mask[] { Masks.alwaysFalse() };
        }
        else {
            this.masksArray = this.masks.toArray(new Mask[0]);
        }
        this.defaultReturn = (this.masksArray.length != 0);
    }
    
    public Function<Map.Entry<Mask, Mask>, Mask> pairingFunction() {
        return (Function<Map.Entry<Mask, Mask>, Mask>)(input -> input.getKey().tryCombine(input.getValue()));
    }
    
    private boolean optimizeMasks(final Set<Mask> ignore) {
        boolean changed = false;
        for (int i = 0; i < this.masksArray.length; ++i) {
            final Mask mask = this.masksArray[i];
            if (!ignore.contains(mask)) {
                final Mask newMask = mask.tryOptimize();
                if (newMask != null) {
                    changed = true;
                    this.masksArray[i] = newMask;
                }
                else {
                    ignore.add(mask);
                }
            }
        }
        if (changed) {
            this.masks.clear();
            Collections.addAll(this.masks, this.masksArray);
        }
        boolean formArray = false;
        for (final Mask mask2 : this.masksArray) {
            if (mask2.getClass() == this.getClass()) {
                this.masks.remove(mask2);
                this.masks.addAll(((MaskIntersection)mask2).getMasks());
                formArray = true;
                changed = true;
            }
        }
        if (formArray) {
            this.formArray();
        }
        return changed;
    }
    
    @Override
    public Mask tryOptimize() {
        int maxIteration = 1000;
        final Set<Mask> optimized = new HashSet<Mask>();
        final Set<Map.Entry<Mask, Mask>> failedCombines = new HashSet<Map.Entry<Mask, Mask>>();
        boolean changed = false;
        while (this.combineMasks(this.pairingFunction(), failedCombines)) {
            changed = true;
        }
        if (this.masks.isEmpty()) {
            this.formArray();
            return Masks.alwaysTrue();
        }
        if (this.masks.size() == 1) {
            this.formArray();
            return this.masks.iterator().next();
        }
        do {
            changed |= this.optimizeMasks(optimized);
        } while (this.combineMasks(this.pairingFunction(), failedCombines) && --maxIteration > 0);
        if (maxIteration == 0) {
            MaskIntersection.LOGGER.error("Failed optimize MaskIntersection");
            for (Mask mask : this.masks) {
                MaskIntersection.LOGGER.error(mask.getClass() + " / " + mask);
            }
        }
        this.formArray();
        if (this.masks.isEmpty()) {
            return Masks.alwaysTrue();
        }
        if (this.masks.size() == 1) {
            return this.masks.iterator().next();
        }
        return changed ? this : null;
    }
    
    private boolean combineMasks(final Function<Map.Entry<Mask, Mask>, Mask> pairing, final Set<Map.Entry<Mask, Mask>> failedCombines) {
        boolean hasOptimized = false;
        while (true) {
            Mask[] result = null;
        Label_0165:
            for (final Mask mask : this.masks) {
                for (final Mask other : this.masks) {
                    if (mask == other) {
                        continue;
                    }
                    final AbstractMap.SimpleEntry<Mask, Mask> pair = new AbstractMap.SimpleEntry<Mask, Mask>(mask, other);
                    if (failedCombines.contains(pair)) {
                        continue;
                    }
                    final Mask combined = pairing.apply(pair);
                    if (combined != null) {
                        result = new Mask[] { combined, mask, other };
                        break Label_0165;
                    }
                    failedCombines.add(pair);
                }
            }
            if (result == null) {
                break;
            }
            this.masks.remove(result[1]);
            this.masks.remove(result[2]);
            this.masks.add(result[0]);
            hasOptimized = true;
        }
        return hasOptimized;
    }
    
    public void add(final Collection<Mask> masks) {
        Preconditions.checkNotNull((Object)masks);
        this.masks.addAll(masks);
        this.formArray();
    }
    
    public void add(final Mask... mask) {
        this.add(Arrays.asList((Mask[])Preconditions.checkNotNull((Object)mask)));
    }
    
    public Collection<Mask> getMasks() {
        return this.masks;
    }
    
    public final Mask[] getMasksArray() {
        return this.masksArray;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        for (final Mask mask : this.masksArray) {
            if (!mask.test(vector)) {
                return false;
            }
        }
        return this.defaultReturn;
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        final List<Mask2D> mask2dList = new ArrayList<Mask2D>();
        for (final Mask mask : this.masks) {
            final Mask2D mask2d = mask.toMask2D();
            if (mask2d == null) {
                return null;
            }
            mask2dList.add(mask2d);
        }
        return new MaskIntersection2D(mask2dList);
    }
    
    @Override
    public Mask copy() {
        final Set<Mask> masks = this.masks.stream().map((Function<? super Object, ?>)Mask::copy).collect((Collector<? super Object, ?, Set<Mask>>)Collectors.toSet());
        return new MaskIntersection(masks);
    }
    
    @Override
    public boolean replacesAir() {
        for (final Mask mask : this.masksArray) {
            if (mask.replacesAir()) {
                return true;
            }
        }
        return false;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
