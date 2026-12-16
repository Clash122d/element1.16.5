// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInterceptor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.inject.matcher.Matcher;
import ru.elementcraft.commons.__libraries__.com.google.inject.MembersInjector;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

public interface TypeEncounter<I>
{
    void addError(final String message, final Object... arguments);
    
    void addError(final Throwable t);
    
    void addError(final Message message);
    
     <T> Provider<T> getProvider(final Key<T> key);
    
     <T> Provider<T> getProvider(final Class<T> type);
    
     <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> typeLiteral);
    
     <T> MembersInjector<T> getMembersInjector(final Class<T> type);
    
    void register(final MembersInjector<? super I> membersInjector);
    
    void register(final InjectionListener<? super I> listener);
    
    void bindInterceptor(final Matcher<? super Method> methodMatcher, final MethodInterceptor... interceptors);
}
