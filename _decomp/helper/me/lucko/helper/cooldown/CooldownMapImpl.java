// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.cooldown;

import java.util.Map;
import com.google.common.base.Preconditions;
import java.util.Objects;
import javax.annotation.Nonnull;
import com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;

class CooldownMapImpl<T> implements CooldownMap<T>
{
    private final Cooldown base;
    private final LoadingCache<T, Cooldown> cache;
    
    CooldownMapImpl(final Cooldown base) {
        this.base = base;
        this.cache = (LoadingCache<T, Cooldown>)CacheBuilder.newBuilder().expireAfterAccess(base.getTimeout() + 10000L, TimeUnit.MILLISECONDS).build((CacheLoader)new CacheLoader<T, Cooldown>() {
            public Cooldown load(@Nonnull final T key) {
                return base.copy();
            }
        });
    }
    
    @Nonnull
    @Override
    public Cooldown getBase() {
        return this.base;
    }
    
    @Nonnull
    @Override
    public Cooldown get(@Nonnull final T key) {
        Objects.requireNonNull(key, "key");
        return (Cooldown)this.cache.getUnchecked((Object)key);
    }
    
    @Override
    public void put(@Nonnull final T key, @Nonnull final Cooldown cooldown) {
        Objects.requireNonNull(key, "key");
        Preconditions.checkArgument(cooldown.getTimeout() == this.base.getTimeout(), (Object)"different timeout");
        this.cache.put((Object)key, (Object)cooldown);
    }
    
    @Nonnull
    @Override
    public Map<T, Cooldown> getAll() {
        return this.cache.asMap();
    }
}
