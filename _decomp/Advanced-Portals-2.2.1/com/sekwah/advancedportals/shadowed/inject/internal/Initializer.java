// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.collect.Multimap;
import com.sekwah.advancedportals.shadowed.inject.Stage;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.Key;
import java.util.Iterator;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import com.sekwah.advancedportals.shadowed.guava.collect.Maps;
import com.sekwah.advancedportals.shadowed.guava.collect.Lists;
import java.util.IdentityHashMap;
import java.util.List;

final class Initializer
{
    private volatile boolean validationStarted;
    private final CycleDetectingLock.CycleDetectingLockFactory<Class<?>> cycleDetectingLockFactory;
    private final List<InjectableReference<?>> pendingInjections;
    private final IdentityHashMap<Object, InjectableReference<?>> initializablesCache;
    
    Initializer() {
        this.validationStarted = false;
        this.cycleDetectingLockFactory = new CycleDetectingLock.CycleDetectingLockFactory<Class<?>>();
        this.pendingInjections = (List<InjectableReference<?>>)Lists.newArrayList();
        this.initializablesCache = Maps.newIdentityHashMap();
    }
    
     <T> Initializable<T> requestInjection(final InjectorImpl injector, final T instance, final Binding<T> binding, final Object source, final Set<InjectionPoint> injectionPoints) {
        Preconditions.checkNotNull(source);
        Preconditions.checkState(!this.validationStarted, (Object)"Member injection could not be requested after validation is started");
        final ProvisionListenerStackCallback<T> provisionCallback = (binding == null) ? null : injector.provisionListenerStore.get(binding);
        if (instance == null || (injectionPoints.isEmpty() && !injector.membersInjectorStore.hasTypeListeners() && provisionCallback == null)) {
            return Initializables.of(instance);
        }
        if (this.initializablesCache.containsKey(instance)) {
            final Initializable<T> cached = (Initializable<T>)this.initializablesCache.get(instance);
            return cached;
        }
        final InjectableReference<T> injectableReference = new InjectableReference<T>(injector, instance, (binding == null) ? null : binding.getKey(), provisionCallback, source, this.cycleDetectingLockFactory.create(instance.getClass()));
        this.initializablesCache.put(instance, injectableReference);
        this.pendingInjections.add(injectableReference);
        return injectableReference;
    }
    
    void validateOustandingInjections(final Errors errors) {
        this.validationStarted = true;
        this.initializablesCache.clear();
        for (final InjectableReference<?> reference : this.pendingInjections) {
            try {
                reference.validate(errors);
            }
            catch (final ErrorsException e) {
                errors.merge(e.getErrors());
            }
        }
    }
    
    void injectAll(final Errors errors) {
        Preconditions.checkState(this.validationStarted, (Object)"Validation should be done before injection");
        for (final InjectableReference<?> reference : this.pendingInjections) {
            try {
                reference.get();
            }
            catch (final InternalProvisionException ipe) {
                errors.merge(ipe);
            }
        }
        this.pendingInjections.clear();
    }
    
    private enum InjectableReferenceState
    {
        NEW, 
        VALIDATED, 
        INJECTING, 
        READY;
    }
    
    private static class InjectableReference<T> implements Initializable<T>
    {
        private volatile InjectableReferenceState state;
        private volatile MembersInjectorImpl<T> membersInjector;
        private final InjectorImpl injector;
        private final T instance;
        private final Object source;
        private final Key<T> key;
        private final ProvisionListenerStackCallback<T> provisionCallback;
        private final CycleDetectingLock<?> lock;
        
        public InjectableReference(final InjectorImpl injector, final T instance, final Key<T> key, final ProvisionListenerStackCallback<T> provisionCallback, final Object source, final CycleDetectingLock<?> lock) {
            this.state = InjectableReferenceState.NEW;
            this.membersInjector = null;
            this.injector = injector;
            this.key = key;
            this.provisionCallback = provisionCallback;
            this.instance = Preconditions.checkNotNull(instance, (Object)"instance");
            this.source = Preconditions.checkNotNull(source, (Object)"source");
            this.lock = Preconditions.checkNotNull(lock, (Object)"lock");
        }
        
        public void validate(final Errors errors) throws ErrorsException {
            final TypeLiteral<T> type = TypeLiteral.get(this.instance.getClass());
            Preconditions.checkNotNull(this.membersInjector = this.injector.membersInjectorStore.get(type, errors.withSource(this.source)), "No membersInjector available for instance: %s, from key: %s", this.instance, this.key);
            this.state = InjectableReferenceState.VALIDATED;
        }
        
        @Override
        public T get() throws InternalProvisionException {
            if (this.state == InjectableReferenceState.READY) {
                return this.instance;
            }
            final Multimap<?, ?> lockCycle = this.lock.lockOrDetectPotentialLocksCycle();
            if (!lockCycle.isEmpty()) {
                return this.instance;
            }
            try {
                switch (this.state) {
                    case READY: {
                        return this.instance;
                    }
                    case INJECTING: {
                        return this.instance;
                    }
                    case VALIDATED: {
                        this.state = InjectableReferenceState.INJECTING;
                        try {
                            this.membersInjector.injectAndNotify(this.instance, this.key, this.provisionCallback, this.source, this.injector.options.stage == Stage.TOOL);
                        }
                        catch (final InternalProvisionException ipe) {
                            throw ipe.addSource(this.source);
                        }
                        this.state = InjectableReferenceState.READY;
                        return this.instance;
                    }
                    case NEW: {
                        throw new IllegalStateException("InjectableReference is not validated yet");
                    }
                    default: {
                        final String value = String.valueOf(this.state);
                        throw new IllegalStateException(new StringBuilder(15 + String.valueOf(value).length()).append("Unknown state: ").append(value).toString());
                    }
                }
            }
            finally {
                this.lock.unlock();
            }
        }
        
        @Override
        public String toString() {
            return this.instance.toString();
        }
    }
}
