// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.UnknownNull;

public interface ElementMatcher<T>
{
    boolean matches(@UnknownNull final T p0);
    
    public interface Junction<S> extends ElementMatcher<S>
    {
         <U extends S> Junction<U> and(final ElementMatcher<? super U> p0);
        
         <U extends S> Junction<U> or(final ElementMatcher<? super U> p0);
        
        public abstract static class AbstractBase<V> implements Junction<V>
        {
            public <U extends V> Junction<U> and(final ElementMatcher<? super U> other) {
                return new Conjunction<U>((ElementMatcher<? super U>[])new ElementMatcher[] { this, other });
            }
            
            public <U extends V> Junction<U> or(final ElementMatcher<? super U> other) {
                return new Disjunction<U>((ElementMatcher<? super U>[])new ElementMatcher[] { this, other });
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Conjunction<W> extends AbstractBase<W>
        {
            private final List<ElementMatcher<? super W>> matchers;
            
            public Conjunction(final ElementMatcher<? super W>... matcher) {
                this(Arrays.asList(matcher));
            }
            
            public Conjunction(final List<ElementMatcher<? super W>> matchers) {
                this.matchers = new ArrayList<ElementMatcher<? super W>>(matchers.size());
                for (final ElementMatcher<? super W> matcher : matchers) {
                    if (matcher instanceof Conjunction) {
                        this.matchers.addAll(((Conjunction)matcher).matchers);
                    }
                    else {
                        this.matchers.add(matcher);
                    }
                }
            }
            
            public boolean matches(@UnknownNull final W target) {
                for (final ElementMatcher<? super W> matcher : this.matchers) {
                    if (!matcher.matches(target)) {
                        return false;
                    }
                }
                return true;
            }
            
            @Override
            public String toString() {
                final StringBuilder stringBuilder = new StringBuilder("(");
                boolean first = true;
                for (final ElementMatcher<? super W> matcher : this.matchers) {
                    if (first) {
                        first = false;
                    }
                    else {
                        stringBuilder.append(" and ");
                    }
                    stringBuilder.append(matcher);
                }
                return stringBuilder.append(")").toString();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((Conjunction)o).matchers));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.matchers.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Disjunction<W> extends AbstractBase<W>
        {
            private final List<ElementMatcher<? super W>> matchers;
            
            public Disjunction(final ElementMatcher<? super W>... matcher) {
                this(Arrays.asList(matcher));
            }
            
            public Disjunction(final List<ElementMatcher<? super W>> matchers) {
                this.matchers = new ArrayList<ElementMatcher<? super W>>(matchers.size());
                for (final ElementMatcher<? super W> matcher : matchers) {
                    if (matcher instanceof Disjunction) {
                        this.matchers.addAll(((Disjunction)matcher).matchers);
                    }
                    else {
                        this.matchers.add(matcher);
                    }
                }
            }
            
            public boolean matches(@UnknownNull final W target) {
                for (final ElementMatcher<? super W> matcher : this.matchers) {
                    if (matcher.matches(target)) {
                        return true;
                    }
                }
                return false;
            }
            
            @Override
            public String toString() {
                final StringBuilder stringBuilder = new StringBuilder("(");
                boolean first = true;
                for (final ElementMatcher<? super W> matcher : this.matchers) {
                    if (first) {
                        first = false;
                    }
                    else {
                        stringBuilder.append(" or ");
                    }
                    stringBuilder.append(matcher);
                }
                return stringBuilder.append(")").toString();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.matchers.equals(((Disjunction)o).matchers));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.matchers.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public abstract static class ForNonNullValues<W> extends AbstractBase<W>
        {
            public boolean matches(@MaybeNull final W target) {
                return target != null && this.doMatch(target);
            }
            
            protected abstract boolean doMatch(final W p0);
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass());
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode();
            }
        }
    }
}
