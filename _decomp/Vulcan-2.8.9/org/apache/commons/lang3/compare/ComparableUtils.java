// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.compare;

import java.util.function.Predicate;

public class ComparableUtils
{
    public static <A extends Comparable<A>> Predicate<A> between(final A a, final A a2) {
        return comparable3 -> is(comparable3).between(comparable, comparable2);
    }
    
    public static <A extends Comparable<A>> Predicate<A> betweenExclusive(final A a, final A a2) {
        return comparable3 -> is(comparable3).betweenExclusive(comparable, comparable2);
    }
    
    public static <A extends Comparable<A>> Predicate<A> ge(final A a) {
        return comparable2 -> is(comparable2).greaterThanOrEqualTo(comparable);
    }
    
    public static <A extends Comparable<A>> Predicate<A> gt(final A a) {
        return comparable2 -> is(comparable2).greaterThan(comparable);
    }
    
    public static <A extends Comparable<A>> ComparableCheckBuilder<A> is(final A a) {
        return new ComparableCheckBuilder<A>((Comparable)a);
    }
    
    public static <A extends Comparable<A>> Predicate<A> le(final A a) {
        return comparable2 -> is(comparable2).lessThanOrEqualTo(comparable);
    }
    
    public static <A extends Comparable<A>> Predicate<A> lt(final A a) {
        return comparable2 -> is(comparable2).lessThan(comparable);
    }
    
    private ComparableUtils() {
    }
    
    public static class ComparableCheckBuilder<A extends Comparable<A>>
    {
        private final A a;
        
        private ComparableCheckBuilder(final A a) {
            this.a = a;
        }
        
        public boolean between(final A a, final A a2) {
            return this.betweenOrdered(a, a2) || this.betweenOrdered(a2, a);
        }
        
        public boolean betweenExclusive(final A a, final A a2) {
            return this.betweenOrderedExclusive(a, a2) || this.betweenOrderedExclusive(a2, a);
        }
        
        private boolean betweenOrdered(final A a, final A a2) {
            return this.greaterThanOrEqualTo(a) && this.lessThanOrEqualTo(a2);
        }
        
        private boolean betweenOrderedExclusive(final A a, final A a2) {
            return this.greaterThan(a) && this.lessThan(a2);
        }
        
        public boolean equalTo(final A a) {
            return this.a.compareTo(a) == 0;
        }
        
        public boolean greaterThan(final A a) {
            return this.a.compareTo(a) > 0;
        }
        
        public boolean greaterThanOrEqualTo(final A a) {
            return this.a.compareTo(a) >= 0;
        }
        
        public boolean lessThan(final A a) {
            return this.a.compareTo(a) < 0;
        }
        
        public boolean lessThanOrEqualTo(final A a) {
            return this.a.compareTo(a) <= 0;
        }
    }
}
