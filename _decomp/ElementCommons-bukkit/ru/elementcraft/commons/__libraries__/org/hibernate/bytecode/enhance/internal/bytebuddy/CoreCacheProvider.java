// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;

class CoreCacheProvider implements TypePool.CacheProvider
{
    private final ConcurrentMap<String, TypePool.Resolution> storage;
    private final CorePrefixFilter acceptedPrefixes;
    
    CoreCacheProvider(final CorePrefixFilter acceptedPrefixes) {
        this.storage = new ConcurrentHashMap<String, TypePool.Resolution>();
        this.acceptedPrefixes = Objects.requireNonNull(acceptedPrefixes);
        this.register(Object.class.getName(), new TypePool.Resolution.Simple(TypeDescription.ForLoadedType.of(Object.class)));
    }
    
    @Override
    public TypePool.Resolution find(final String name) {
        return this.storage.get(name);
    }
    
    @Override
    public TypePool.Resolution register(final String name, final TypePool.Resolution resolution) {
        if (this.acceptedPrefixes.isCoreClassName(name)) {
            final TypePool.Resolution cached = this.storage.putIfAbsent(name, resolution);
            return (cached == null) ? resolution : cached;
        }
        return resolution;
    }
    
    @Override
    public void clear() {
        this.storage.clear();
    }
}
