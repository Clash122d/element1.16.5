// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.MapBackedClassValue;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ReadOnlyMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;

final class CallbackRegistryImpl implements CallbackRegistry
{
    private final ReadOnlyMap<Class, Callback[]> preCreates;
    private final ReadOnlyMap<Class, Callback[]> postCreates;
    private final ReadOnlyMap<Class, Callback[]> preRemoves;
    private final ReadOnlyMap<Class, Callback[]> postRemoves;
    private final ReadOnlyMap<Class, Callback[]> preUpdates;
    private final ReadOnlyMap<Class, Callback[]> postUpdates;
    private final ReadOnlyMap<Class, Callback[]> postLoads;
    
    public CallbackRegistryImpl(final Map<Class<?>, Callback[]> preCreates, final Map<Class<?>, Callback[]> postCreates, final Map<Class<?>, Callback[]> preRemoves, final Map<Class<?>, Callback[]> postRemoves, final Map<Class<?>, Callback[]> preUpdates, final Map<Class<?>, Callback[]> postUpdates, final Map<Class<?>, Callback[]> postLoads) {
        this.preCreates = createBackingMap(preCreates);
        this.postCreates = createBackingMap(postCreates);
        this.preRemoves = createBackingMap(preRemoves);
        this.postRemoves = createBackingMap(postRemoves);
        this.preUpdates = createBackingMap(preUpdates);
        this.postUpdates = createBackingMap(postUpdates);
        this.postLoads = createBackingMap(postLoads);
    }
    
    private static ReadOnlyMap<Class, Callback[]> createBackingMap(final Map<Class<?>, Callback[]> src) {
        if (src == null || src.isEmpty()) {
            return ReadOnlyMap.EMPTY;
        }
        return new MapBackedClassValue<Callback[]>(src);
    }
    
    @Override
    public boolean hasRegisteredCallbacks(final Class<?> entityClass, final CallbackType callbackType) {
        final ReadOnlyMap<Class, Callback[]> map = this.determineAppropriateCallbackMap(callbackType);
        return this.notEmpty(map.get(entityClass));
    }
    
    @Override
    public void preCreate(final Object bean) {
        this.callback(this.preCreates.get(bean.getClass()), bean);
    }
    
    private boolean notEmpty(final Callback[] callbacks) {
        return callbacks != null && callbacks.length > 0;
    }
    
    @Override
    public void postCreate(final Object bean) {
        this.callback(this.postCreates.get(bean.getClass()), bean);
    }
    
    @Override
    public boolean preUpdate(final Object bean) {
        return this.callback(this.preUpdates.get(bean.getClass()), bean);
    }
    
    @Override
    public void postUpdate(final Object bean) {
        this.callback(this.postUpdates.get(bean.getClass()), bean);
    }
    
    @Override
    public void preRemove(final Object bean) {
        this.callback(this.preRemoves.get(bean.getClass()), bean);
    }
    
    @Override
    public void postRemove(final Object bean) {
        this.callback(this.postRemoves.get(bean.getClass()), bean);
    }
    
    @Override
    public boolean postLoad(final Object bean) {
        return this.callback(this.postLoads.get(bean.getClass()), bean);
    }
    
    @Override
    public void release() {
        this.preCreates.dispose();
        this.postCreates.dispose();
        this.preRemoves.dispose();
        this.postRemoves.dispose();
        this.preUpdates.dispose();
        this.postUpdates.dispose();
        this.postLoads.dispose();
    }
    
    private boolean callback(final Callback[] callbacks, final Object bean) {
        if (callbacks != null && callbacks.length != 0) {
            for (final Callback callback : callbacks) {
                callback.performCallback(bean);
            }
            return true;
        }
        return false;
    }
    
    private ReadOnlyMap<Class, Callback[]> determineAppropriateCallbackMap(final CallbackType callbackType) {
        if (callbackType == CallbackType.PRE_PERSIST) {
            return this.preCreates;
        }
        if (callbackType == CallbackType.POST_PERSIST) {
            return this.postCreates;
        }
        if (callbackType == CallbackType.PRE_REMOVE) {
            return this.preRemoves;
        }
        if (callbackType == CallbackType.POST_REMOVE) {
            return this.postRemoves;
        }
        if (callbackType == CallbackType.PRE_UPDATE) {
            return this.preUpdates;
        }
        if (callbackType == CallbackType.POST_UPDATE) {
            return this.postUpdates;
        }
        if (callbackType == CallbackType.POST_LOAD) {
            return this.postLoads;
        }
        throw new PersistenceException("Unrecognized JPA callback type [" + callbackType);
    }
    
    public static class Builder
    {
        private final Map<Class<?>, Callback[]> preCreates;
        private final Map<Class<?>, Callback[]> postCreates;
        private final Map<Class<?>, Callback[]> preRemoves;
        private final Map<Class<?>, Callback[]> postRemoves;
        private final Map<Class<?>, Callback[]> preUpdates;
        private final Map<Class<?>, Callback[]> postUpdates;
        private final Map<Class<?>, Callback[]> postLoads;
        
        public Builder() {
            this.preCreates = new HashMap<Class<?>, Callback[]>();
            this.postCreates = new HashMap<Class<?>, Callback[]>();
            this.preRemoves = new HashMap<Class<?>, Callback[]>();
            this.postRemoves = new HashMap<Class<?>, Callback[]>();
            this.preUpdates = new HashMap<Class<?>, Callback[]>();
            this.postUpdates = new HashMap<Class<?>, Callback[]>();
            this.postLoads = new HashMap<Class<?>, Callback[]>();
        }
        
        public void registerCallbacks(final Class<?> entityClass, final Callback[] callbacks) {
            if (callbacks == null || callbacks.length == 0) {
                return;
            }
            for (final Callback callback : callbacks) {
                final Map<Class<?>, Callback[]> map = this.determineAppropriateCallbackMap(callback.getCallbackType());
                Callback[] entityCallbacks = map.get(entityClass);
                if (entityCallbacks == null) {
                    entityCallbacks = new Callback[0];
                }
                entityCallbacks = ArrayHelper.join(entityCallbacks, callback);
                map.put(entityClass, entityCallbacks);
            }
        }
        
        private Map<Class<?>, Callback[]> determineAppropriateCallbackMap(final CallbackType callbackType) {
            if (callbackType == CallbackType.PRE_PERSIST) {
                return this.preCreates;
            }
            if (callbackType == CallbackType.POST_PERSIST) {
                return this.postCreates;
            }
            if (callbackType == CallbackType.PRE_REMOVE) {
                return this.preRemoves;
            }
            if (callbackType == CallbackType.POST_REMOVE) {
                return this.postRemoves;
            }
            if (callbackType == CallbackType.PRE_UPDATE) {
                return this.preUpdates;
            }
            if (callbackType == CallbackType.POST_UPDATE) {
                return this.postUpdates;
            }
            if (callbackType == CallbackType.POST_LOAD) {
                return this.postLoads;
            }
            throw new PersistenceException("Unrecognized JPA callback type [" + callbackType);
        }
        
        protected CallbackRegistryImpl build() {
            return new CallbackRegistryImpl(this.preCreates, this.postCreates, this.preRemoves, this.postRemoves, this.preUpdates, this.postUpdates, this.postLoads);
        }
    }
}
