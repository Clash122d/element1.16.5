// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Binder;
import java.util.List;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.aopalliance.intercept.MethodInterceptor;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import java.lang.reflect.Method;
import com.sekwah.advancedportals.shadowed.inject.matcher.Matcher;

public final class InterceptorBinding implements Element
{
    private final Object source;
    private final Matcher<? super Class<?>> classMatcher;
    private final Matcher<? super Method> methodMatcher;
    private final ImmutableList<MethodInterceptor> interceptors;
    
    InterceptorBinding(final Object source, final Matcher<? super Class<?>> classMatcher, final Matcher<? super Method> methodMatcher, final MethodInterceptor[] interceptors) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
        this.classMatcher = Preconditions.checkNotNull(classMatcher, (Object)"classMatcher");
        this.methodMatcher = Preconditions.checkNotNull(methodMatcher, (Object)"methodMatcher");
        this.interceptors = ImmutableList.copyOf(interceptors);
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    public Matcher<? super Class<?>> getClassMatcher() {
        return this.classMatcher;
    }
    
    public Matcher<? super Method> getMethodMatcher() {
        return this.methodMatcher;
    }
    
    public List<MethodInterceptor> getInterceptors() {
        return this.interceptors;
    }
    
    @Override
    public <T> T acceptVisitor(final ElementVisitor<T> visitor) {
        return visitor.visit(this);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        binder.withSource(this.getSource()).bindInterceptor(this.classMatcher, this.methodMatcher, (MethodInterceptor[])this.interceptors.toArray(new MethodInterceptor[this.interceptors.size()]));
    }
}
