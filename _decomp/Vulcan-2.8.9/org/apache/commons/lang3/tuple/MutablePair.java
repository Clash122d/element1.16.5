// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.tuple;

import java.util.Map;

public class MutablePair<L, R> extends Pair<L, R>
{
    public static final MutablePair<?, ?>[] EMPTY_ARRAY;
    private static final long serialVersionUID = 4954918890077093841L;
    public L left;
    public R right;
    
    public static <L, R> MutablePair<L, R>[] emptyArray() {
        return (MutablePair[])MutablePair.EMPTY_ARRAY;
    }
    
    public static <L, R> MutablePair<L, R> of(final L l, final R r) {
        return new MutablePair<L, R>(l, r);
    }
    
    public static <L, R> MutablePair<L, R> of(final Map.Entry<L, R> entry) {
        L key;
        R value;
        if (entry != null) {
            key = entry.getKey();
            value = entry.getValue();
        }
        else {
            key = null;
            value = null;
        }
        return new MutablePair<L, R>(key, value);
    }
    
    public MutablePair() {
    }
    
    public MutablePair(final L left, final R right) {
        this.left = left;
        this.right = right;
    }
    
    @Override
    public L getLeft() {
        return this.left;
    }
    
    @Override
    public R getRight() {
        return this.right;
    }
    
    public void setLeft(final L left) {
        this.left = left;
    }
    
    public void setRight(final R right) {
        this.right = right;
    }
    
    @Override
    public R setValue(final R right) {
        final R right2 = this.getRight();
        this.setRight(right);
        return right2;
    }
    
    static {
        EMPTY_ARRAY = new MutablePair[0];
    }
}
