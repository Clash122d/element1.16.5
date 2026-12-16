// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.matcher;

@Deprecated
public abstract class AbstractMatcher<T> implements Matcher<T>
{
    @Override
    public Matcher<T> and(final Matcher<? super T> other) {
        return super.and(other);
    }
    
    @Override
    public Matcher<T> or(final Matcher<? super T> other) {
        return super.or(other);
    }
}
