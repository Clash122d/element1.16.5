// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import ru.elementcraft.commons.__libraries__.com.google.common.primitives.Booleans;
import ru.elementcraft.commons.__libraries__.com.google.common.primitives.Longs;
import ru.elementcraft.commons.__libraries__.com.google.common.primitives.Ints;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class ComparisonChain
{
    private static final ComparisonChain ACTIVE;
    private static final ComparisonChain LESS;
    private static final ComparisonChain GREATER;
    
    private ComparisonChain() {
    }
    
    public static ComparisonChain start() {
        return ComparisonChain.ACTIVE;
    }
    
    public abstract ComparisonChain compare(final Comparable<?> left, final Comparable<?> right);
    
    public abstract <T> ComparisonChain compare(@ParametricNullness final T left, @ParametricNullness final T right, final Comparator<T> comparator);
    
    public abstract ComparisonChain compare(final int left, final int right);
    
    public abstract ComparisonChain compare(final long left, final long right);
    
    public abstract ComparisonChain compare(final float left, final float right);
    
    public abstract ComparisonChain compare(final double left, final double right);
    
    @Deprecated
    public final ComparisonChain compare(final Boolean left, final Boolean right) {
        return this.compareFalseFirst(left, right);
    }
    
    public abstract ComparisonChain compareTrueFirst(final boolean left, final boolean right);
    
    public abstract ComparisonChain compareFalseFirst(final boolean left, final boolean right);
    
    public abstract int result();
    
    static {
        ACTIVE = new ComparisonChain() {
            @Override
            public ComparisonChain compare(final Comparable<?> left, final Comparable<?> right) {
                return this.classify(left.compareTo(right));
            }
            
            @Override
            public <T> ComparisonChain compare(@ParametricNullness final T left, @ParametricNullness final T right, final Comparator<T> comparator) {
                return this.classify(comparator.compare(left, right));
            }
            
            @Override
            public ComparisonChain compare(final int left, final int right) {
                return this.classify(Ints.compare(left, right));
            }
            
            @Override
            public ComparisonChain compare(final long left, final long right) {
                return this.classify(Longs.compare(left, right));
            }
            
            @Override
            public ComparisonChain compare(final float left, final float right) {
                return this.classify(Float.compare(left, right));
            }
            
            @Override
            public ComparisonChain compare(final double left, final double right) {
                return this.classify(Double.compare(left, right));
            }
            
            @Override
            public ComparisonChain compareTrueFirst(final boolean left, final boolean right) {
                return this.classify(Booleans.compare(right, left));
            }
            
            @Override
            public ComparisonChain compareFalseFirst(final boolean left, final boolean right) {
                return this.classify(Booleans.compare(left, right));
            }
            
            ComparisonChain classify(final int result) {
                return (result < 0) ? ComparisonChain.LESS : ((result > 0) ? ComparisonChain.GREATER : ComparisonChain.ACTIVE);
            }
            
            @Override
            public int result() {
                return 0;
            }
        };
        LESS = new InactiveComparisonChain(-1);
        GREATER = new InactiveComparisonChain(1);
    }
    
    private static final class InactiveComparisonChain extends ComparisonChain
    {
        final int result;
        
        InactiveComparisonChain(final int result) {
            super(null);
            this.result = result;
        }
        
        @Override
        public ComparisonChain compare(final Comparable<?> left, final Comparable<?> right) {
            return this;
        }
        
        @Override
        public <T> ComparisonChain compare(@ParametricNullness final T left, @ParametricNullness final T right, final Comparator<T> comparator) {
            return this;
        }
        
        @Override
        public ComparisonChain compare(final int left, final int right) {
            return this;
        }
        
        @Override
        public ComparisonChain compare(final long left, final long right) {
            return this;
        }
        
        @Override
        public ComparisonChain compare(final float left, final float right) {
            return this;
        }
        
        @Override
        public ComparisonChain compare(final double left, final double right) {
            return this;
        }
        
        @Override
        public ComparisonChain compareTrueFirst(final boolean left, final boolean right) {
            return this;
        }
        
        @Override
        public ComparisonChain compareFalseFirst(final boolean left, final boolean right) {
            return this;
        }
        
        @Override
        public int result() {
            return this.result;
        }
    }
}
