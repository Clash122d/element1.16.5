// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.eventbus;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collection;
import java.util.Map;
import com.google.common.collect.Multimap;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import com.google.common.collect.SetMultimap;
import java.util.concurrent.locks.ReadWriteLock;
import org.apache.logging.log4j.Logger;

public final class EventBus
{
    private static final Logger LOGGER;
    private final ReadWriteLock lock;
    private final SetMultimap<Class<?>, EventHandler> handlersByType;
    private final SubscriberFindingStrategy finder;
    private final HierarchyCache flattenHierarchyCache;
    
    public EventBus() {
        this.lock = new ReentrantReadWriteLock();
        this.handlersByType = (SetMultimap<Class<?>, EventHandler>)HashMultimap.create();
        this.finder = new AnnotatedSubscriberFinder();
        this.flattenHierarchyCache = new HierarchyCache();
    }
    
    public void subscribe(final Class<?> clazz, final EventHandler handler) {
        Preconditions.checkNotNull((Object)clazz);
        Preconditions.checkNotNull((Object)handler);
        this.lock.writeLock().lock();
        try {
            this.handlersByType.put((Object)clazz, (Object)handler);
        }
        finally {
            this.lock.writeLock().unlock();
        }
    }
    
    public void subscribeAll(final Multimap<Class<?>, EventHandler> handlers) {
        Preconditions.checkNotNull((Object)handlers);
        this.lock.writeLock().lock();
        try {
            this.handlersByType.putAll((Multimap)handlers);
        }
        finally {
            this.lock.writeLock().unlock();
        }
    }
    
    public void unsubscribe(final Class<?> clazz, final EventHandler handler) {
        Preconditions.checkNotNull((Object)clazz);
        Preconditions.checkNotNull((Object)handler);
        this.lock.writeLock().lock();
        try {
            this.handlersByType.remove((Object)clazz, (Object)handler);
        }
        finally {
            this.lock.writeLock().unlock();
        }
    }
    
    public void unsubscribeAll(final Multimap<Class<?>, EventHandler> handlers) {
        Preconditions.checkNotNull((Object)handlers);
        this.lock.writeLock().lock();
        try {
            for (final Map.Entry<Class<?>, Collection<EventHandler>> entry : handlers.asMap().entrySet()) {
                this.handlersByType.get((Object)entry.getKey()).removeAll(entry.getValue());
            }
        }
        finally {
            this.lock.writeLock().unlock();
        }
    }
    
    public void register(final Object object) {
        this.subscribeAll(this.finder.findAllSubscribers(object));
    }
    
    public void unregister(final Object object) {
        this.unsubscribeAll(this.finder.findAllSubscribers(object));
    }
    
    public void post(final Object event) {
        final List<EventHandler> dispatching = new ArrayList<EventHandler>();
        final Set<Class<?>> dispatchTypes = this.flattenHierarchyCache.get(event.getClass());
        this.lock.readLock().lock();
        try {
            for (final Class<?> eventType : dispatchTypes) {
                final Set<EventHandler> wrappers = this.handlersByType.get((Object)eventType);
                if (wrappers != null && !wrappers.isEmpty()) {
                    dispatching.addAll(wrappers);
                }
            }
        }
        finally {
            this.lock.readLock().unlock();
        }
        Collections.sort(dispatching);
        for (final EventHandler handler : dispatching) {
            this.dispatch(event, handler);
        }
    }
    
    private void dispatch(final Object event, final EventHandler handler) {
        try {
            handler.handleEvent(event);
        }
        catch (final InvocationTargetException e) {
            EventBus.LOGGER.error("Could not dispatch event: " + event + " to handler " + handler, (Throwable)e);
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
