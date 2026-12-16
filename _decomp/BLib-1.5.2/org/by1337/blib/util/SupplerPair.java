// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import java.util.function.Supplier;

public class SupplerPair<L, R> extends Pair<L, R>
{
    private final Supplier<L> left;
    private final Supplier<R> right;
    
    public SupplerPair(final Supplier<L> left1, final Supplier<R> right1) {
        super(null, null);
        this.left = left1;
        this.right = right1;
    }
    
    public SupplerPair() {
        super(null, null);
        this.left = null;
        this.right = null;
    }
    
    @Override
    public L getLeft() {
        return (this.left == null) ? null : this.left.get();
    }
    
    @Override
    public R getRight() {
        return (this.right == null) ? null : this.right.get();
    }
}
