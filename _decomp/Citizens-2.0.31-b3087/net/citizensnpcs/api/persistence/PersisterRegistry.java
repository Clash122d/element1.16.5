// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.persistence;

import java.util.Iterator;
import com.google.common.collect.Iterables;
import net.citizensnpcs.api.util.DataKey;
import com.google.common.collect.Maps;
import java.lang.ref.WeakReference;
import java.util.Map;

public class PersisterRegistry<T> implements Persister<T>
{
    private final Map<String, WeakReference<Class<? extends T>>> registry;
    
    PersisterRegistry() {
        this.registry = Maps.newHashMap();
    }
    
    @Override
    public T create(final DataKey root) {
        final String type = root.getString("type");
        final WeakReference<Class<? extends T>> clazz = this.registry.get(type);
        if (clazz == null) {
            throw new IllegalStateException("missing registration for type " + type);
        }
        return PersistenceLoader.load((Class<? extends T>)clazz.get(), root);
    }
    
    public void register(final String type, final Class<? extends T> clazz) {
        this.registry.put(type, new WeakReference<Class<? extends T>>(clazz));
    }
    
    public Iterable<Class<? extends T>> registeredTypes() {
        return Iterables.transform((Iterable)this.registry.values(), ref -> (Class)ref.get());
    }
    
    @Override
    public void save(final T instance, final DataKey root) {
        PersistenceLoader.save(instance, root);
        final Class<?> clazz = instance.getClass();
        for (final Map.Entry<String, WeakReference<Class<? extends T>>> entry : this.registry.entrySet()) {
            if (clazz == entry.getValue().get()) {
                root.setString("type", entry.getKey());
                return;
            }
        }
        throw new IllegalStateException("missing registration for instance " + instance);
    }
}
