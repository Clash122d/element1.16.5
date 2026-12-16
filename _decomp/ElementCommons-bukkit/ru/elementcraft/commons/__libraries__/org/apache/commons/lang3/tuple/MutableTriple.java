// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.tuple;

import java.util.Objects;

public class MutableTriple<L, M, R> extends Triple<L, M, R>
{
    public static final MutableTriple<?, ?, ?>[] EMPTY_ARRAY;
    private static final long serialVersionUID = 1L;
    public L left;
    public M middle;
    public R right;
    
    public static <L, M, R> MutableTriple<L, M, R>[] emptyArray() {
        return (MutableTriple<L, M, R>[])MutableTriple.EMPTY_ARRAY;
    }
    
    public static <L, M, R> MutableTriple<L, M, R> of(final L left, final M middle, final R right) {
        return new MutableTriple<L, M, R>(left, middle, right);
    }
    
    public static <L, M, R> MutableTriple<L, M, R> ofNonNull(final L left, final M middle, final R right) {
        return (MutableTriple<L, M, R>)of((Object)Objects.requireNonNull((L)left, "left"), (Object)Objects.requireNonNull((M)middle, "middle"), (Object)Objects.requireNonNull((R)right, "right"));
    }
    
    public MutableTriple() {
    }
    
    public MutableTriple(final L left, final M middle, final R right) {
        this.left = left;
        this.middle = middle;
        this.right = right;
    }
    
    @Override
    public L getLeft() {
        return this.left;
    }
    
    @Override
    public M getMiddle() {
        return this.middle;
    }
    
    @Override
    public R getRight() {
        return this.right;
    }
    
    public void setLeft(final L left) {
        this.left = left;
    }
    
    public void setMiddle(final M middle) {
        this.middle = middle;
    }
    
    public void setRight(final R right) {
        this.right = right;
    }
    
    static {
        EMPTY_ARRAY = new MutableTriple[0];
    }
}
