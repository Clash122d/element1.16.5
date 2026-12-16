// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.util;

import java.util.Set;
import java.util.Iterator;
import java.util.Random;
import com.google.common.collect.Maps;
import com.google.common.collect.HashBiMap;
import java.util.Map;
import com.google.common.collect.BiMap;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.MinecraftKey;
import java.util.function.Supplier;
import net.minecraft.server.v1_12_R1.RegistryMaterials;

public class CustomEntityRegistry extends RegistryMaterials implements Supplier<RegistryMaterials<MinecraftKey, Class<? extends Entity>>>
{
    private final BiMap<MinecraftKey, Class<? extends Entity>> entities;
    private final BiMap<Class<? extends Entity>, MinecraftKey> entityClasses;
    private final Map<Class<? extends Entity>, Integer> entityIds;
    private final RegistryMaterials<MinecraftKey, Class<? extends Entity>> wrapped;
    
    public CustomEntityRegistry(final RegistryMaterials<MinecraftKey, Class<? extends Entity>> original) {
        this.entities = (BiMap<MinecraftKey, Class<? extends Entity>>)HashBiMap.create();
        this.entityClasses = (BiMap<Class<? extends Entity>, MinecraftKey>)this.entities.inverse();
        this.entityIds = Maps.newHashMap();
        this.wrapped = original;
    }
    
    public void a(final int code, final Object key, final Object v) {
        this.put(code, (MinecraftKey)key, (Class<? extends Entity>)v);
    }
    
    public int a(final Object key) {
        if (this.entityIds.containsKey(key)) {
            return this.entityIds.get(key);
        }
        return this.wrapped.a((Object)key);
    }
    
    public Object a(final Random paramRandom) {
        return this.wrapped.a(paramRandom);
    }
    
    public MinecraftKey b(final Object value) {
        if (this.entityClasses.containsKey(value)) {
            return (MinecraftKey)this.entityClasses.get(value);
        }
        return (MinecraftKey)this.wrapped.b((Object)value);
    }
    
    public boolean d(final Object paramK) {
        return this.wrapped.d((Object)paramK);
    }
    
    public RegistryMaterials<MinecraftKey, Class<? extends Entity>> get() {
        return this.wrapped;
    }
    
    public Class<? extends Entity> get(final Object key) {
        if (this.entities.containsKey(key)) {
            return (Class)this.entities.get(key);
        }
        return (Class)this.wrapped.get((Object)key);
    }
    
    public Object getId(final int paramInt) {
        return this.wrapped.getId(paramInt);
    }
    
    public Iterator<Object> iterator() {
        return this.wrapped.iterator();
    }
    
    public Set<Object> keySet() {
        return this.wrapped.keySet();
    }
    
    public void put(final int entityId, final MinecraftKey key, final Class<? extends Entity> entityClass) {
        this.entities.put((Object)key, (Object)entityClass);
        this.entityIds.put(entityClass, entityId);
    }
}
