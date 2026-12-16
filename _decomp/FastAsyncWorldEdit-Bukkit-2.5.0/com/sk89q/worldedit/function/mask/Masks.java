// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.math.BlockVector2;
import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;

public final class Masks
{
    static final AlwaysTrue ALWAYS_TRUE;
    static final AlwaysFalse ALWAYS_FALSE;
    
    private Masks() {
    }
    
    public static Mask alwaysTrue() {
        return Masks.ALWAYS_TRUE;
    }
    
    public static Mask alwaysFalse() {
        return Masks.ALWAYS_FALSE;
    }
    
    public static Mask2D alwaysTrue2D() {
        return Masks.ALWAYS_TRUE;
    }
    
    public static Mask negate(final Mask mask) {
        return mask.inverse();
    }
    
    public static Mask2D negate(final Mask2D mask) {
        if (mask instanceof AlwaysTrue) {
            return Masks.ALWAYS_FALSE;
        }
        if (mask instanceof AlwaysFalse) {
            return Masks.ALWAYS_TRUE;
        }
        if (mask instanceof final NegatedMask2D negatedMask2D) {
            return negatedMask2D.mask;
        }
        Preconditions.checkNotNull((Object)mask);
        return new NegatedMask2D(mask);
    }
    
    public static Mask asMask(final Mask2D mask) {
        return new AbstractMask() {
            @Override
            public boolean test(final BlockVector3 vector) {
                return mask.test(vector.toBlockVector2());
            }
            
            @Nullable
            @Override
            public Mask2D toMask2D() {
                return mask;
            }
            
            @Override
            public Mask copy() {
                return Masks.asMask(mask.copy2D());
            }
        };
    }
    
    static {
        ALWAYS_TRUE = new AlwaysTrue();
        ALWAYS_FALSE = new AlwaysFalse();
    }
    
    protected static class AlwaysTrue implements Mask, Mask2D
    {
        @Override
        public boolean test(final BlockVector3 vector) {
            return true;
        }
        
        @Override
        public boolean test(final BlockVector2 vector) {
            return true;
        }
        
        @Nullable
        @Override
        public Mask2D toMask2D() {
            return this;
        }
        
        @Override
        public Mask tryCombine(final Mask other) {
            return other;
        }
        
        @Override
        public Mask tryOr(final Mask other) {
            return this;
        }
        
        @Override
        public Mask copy() {
            return new AlwaysTrue();
        }
        
        @Override
        public Mask2D copy2D() {
            return new AlwaysTrue();
        }
    }
    
    protected static class AlwaysFalse implements Mask, Mask2D
    {
        @Override
        public boolean test(final BlockVector3 vector) {
            return false;
        }
        
        @Override
        public boolean test(final BlockVector2 vector) {
            return false;
        }
        
        @Nullable
        @Override
        public Mask2D toMask2D() {
            return this;
        }
        
        @Override
        public Mask tryCombine(final Mask other) {
            return this;
        }
        
        @Override
        public Mask tryOr(final Mask other) {
            return other;
        }
        
        @Override
        public Mask copy() {
            return new AlwaysFalse();
        }
        
        @Override
        public Mask2D copy2D() {
            return new AlwaysFalse();
        }
    }
    
    protected static class NegatedMask implements Mask
    {
        protected final Mask mask;
        
        private NegatedMask(final Mask mask) {
            this.mask = mask;
        }
        
        @Override
        public boolean test(final BlockVector3 vector) {
            return !this.mask.test(vector);
        }
        
        @Nullable
        @Override
        public Mask2D toMask2D() {
            final Mask2D mask2D = this.mask.toMask2D();
            if (mask2D == null) {
                return null;
            }
            return Masks.negate(mask2D);
        }
        
        @Override
        public Mask copy() {
            return Masks.negate(this.mask.copy());
        }
    }
    
    private static class NegatedMask2D implements Mask2D
    {
        private final Mask2D mask;
        
        private NegatedMask2D(final Mask2D mask) {
            this.mask = mask;
        }
        
        @Override
        public boolean test(final BlockVector2 vector) {
            return !this.mask.test(vector);
        }
        
        @Override
        public Mask2D copy2D() {
            return Masks.negate(this.mask.copy2D());
        }
    }
}
