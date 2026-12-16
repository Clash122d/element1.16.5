// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;

final class SafeCacheProvider implements TypePool.CacheProvider
{
    private final ThreadLocal<Map<String, TypePool.Resolution>> delegate;
    
    SafeCacheProvider() {
        this.delegate = ThreadLocal.withInitial(() -> new HashMap());
    }
    
    @Override
    public TypePool.Resolution find(final String name) {
        return (TypePool.Resolution)this.delegate.get().get(name);
    }
    
    @Override
    public TypePool.Resolution register(final String name, final TypePool.Resolution resolution) {
        final TypePool.Resolution cached = this.delegate.get().putIfAbsent(name, resolution);
        return (cached == null) ? resolution : cached;
    }
    
    @Override
    public void clear() {
        this.delegate.get().clear();
        this.delegate.remove();
    }
    
    public TypePool.Resolution remove(final String name) {
        return (TypePool.Resolution)this.delegate.get().remove(name);
    }
}
