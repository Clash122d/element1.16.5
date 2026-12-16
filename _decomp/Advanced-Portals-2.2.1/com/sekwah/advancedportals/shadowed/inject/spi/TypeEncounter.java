// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.aopalliance.intercept.MethodInterceptor;
import java.lang.reflect.Method;
import com.sekwah.advancedportals.shadowed.inject.matcher.Matcher;
import com.sekwah.advancedportals.shadowed.inject.MembersInjector;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.Key;

public interface TypeEncounter<I>
{
    void addError(final String p0, final Object... p1);
    
    void addError(final Throwable p0);
    
    void addError(final Message p0);
    
     <T> Provider<T> getProvider(final Key<T> p0);
    
     <T> Provider<T> getProvider(final Class<T> p0);
    
     <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> p0);
    
     <T> MembersInjector<T> getMembersInjector(final Class<T> p0);
    
    void register(final MembersInjector<? super I> p0);
    
    void register(final InjectionListener<? super I> p0);
    
    void bindInterceptor(final Matcher<? super Method> p0, final MethodInterceptor... p1);
}
