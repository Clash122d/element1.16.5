// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.service.internal;

import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultSaveOrUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultSaveEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultReplicateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultRefreshEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.PostUpsertEventListenerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.PostUpdateEventListenerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultPostLoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.PostInsertEventListenerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.PostDeleteEventListenerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultPreLoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultMergeEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultLockEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultInitializeCollectionEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultResolveNaturalIdEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultLoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultFlushEntityEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultFlushEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultEvictEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultDirtyCheckEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultDeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultPersistOnFlushEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultPersistEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.DefaultAutoFlushEventListener;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerRegistrationException;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.DuplicationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventType;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerRegistry;

public class EventListenerRegistryImpl implements EventListenerRegistry
{
    private final EventListenerGroup[] eventListeners;
    private final Map<Class<?>, Object> listenerClassToInstanceMap;
    
    private EventListenerRegistryImpl(final EventListenerGroup[] eventListeners) {
        this.listenerClassToInstanceMap = new HashMap<Class<?>, Object>();
        this.eventListeners = eventListeners;
    }
    
    @Override
    public <T> EventListenerGroup<T> getEventListenerGroup(final EventType<T> eventType) {
        if (this.eventListeners.length < eventType.ordinal() + 1) {
            throw new HibernateException("Unable to find listeners for type [" + eventType.eventName());
        }
        final EventListenerGroup<T> listeners = this.eventListeners[eventType.ordinal()];
        if (listeners == null) {
            throw new HibernateException("Unable to find listeners for type [" + eventType.eventName());
        }
        return listeners;
    }
    
    @Override
    public void addDuplicationStrategy(final DuplicationStrategy strategy) {
        for (final EventListenerGroup group : this.eventListeners) {
            if (group != null) {
                group.addDuplicationStrategy(strategy);
            }
        }
    }
    
    @SafeVarargs
    @Override
    public final <T> void setListeners(final EventType<T> type, final Class<? extends T>... listenerClasses) {
        this.setListeners(type, (T[])this.resolveListenerInstances((EventType<T>)type, (Class<? extends T>[])listenerClasses));
    }
    
    private <T> T[] resolveListenerInstances(final EventType<T> type, final Class<? extends T>... listenerClasses) {
        final T[] listeners = (T[])Array.newInstance(type.baseListenerInterface(), listenerClasses.length);
        for (int i = 0; i < listenerClasses.length; ++i) {
            listeners[i] = this.resolveListenerInstance((Class<T>)listenerClasses[i]);
        }
        return listeners;
    }
    
    private <T> T resolveListenerInstance(final Class<T> listenerClass) {
        T listenerInstance = (T)this.listenerClassToInstanceMap.get(listenerClass);
        if (listenerInstance == null) {
            listenerInstance = (T)this.instantiateListener((Class<Object>)listenerClass);
            this.listenerClassToInstanceMap.put(listenerClass, listenerInstance);
        }
        return listenerInstance;
    }
    
    private <T> T instantiateListener(final Class<T> listenerClass) {
        try {
            return listenerClass.newInstance();
        }
        catch (final Exception e) {
            throw new EventListenerRegistrationException("Unable to instantiate specified event listener class: " + listenerClass.getName(), (Throwable)e);
        }
    }
    
    @SafeVarargs
    @Override
    public final <T> void setListeners(final EventType<T> type, final T... listeners) {
        final EventListenerGroup<T> registeredListeners = this.getEventListenerGroup(type);
        registeredListeners.clear();
        if (listeners != null) {
            for (final T listener : listeners) {
                registeredListeners.appendListener(listener);
            }
        }
    }
    
    @SafeVarargs
    @Override
    public final <T> void appendListeners(final EventType<T> type, final Class<? extends T>... listenerClasses) {
        this.appendListeners(type, (T[])this.resolveListenerInstances((EventType<T>)type, (Class<? extends T>[])listenerClasses));
    }
    
    @SafeVarargs
    @Override
    public final <T> void appendListeners(final EventType<T> type, final T... listeners) {
        this.getEventListenerGroup(type).appendListeners(listeners);
    }
    
    @SafeVarargs
    @Override
    public final <T> void prependListeners(final EventType<T> type, final Class<? extends T>... listenerClasses) {
        this.prependListeners(type, (T[])this.resolveListenerInstances((EventType<T>)type, (Class<? extends T>[])listenerClasses));
    }
    
    @SafeVarargs
    @Override
    public final <T> void prependListeners(final EventType<T> type, final T... listeners) {
        this.getEventListenerGroup(type).prependListeners(listeners);
    }
    
    public static class Builder
    {
        private final CallbackRegistry callbackRegistry;
        private final boolean jpaBootstrap;
        private final Map<EventType<?>, EventListenerGroup<?>> listenerGroupMap;
        
        public Builder(final CallbackRegistry callbackRegistry, final boolean jpaBootstrap) {
            this.listenerGroupMap = new TreeMap<EventType<?>, EventListenerGroup<?>>(Comparator.comparing((Function<? super EventType<?>, ? extends Comparable>)EventType::ordinal));
            this.callbackRegistry = callbackRegistry;
            this.jpaBootstrap = jpaBootstrap;
            this.applyStandardListeners();
        }
        
        private void applyStandardListeners() {
            this.prepareListeners((EventType<DefaultAutoFlushEventListener>)EventType.AUTO_FLUSH, new DefaultAutoFlushEventListener());
            this.prepareListeners((EventType<DefaultPersistEventListener>)EventType.PERSIST, new DefaultPersistEventListener());
            this.prepareListeners((EventType<DefaultPersistOnFlushEventListener>)EventType.PERSIST_ONFLUSH, new DefaultPersistOnFlushEventListener());
            this.prepareListeners((EventType<DefaultDeleteEventListener>)EventType.DELETE, new DefaultDeleteEventListener());
            this.prepareListeners((EventType<DefaultDirtyCheckEventListener>)EventType.DIRTY_CHECK, new DefaultDirtyCheckEventListener());
            this.prepareListeners((EventType<DefaultEvictEventListener>)EventType.EVICT, new DefaultEvictEventListener());
            this.prepareListeners(EventType.CLEAR);
            this.prepareListeners((EventType<DefaultFlushEventListener>)EventType.FLUSH, new DefaultFlushEventListener());
            this.prepareListeners((EventType<DefaultFlushEntityEventListener>)EventType.FLUSH_ENTITY, new DefaultFlushEntityEventListener());
            this.prepareListeners((EventType<DefaultLoadEventListener>)EventType.LOAD, new DefaultLoadEventListener());
            this.prepareListeners((EventType<DefaultResolveNaturalIdEventListener>)EventType.RESOLVE_NATURAL_ID, new DefaultResolveNaturalIdEventListener());
            this.prepareListeners((EventType<DefaultInitializeCollectionEventListener>)EventType.INIT_COLLECTION, new DefaultInitializeCollectionEventListener());
            this.prepareListeners((EventType<DefaultLockEventListener>)EventType.LOCK, new DefaultLockEventListener());
            this.prepareListeners((EventType<DefaultMergeEventListener>)EventType.MERGE, new DefaultMergeEventListener());
            this.prepareListeners(EventType.PRE_COLLECTION_RECREATE);
            this.prepareListeners(EventType.PRE_COLLECTION_REMOVE);
            this.prepareListeners(EventType.PRE_COLLECTION_UPDATE);
            this.prepareListeners(EventType.PRE_DELETE);
            this.prepareListeners(EventType.PRE_INSERT);
            this.prepareListeners((EventType<DefaultPreLoadEventListener>)EventType.PRE_LOAD, new DefaultPreLoadEventListener());
            this.prepareListeners(EventType.PRE_UPDATE);
            this.prepareListeners(EventType.PRE_UPSERT);
            this.prepareListeners(EventType.POST_COLLECTION_RECREATE);
            this.prepareListeners(EventType.POST_COLLECTION_REMOVE);
            this.prepareListeners(EventType.POST_COLLECTION_UPDATE);
            this.prepareListeners(EventType.POST_COMMIT_DELETE);
            this.prepareListeners(EventType.POST_COMMIT_INSERT);
            this.prepareListeners(EventType.POST_COMMIT_UPDATE);
            this.prepareListeners((EventType<PostDeleteEventListenerStandardImpl>)EventType.POST_DELETE, new PostDeleteEventListenerStandardImpl());
            this.prepareListeners((EventType<PostInsertEventListenerStandardImpl>)EventType.POST_INSERT, new PostInsertEventListenerStandardImpl());
            this.prepareListeners((EventType<DefaultPostLoadEventListener>)EventType.POST_LOAD, new DefaultPostLoadEventListener());
            this.prepareListeners((EventType<PostUpdateEventListenerStandardImpl>)EventType.POST_UPDATE, new PostUpdateEventListenerStandardImpl());
            this.prepareListeners((EventType<PostUpsertEventListenerStandardImpl>)EventType.POST_UPSERT, new PostUpsertEventListenerStandardImpl());
            this.prepareListeners((EventType<DefaultUpdateEventListener>)EventType.UPDATE, new DefaultUpdateEventListener());
            this.prepareListeners((EventType<DefaultRefreshEventListener>)EventType.REFRESH, new DefaultRefreshEventListener());
            this.prepareListeners((EventType<DefaultReplicateEventListener>)EventType.REPLICATE, new DefaultReplicateEventListener());
            this.prepareListeners((EventType<DefaultSaveEventListener>)EventType.SAVE, new DefaultSaveEventListener());
            this.prepareListeners((EventType<DefaultSaveOrUpdateEventListener>)EventType.SAVE_UPDATE, new DefaultSaveOrUpdateEventListener());
        }
        
        public <T> void prepareListeners(final EventType<T> eventType) {
            this.prepareListeners(eventType, (T)null);
        }
        
        public <T> void prepareListeners(final EventType<T> type, final T defaultListener) {
            this.prepareListeners(type, defaultListener, t -> {
                if (type == EventType.POST_COMMIT_DELETE || type == EventType.POST_COMMIT_INSERT || type == EventType.POST_COMMIT_UPDATE) {
                    return new PostCommitEventListenerGroupImpl(type, this.callbackRegistry, this.jpaBootstrap);
                }
                else {
                    return (EventListenerGroupImpl<T>)new EventListenerGroupImpl(type, this.callbackRegistry, this.jpaBootstrap);
                }
            });
        }
        
        public <T> void prepareListeners(final EventType<T> type, final T defaultListener, final Function<EventType<T>, EventListenerGroupImpl<T>> groupCreator) {
            final EventListenerGroupImpl<T> listenerGroup = groupCreator.apply(type);
            if (defaultListener != null) {
                listenerGroup.appendListener(defaultListener);
            }
            this.listenerGroupMap.put(type, listenerGroup);
        }
        
        public <T> EventListenerGroup<T> getListenerGroup(final EventType<T> eventType) {
            return (EventListenerGroup)this.listenerGroupMap.get(eventType);
        }
        
        public EventListenerRegistry buildRegistry(final Map<String, EventType<?>> registeredEventTypes) {
            final ArrayList<EventType<?>> eventTypeList = new ArrayList<EventType<?>>(registeredEventTypes.values());
            eventTypeList.sort(Comparator.comparing((Function<? super EventType<?>, ? extends Comparable>)EventType::ordinal));
            final EventListenerGroup<?>[] eventListeners = new EventListenerGroup[eventTypeList.size()];
            int previous = -1;
            for (int i = 0; i < eventTypeList.size(); ++i) {
                final EventType<?> eventType = eventTypeList.get(i);
                assert i == eventType.ordinal();
                assert i - 1 == previous;
                eventListeners[i] = this.listenerGroupMap.get(eventType);
                previous = i;
            }
            return new EventListenerRegistryImpl(eventListeners);
        }
    }
}
