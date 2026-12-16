// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import ru.elementcraft.commons.__libraries__.com.google.inject.Stage;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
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
    
     <T> Initializable<T> requestInjection(final InjectorImpl injector, TypeLiteral<T> type, final T instance, final Binding<T> binding, final Object source, final Set<InjectionPoint> injectionPoints, final Errors errors) {
        Preconditions.checkNotNull(source);
        Preconditions.checkState(!this.validationStarted, (Object)"Member injection could not be requested after validation is started");
        final ProvisionListenerStackCallback<T> provisionCallback = (binding == null) ? null : injector.provisionListenerStore.get(binding);
        if (instance == null || (injectionPoints.isEmpty() && !injector.membersInjectorStore.hasTypeListeners() && provisionCallback == null)) {
            return Initializables.of(instance);
        }
        if (type == null) {
            final TypeLiteral<T> instanceType = type = TypeLiteral.get(instance.getClass());
        }
        if (this.initializablesCache.containsKey(instance)) {
            final InjectableReference<T> cached = (InjectableReference<T>)this.initializablesCache.get(instance);
            if (!((InjectableReference<Object>)cached).type.equals(type)) {
                errors.requestInjectionWithDifferentTypes(instance, ((InjectableReference<Object>)cached).type, ((InjectableReference<Object>)cached).source, type);
            }
            return cached;
        }
        final InjectableReference<T> injectableReference = new InjectableReference<T>(injector, instance, type, (binding == null) ? null : binding.getKey(), provisionCallback, source, this.cycleDetectingLockFactory.create(instance.getClass()));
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
        private final TypeLiteral<T> type;
        private final Object source;
        private final Key<T> key;
        private final ProvisionListenerStackCallback<T> provisionCallback;
        private final CycleDetectingLock<?> lock;
        
        public InjectableReference(final InjectorImpl injector, final T instance, final TypeLiteral<T> type, final Key<T> key, final ProvisionListenerStackCallback<T> provisionCallback, final Object source, final CycleDetectingLock<?> lock) {
            this.state = InjectableReferenceState.NEW;
            this.membersInjector = null;
            this.injector = injector;
            this.key = key;
            this.provisionCallback = provisionCallback;
            this.instance = Preconditions.checkNotNull(instance, (Object)"instance");
            this.type = Preconditions.checkNotNull(type, (Object)"type");
            this.source = Preconditions.checkNotNull(source, (Object)"source");
            this.lock = Preconditions.checkNotNull(lock, (Object)"lock");
        }
        
        public void validate(final Errors errors) throws ErrorsException {
            Preconditions.checkNotNull(this.membersInjector = this.injector.membersInjectorStore.get(this.type, errors.withSource(this.source)), "No membersInjector available for type: %s, from key: %s", this.type, this.key);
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
                        throw new IllegalStateException("Unknown state: " + this.state);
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
