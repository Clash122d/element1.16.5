// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.tuple;

import java.util.Map;

public final class ImmutablePair<L, R> extends Pair<L, R>
{
    public static final ImmutablePair<?, ?>[] EMPTY_ARRAY;
    private static final ImmutablePair NULL;
    private static final long serialVersionUID = 4954918890077093841L;
    public final L left;
    public final R right;
    
    public static <L, R> ImmutablePair<L, R>[] emptyArray() {
        return (ImmutablePair[])ImmutablePair.EMPTY_ARRAY;
    }
    
    public static <L, R> Pair<L, R> left(final L l) {
        return (Pair<L, R>)of(l, (Object)null);
    }
    
    public static <L, R> ImmutablePair<L, R> nullPair() {
        return ImmutablePair.NULL;
    }
    
    public static <L, R> ImmutablePair<L, R> of(final L l, final R r) {
        return new ImmutablePair<L, R>(l, r);
    }
    
    public static <L, R> ImmutablePair<L, R> of(final Map.Entry<L, R> entry) {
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
        return new ImmutablePair<L, R>(key, value);
    }
    
    public static <L, R> Pair<L, R> right(final R r) {
        return (Pair<L, R>)of((Object)null, r);
    }
    
    public ImmutablePair(final L left, final R right) {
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
    
    @Override
    public R setValue(final R r) {
        throw new UnsupportedOperationException();
    }
    
    static {
        EMPTY_ARRAY = new ImmutablePair[0];
        NULL = of((Object)null, (Object)null);
    }
}
