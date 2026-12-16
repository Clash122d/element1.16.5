// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.matcher;

public interface Matcher<T>
{
    boolean matches(final T t);
    
    default Matcher<T> and(final Matcher<? super T> other) {
        return new Matchers.AndMatcher<T>(this, other);
    }
    
    default Matcher<T> or(final Matcher<? super T> other) {
        return new Matchers.OrMatcher<T>(this, other);
    }
}
