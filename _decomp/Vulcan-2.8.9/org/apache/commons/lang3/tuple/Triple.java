// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.tuple;

import java.util.Objects;
import org.apache.commons.lang3.builder.CompareToBuilder;
import java.io.Serializable;

public abstract class Triple<L, M, R> implements Comparable<Triple<L, M, R>>, Serializable
{
    private static final long serialVersionUID = 1L;
    public static final Triple<?, ?, ?>[] EMPTY_ARRAY;
    
    public static <L, M, R> Triple<L, M, R>[] emptyArray() {
        return (Triple[])Triple.EMPTY_ARRAY;
    }
    
    public static <L, M, R> Triple<L, M, R> of(final L l, final M m, final R r) {
        return new ImmutableTriple<L, M, R>(l, m, r);
    }
    
    @Override
    public int compareTo(final Triple<L, M, R> triple) {
        return new CompareToBuilder().append(this.getLeft(), triple.getLeft()).append(this.getMiddle(), triple.getMiddle()).append(this.getRight(), triple.getRight()).toComparison();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Triple) {
            final Triple triple = (Triple)o;
            return Objects.equals(this.getLeft(), triple.getLeft()) && Objects.equals(this.getMiddle(), triple.getMiddle()) && Objects.equals(this.getRight(), triple.getRight());
        }
        return false;
    }
    
    public abstract L getLeft();
    
    public abstract M getMiddle();
    
    public abstract R getRight();
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getLeft()) ^ Objects.hashCode(this.getMiddle()) ^ Objects.hashCode(this.getRight());
    }
    
    @Override
    public String toString() {
        return "(" + this.getLeft() + "," + this.getMiddle() + "," + this.getRight() + ")";
    }
    
    public String toString(final String format) {
        return String.format(format, this.getLeft(), this.getMiddle(), this.getRight());
    }
    
    static {
        EMPTY_ARRAY = new TripleAdapter[0];
    }
    
    private static final class TripleAdapter<L, M, R> extends Triple<L, M, R>
    {
        private static final long serialVersionUID = 1L;
        
        @Override
        public L getLeft() {
            return null;
        }
        
        @Override
        public M getMiddle() {
            return null;
        }
        
        @Override
        public R getRight() {
            return null;
        }
    }
}
