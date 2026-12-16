// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import java.security.AccessController;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashMap;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public final class EventType<T>
{
    private static final AtomicInteger STANDARD_TYPE_COUNTER;
    public static final EventType<LoadEventListener> LOAD;
    public static final EventType<ResolveNaturalIdEventListener> RESOLVE_NATURAL_ID;
    public static final EventType<InitializeCollectionEventListener> INIT_COLLECTION;
    public static final EventType<SaveOrUpdateEventListener> SAVE_UPDATE;
    public static final EventType<SaveOrUpdateEventListener> UPDATE;
    public static final EventType<SaveOrUpdateEventListener> SAVE;
    public static final EventType<PersistEventListener> PERSIST;
    public static final EventType<PersistEventListener> PERSIST_ONFLUSH;
    public static final EventType<MergeEventListener> MERGE;
    public static final EventType<DeleteEventListener> DELETE;
    public static final EventType<ReplicateEventListener> REPLICATE;
    public static final EventType<FlushEventListener> FLUSH;
    public static final EventType<AutoFlushEventListener> AUTO_FLUSH;
    public static final EventType<DirtyCheckEventListener> DIRTY_CHECK;
    public static final EventType<FlushEntityEventListener> FLUSH_ENTITY;
    public static final EventType<ClearEventListener> CLEAR;
    public static final EventType<EvictEventListener> EVICT;
    public static final EventType<LockEventListener> LOCK;
    public static final EventType<RefreshEventListener> REFRESH;
    public static final EventType<PreLoadEventListener> PRE_LOAD;
    public static final EventType<PreDeleteEventListener> PRE_DELETE;
    public static final EventType<PreUpdateEventListener> PRE_UPDATE;
    public static final EventType<PreInsertEventListener> PRE_INSERT;
    public static final EventType<PreUpsertEventListener> PRE_UPSERT;
    public static final EventType<PostLoadEventListener> POST_LOAD;
    public static final EventType<PostDeleteEventListener> POST_DELETE;
    public static final EventType<PostUpdateEventListener> POST_UPDATE;
    public static final EventType<PostInsertEventListener> POST_INSERT;
    public static final EventType<PostUpsertEventListener> POST_UPSERT;
    public static final EventType<PostDeleteEventListener> POST_COMMIT_DELETE;
    public static final EventType<PostUpdateEventListener> POST_COMMIT_UPDATE;
    public static final EventType<PostInsertEventListener> POST_COMMIT_INSERT;
    public static final EventType<PreCollectionRecreateEventListener> PRE_COLLECTION_RECREATE;
    public static final EventType<PreCollectionRemoveEventListener> PRE_COLLECTION_REMOVE;
    public static final EventType<PreCollectionUpdateEventListener> PRE_COLLECTION_UPDATE;
    public static final EventType<PostCollectionRecreateEventListener> POST_COLLECTION_RECREATE;
    public static final EventType<PostCollectionRemoveEventListener> POST_COLLECTION_REMOVE;
    public static final EventType<PostCollectionUpdateEventListener> POST_COLLECTION_UPDATE;
    private static final Map<String, EventType<?>> STANDARD_TYPE_BY_NAME_MAP;
    private final String eventName;
    private final Class<T> baseListenerInterface;
    private final int ordinal;
    private final boolean isStandardEvent;
    
    private static <T> EventType<T> create(final String name, final Class<T> listenerRole) {
        return new EventType<T>(name, listenerRole, EventType.STANDARD_TYPE_COUNTER.getAndIncrement(), true);
    }
    
    public static <T> EventType<T> create(final String name, final Class<T> listenerRole, final int ordinal) {
        return new EventType<T>(name, listenerRole, ordinal, false);
    }
    
    public static EventType<?> resolveEventTypeByName(final String eventName) {
        if (eventName == null) {
            throw new HibernateException("event name to resolve cannot be null");
        }
        final EventType<?> eventType = EventType.STANDARD_TYPE_BY_NAME_MAP.get(eventName);
        if (eventType == null) {
            throw new HibernateException("Unable to locate proper event type for event name [" + eventName);
        }
        return eventType;
    }
    
    public static Collection<EventType<?>> values() {
        return EventType.STANDARD_TYPE_BY_NAME_MAP.values();
    }
    
    static void registerStandardTypes(final Map<String, EventType<?>> eventTypes) {
        eventTypes.putAll(EventType.STANDARD_TYPE_BY_NAME_MAP);
    }
    
    private EventType(final String eventName, final Class<T> baseListenerInterface, final int ordinal, final boolean isStandardEvent) {
        this.eventName = eventName;
        this.baseListenerInterface = baseListenerInterface;
        this.ordinal = ordinal;
        this.isStandardEvent = isStandardEvent;
    }
    
    public String eventName() {
        return this.eventName;
    }
    
    public Class baseListenerInterface() {
        return this.baseListenerInterface;
    }
    
    public int ordinal() {
        return this.ordinal;
    }
    
    public boolean isStandardEvent() {
        return this.isStandardEvent;
    }
    
    @Override
    public String toString() {
        return this.eventName();
    }
    
    static {
        STANDARD_TYPE_COUNTER = new AtomicInteger();
        LOAD = create("load", LoadEventListener.class);
        RESOLVE_NATURAL_ID = create("resolve-natural-id", ResolveNaturalIdEventListener.class);
        INIT_COLLECTION = create("load-collection", InitializeCollectionEventListener.class);
        SAVE_UPDATE = create("save-update", SaveOrUpdateEventListener.class);
        UPDATE = create("update", SaveOrUpdateEventListener.class);
        SAVE = create("save", SaveOrUpdateEventListener.class);
        PERSIST = create("create", PersistEventListener.class);
        PERSIST_ONFLUSH = create("create-onflush", PersistEventListener.class);
        MERGE = create("merge", MergeEventListener.class);
        DELETE = create("delete", DeleteEventListener.class);
        REPLICATE = create("replicate", ReplicateEventListener.class);
        FLUSH = create("flush", FlushEventListener.class);
        AUTO_FLUSH = create("auto-flush", AutoFlushEventListener.class);
        DIRTY_CHECK = create("dirty-check", DirtyCheckEventListener.class);
        FLUSH_ENTITY = create("flush-entity", FlushEntityEventListener.class);
        CLEAR = create("clear", ClearEventListener.class);
        EVICT = create("evict", EvictEventListener.class);
        LOCK = create("lock", LockEventListener.class);
        REFRESH = create("refresh", RefreshEventListener.class);
        PRE_LOAD = create("pre-load", PreLoadEventListener.class);
        PRE_DELETE = create("pre-delete", PreDeleteEventListener.class);
        PRE_UPDATE = create("pre-update", PreUpdateEventListener.class);
        PRE_INSERT = create("pre-insert", PreInsertEventListener.class);
        PRE_UPSERT = create("pre-upsert", PreUpsertEventListener.class);
        POST_LOAD = create("post-load", PostLoadEventListener.class);
        POST_DELETE = create("post-delete", PostDeleteEventListener.class);
        POST_UPDATE = create("post-update", PostUpdateEventListener.class);
        POST_INSERT = create("post-insert", PostInsertEventListener.class);
        POST_UPSERT = create("post-upsert", PostUpsertEventListener.class);
        POST_COMMIT_DELETE = create("post-commit-delete", PostDeleteEventListener.class);
        POST_COMMIT_UPDATE = create("post-commit-update", PostUpdateEventListener.class);
        POST_COMMIT_INSERT = create("post-commit-insert", PostInsertEventListener.class);
        PRE_COLLECTION_RECREATE = create("pre-collection-recreate", PreCollectionRecreateEventListener.class);
        PRE_COLLECTION_REMOVE = create("pre-collection-remove", PreCollectionRemoveEventListener.class);
        PRE_COLLECTION_UPDATE = create("pre-collection-update", PreCollectionUpdateEventListener.class);
        POST_COLLECTION_RECREATE = create("post-collection-recreate", PostCollectionRecreateEventListener.class);
        POST_COLLECTION_REMOVE = create("post-collection-remove", PostCollectionRemoveEventListener.class);
        POST_COLLECTION_UPDATE = create("post-collection-update", PostCollectionUpdateEventListener.class);
        STANDARD_TYPE_BY_NAME_MAP = AccessController.doPrivileged(() -> {
            final HashMap<String, Object> typeByNameMap = new HashMap<String, Object>();
            EventType.class.getDeclaredFields();
            final Field[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final Field field = array[i];
                if (EventType.class.isAssignableFrom(field.getType())) {
                    try {
                        final Object typeField = field.get(null);
                        typeByNameMap.put(((EventType)typeField).eventName(), typeField);
                    }
                    catch (final Exception t) {
                        throw new HibernateException("Unable to initialize EventType map", t);
                    }
                }
            }
            return Collections.unmodifiableMap((Map<?, ?>)typeByNameMap);
        });
    }
}
