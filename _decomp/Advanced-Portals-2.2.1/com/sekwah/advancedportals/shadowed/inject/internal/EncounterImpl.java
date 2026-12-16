// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.spi.Message;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import com.sekwah.advancedportals.shadowed.inject.matcher.Matchers;
import com.sekwah.advancedportals.shadowed.guava.collect.Lists;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.aopalliance.intercept.MethodInterceptor;
import java.lang.reflect.Method;
import com.sekwah.advancedportals.shadowed.inject.matcher.Matcher;
import java.util.Collection;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionListener;
import com.sekwah.advancedportals.shadowed.inject.MembersInjector;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.spi.TypeEncounter;

final class EncounterImpl<T> implements TypeEncounter<T>
{
    private final Errors errors;
    private final Lookups lookups;
    private List<MembersInjector<? super T>> membersInjectors;
    private List<InjectionListener<? super T>> injectionListeners;
    private List<MethodAspect> aspects;
    private boolean valid;
    
    EncounterImpl(final Errors errors, final Lookups lookups) {
        this.valid = true;
        this.errors = errors;
        this.lookups = lookups;
    }
    
    void invalidate() {
        this.valid = false;
    }
    
    ImmutableList<MethodAspect> getAspects() {
        return (this.aspects == null) ? ImmutableList.of() : ImmutableList.copyOf((Collection<? extends MethodAspect>)this.aspects);
    }
    
    @Override
    public void bindInterceptor(final Matcher<? super Method> methodMatcher, final MethodInterceptor... interceptors) {
        Preconditions.checkState(this.valid, (Object)"Encounters may not be used after hear() returns.");
        if (this.aspects == null) {
            this.aspects = (List<MethodAspect>)Lists.newArrayList();
        }
        this.aspects.add(new MethodAspect(Matchers.any(), methodMatcher, interceptors));
    }
    
    ImmutableSet<MembersInjector<? super T>> getMembersInjectors() {
        return (this.membersInjectors == null) ? ImmutableSet.of() : ImmutableSet.copyOf((Collection<? extends MembersInjector<? super T>>)this.membersInjectors);
    }
    
    ImmutableSet<InjectionListener<? super T>> getInjectionListeners() {
        return (this.injectionListeners == null) ? ImmutableSet.of() : ImmutableSet.copyOf((Collection<? extends InjectionListener<? super T>>)this.injectionListeners);
    }
    
    @Override
    public void register(final MembersInjector<? super T> membersInjector) {
        Preconditions.checkState(this.valid, (Object)"Encounters may not be used after hear() returns.");
        if (this.membersInjectors == null) {
            this.membersInjectors = (List<MembersInjector<? super T>>)Lists.newArrayList();
        }
        this.membersInjectors.add(membersInjector);
    }
    
    @Override
    public void register(final InjectionListener<? super T> injectionListener) {
        Preconditions.checkState(this.valid, (Object)"Encounters may not be used after hear() returns.");
        if (this.injectionListeners == null) {
            this.injectionListeners = (List<InjectionListener<? super T>>)Lists.newArrayList();
        }
        this.injectionListeners.add(injectionListener);
    }
    
    @Override
    public void addError(final String message, final Object... arguments) {
        Preconditions.checkState(this.valid, (Object)"Encounters may not be used after hear() returns.");
        this.errors.addMessage(message, arguments);
    }
    
    @Override
    public void addError(final Throwable t) {
        Preconditions.checkState(this.valid, (Object)"Encounters may not be used after hear() returns.");
        this.errors.errorInUserCode(t, "An exception was caught and reported. Message: %s", t.getMessage());
    }
    
    @Override
    public void addError(final Message message) {
        Preconditions.checkState(this.valid, (Object)"Encounters may not be used after hear() returns.");
        this.errors.addMessage(message);
    }
    
    @Override
    public <T> Provider<T> getProvider(final Key<T> key) {
        Preconditions.checkState(this.valid, (Object)"Encounters may not be used after hear() returns.");
        return this.lookups.getProvider(key);
    }
    
    @Override
    public <T> Provider<T> getProvider(final Class<T> type) {
        return this.getProvider((Key<T>)Key.get((Class<T>)type));
    }
    
    @Override
    public <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> typeLiteral) {
        Preconditions.checkState(this.valid, (Object)"Encounters may not be used after hear() returns.");
        return this.lookups.getMembersInjector(typeLiteral);
    }
    
    @Override
    public <T> MembersInjector<T> getMembersInjector(final Class<T> type) {
        return this.getMembersInjector((TypeLiteral<T>)TypeLiteral.get((Class<T>)type));
    }
}
