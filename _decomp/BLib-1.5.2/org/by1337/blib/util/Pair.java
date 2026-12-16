// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import org.by1337.blib.text.MessageFormatter;
import java.util.Map;

public class Pair<L, R> implements Map.Entry<L, R>
{
    private final L left;
    private final R right;
    
    public Pair(final L left, final R right) {
        this.left = left;
        this.right = right;
    }
    
    public static <L, R> Pair<L, R> of(final L left, final R right) {
        return new Pair<L, R>(left, right);
    }
    
    public L getLeft() {
        return this.left;
    }
    
    public R getRight() {
        return this.right;
    }
    
    @Override
    public final L getKey() {
        return this.getLeft();
    }
    
    @Override
    public R getValue() {
        return this.getRight();
    }
    
    @Override
    public R setValue(final R value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public String toString() {
        return "(" + String.valueOf(this.getLeft()) + "," + String.valueOf(this.getRight());
    }
    
    public String toString(final String format) {
        return MessageFormatter.apply(format, this.getLeft(), this.getRight());
    }
}
