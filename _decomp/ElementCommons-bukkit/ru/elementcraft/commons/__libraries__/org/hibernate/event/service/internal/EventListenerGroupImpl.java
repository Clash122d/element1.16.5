// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.service.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.JpaBootstrapSensitive;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistryConsumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerRegistrationException;
import java.util.function.Consumer;
import java.lang.reflect.Array;
import java.util.function.BiFunction;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventActionWithParameter;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventType;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.DuplicationStrategy;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;

class EventListenerGroupImpl<T> implements EventListenerGroup<T>
{
    private static final Logger log;
    private static final Set<DuplicationStrategy> DEFAULT_DUPLICATION_STRATEGIES;
    private static final CompletableFuture COMPLETED;
    private final EventType<T> eventType;
    private final CallbackRegistry callbackRegistry;
    private final boolean isJpaBootstrap;
    private volatile Set<DuplicationStrategy> duplicationStrategies;
    private volatile T[] listeners;
    private volatile List<T> listenersAsList;
    
    public EventListenerGroupImpl(final EventType<T> eventType, final CallbackRegistry callbackRegistry, final boolean isJpaBootstrap) {
        this.duplicationStrategies = EventListenerGroupImpl.DEFAULT_DUPLICATION_STRATEGIES;
        this.listeners = null;
        this.listenersAsList = Collections.emptyList();
        this.eventType = eventType;
        this.callbackRegistry = callbackRegistry;
        this.isJpaBootstrap = isJpaBootstrap;
    }
    
    @Override
    public EventType<T> getEventType() {
        return this.eventType;
    }
    
    @Override
    public boolean isEmpty() {
        return this.count() <= 0;
    }
    
    @Override
    public int count() {
        final T[] ls = this.listeners;
        return (ls == null) ? 0 : ls.length;
    }
    
    @Override
    public void clear() {
        this.duplicationStrategies = new LinkedHashSet<DuplicationStrategy>();
        this.setListeners(null);
    }
    
    private synchronized void setListeners(final T[] newListeners) {
        this.listeners = newListeners;
        if (newListeners == null || newListeners.length == 0) {
            this.listenersAsList = Collections.emptyList();
        }
        else {
            this.listenersAsList = Arrays.asList(newListeners);
        }
    }
    
    @Override
    public void clearListeners() {
        this.setListeners(null);
    }
    
    @Override
    public final <U> void fireLazyEventOnEachListener(final Supplier<U> eventSupplier, final BiConsumer<T, U> actionOnEvent) {
        final T[] ls = this.listeners;
        if (ls != null && ls.length != 0) {
            final U event = eventSupplier.get();
            for (int i = 0; i < ls.length; ++i) {
                actionOnEvent.accept(ls[i], event);
            }
        }
    }
    
    @Override
    public final <U> void fireEventOnEachListener(final U event, final BiConsumer<T, U> actionOnEvent) {
        final T[] ls = this.listeners;
        if (ls != null) {
            for (int i = 0; i < ls.length; ++i) {
                actionOnEvent.accept(ls[i], event);
            }
        }
    }
    
    @Override
    public <U, X> void fireEventOnEachListener(final U event, final X parameter, final EventActionWithParameter<T, U, X> actionOnEvent) {
        final T[] ls = this.listeners;
        if (ls != null) {
            for (int i = 0; i < ls.length; ++i) {
                actionOnEvent.applyEventToListener(ls[i], event, parameter);
            }
        }
    }
    
    @Override
    public <R, U, RL> CompletionStage<R> fireEventOnEachListener(final U event, final Function<RL, Function<U, CompletionStage<R>>> fun) {
        CompletionStage<R> ret = EventListenerGroupImpl.COMPLETED;
        final T[] ls = this.listeners;
        if (ls != null && ls.length != 0) {
            for (final T listener : ls) {
                ret = ret.thenCompose(v -> fun.apply(listener).apply(event));
            }
        }
        return ret;
    }
    
    @Override
    public <R, U, RL, X> CompletionStage<R> fireEventOnEachListener(final U event, final X param, final Function<RL, BiFunction<U, X, CompletionStage<R>>> fun) {
        CompletionStage<R> ret = EventListenerGroupImpl.COMPLETED;
        final T[] ls = this.listeners;
        if (ls != null && ls.length != 0) {
            for (final T listener : ls) {
                ret = ret.thenCompose(v -> fun.apply(listener).apply(event, param));
            }
        }
        return ret;
    }
    
    @Override
    public <R, U, RL> CompletionStage<R> fireLazyEventOnEachListener(final Supplier<U> eventSupplier, final Function<RL, Function<U, CompletionStage<R>>> fun) {
        CompletionStage<R> ret = EventListenerGroupImpl.COMPLETED;
        final T[] ls = this.listeners;
        if (ls != null && ls.length != 0) {
            final U event = eventSupplier.get();
            for (final T listener : ls) {
                ret = ret.thenCompose(v -> fun.apply(listener).apply(event));
            }
        }
        return ret;
    }
    
    @Override
    public void addDuplicationStrategy(final DuplicationStrategy strategy) {
        if (this.duplicationStrategies == EventListenerGroupImpl.DEFAULT_DUPLICATION_STRATEGIES) {
            this.duplicationStrategies = makeDefaultDuplicationStrategy();
        }
        this.duplicationStrategies.add(strategy);
    }
    
    @Override
    public void appendListener(final T listener) {
        this.handleListenerAddition(listener, this::internalAppend);
    }
    
    @SafeVarargs
    @Override
    public final void appendListeners(final T... listeners) {
        for (int i = 0; i < listeners.length; ++i) {
            this.handleListenerAddition(listeners[i], this::internalAppend);
        }
    }
    
    private void internalAppend(final T listener) {
        this.prepareListener(listener);
        final T[] listenersRead = this.listeners;
        T[] listenersWrite;
        if (listenersRead == null) {
            listenersWrite = (T[])Array.newInstance(this.eventType.baseListenerInterface(), 1);
            listenersWrite[0] = listener;
        }
        else {
            final int size = listenersRead.length;
            listenersWrite = (T[])Array.newInstance(this.eventType.baseListenerInterface(), size + 1);
            System.arraycopy(listenersRead, 0, listenersWrite, 0, size);
            listenersWrite[size] = listener;
        }
        this.setListeners(listenersWrite);
    }
    
    @Override
    public void prependListener(final T listener) {
        this.handleListenerAddition(listener, this::internalPrepend);
    }
    
    @SafeVarargs
    @Override
    public final void prependListeners(final T... listeners) {
        for (int i = 0; i < listeners.length; ++i) {
            this.handleListenerAddition(listeners[i], this::internalPrepend);
        }
    }
    
    private void internalPrepend(final T listener) {
        this.prepareListener(listener);
        final T[] listenersRead = this.listeners;
        T[] listenersWrite;
        if (listenersRead == null) {
            listenersWrite = (T[])Array.newInstance(this.eventType.baseListenerInterface(), 1);
            listenersWrite[0] = listener;
        }
        else {
            final int size = listenersRead.length;
            listenersWrite = (T[])Array.newInstance(this.eventType.baseListenerInterface(), size + 1);
            listenersWrite[0] = listener;
            System.arraycopy(listenersRead, 0, listenersWrite, 1, size);
        }
        this.setListeners(listenersWrite);
    }
    
    private void handleListenerAddition(final T listener, final Consumer<T> additionHandler) {
        final T[] listenersRead = this.listeners;
        if (listenersRead == null) {
            additionHandler.accept(listener);
            return;
        }
        final T[] listenersWrite = (T[])Array.newInstance(this.eventType.baseListenerInterface(), listenersRead.length);
        System.arraycopy(listenersRead, 0, listenersWrite, 0, listenersRead.length);
        final boolean debugEnabled = EventListenerGroupImpl.log.isDebugEnabled();
        for (final DuplicationStrategy strategy : this.duplicationStrategies) {
            for (int i = 0; i < listenersRead.length; ++i) {
                final T existingListener = listenersRead[i];
                if (debugEnabled) {
                    EventListenerGroupImpl.log.debugf("Checking incoming listener [`%s`] for match against existing listener [`%s`]", listener, existingListener);
                }
                if (strategy.areMatch(listener, existingListener)) {
                    if (debugEnabled) {
                        EventListenerGroupImpl.log.debugf("Found listener match between `%s` and `%s`", listener, existingListener);
                    }
                    switch (strategy.getAction()) {
                        case ERROR: {
                            throw new EventListenerRegistrationException("Duplicate event listener found");
                        }
                        case KEEP_ORIGINAL: {
                            if (debugEnabled) {
                                EventListenerGroupImpl.log.debugf("Skipping listener registration (%s) : `%s`", strategy.getAction(), listener);
                            }
                            return;
                        }
                        case REPLACE_ORIGINAL: {
                            if (debugEnabled) {
                                EventListenerGroupImpl.log.debugf("Replacing listener registration (%s) : `%s` -> `%s`", strategy.getAction(), existingListener, listener);
                            }
                            this.prepareListener(listener);
                            listenersWrite[i] = listener;
                            break;
                        }
                    }
                    this.setListeners(listenersWrite);
                    return;
                }
            }
        }
        this.checkAgainstBaseInterface(listener);
        this.performInjections(listener);
        additionHandler.accept(listener);
    }
    
    private void prepareListener(final T listener) {
        this.checkAgainstBaseInterface(listener);
        this.performInjections(listener);
    }
    
    private void performInjections(final T listener) {
        if (listener instanceof CallbackRegistryConsumer) {
            ((CallbackRegistryConsumer)listener).injectCallbackRegistry(this.callbackRegistry);
        }
        if (listener instanceof JpaBootstrapSensitive) {
            ((JpaBootstrapSensitive)listener).wasJpaBootstrap(this.isJpaBootstrap);
        }
    }
    
    private void checkAgainstBaseInterface(final T listener) {
        if (!this.eventType.baseListenerInterface().isInstance(listener)) {
            throw new EventListenerRegistrationException("Listener did not implement expected interface [" + this.eventType.baseListenerInterface().getName());
        }
    }
    
    @Deprecated
    @Override
    public final Iterable<T> listeners() {
        return this.listenersAsList;
    }
    
    private static Set<DuplicationStrategy> makeDefaultDuplicationStrategy() {
        final Set<DuplicationStrategy> duplicationStrategies = new LinkedHashSet<DuplicationStrategy>();
        duplicationStrategies.add(new DuplicationStrategy() {
            @Override
            public boolean areMatch(final Object listener, final Object original) {
                return listener.getClass().equals(original.getClass());
            }
            
            @Override
            public Action getAction() {
                return Action.ERROR;
            }
        });
        return duplicationStrategies;
    }
    
    static {
        log = Logger.getLogger(EventListenerGroupImpl.class);
        DEFAULT_DUPLICATION_STRATEGIES = Collections.unmodifiableSet((Set<? extends DuplicationStrategy>)makeDefaultDuplicationStrategy());
        COMPLETED = CompletableFuture.completedFuture((Object)null);
    }
}
