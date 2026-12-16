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
import java.util.function.Function;
import com.google.common.cache.LoadingCache;

class ComposedCooldownMapImpl<I, O> implements ComposedCooldownMap<I, O>
{
    private final Cooldown base;
    private final LoadingCache<O, Cooldown> cache;
    private final Function<I, O> composeFunction;
    
    ComposedCooldownMapImpl(final Cooldown base, final Function<I, O> composeFunction) {
        this.base = base;
        this.composeFunction = composeFunction;
        this.cache = (LoadingCache<O, Cooldown>)CacheBuilder.newBuilder().expireAfterAccess(base.getTimeout() + 10000L, TimeUnit.MILLISECONDS).build((CacheLoader)new CacheLoader<O, Cooldown>() {
            public Cooldown load(@Nonnull final O key) {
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
    public Cooldown get(@Nonnull final I key) {
        Objects.requireNonNull(key, "key");
        return (Cooldown)this.cache.getUnchecked((Object)this.composeFunction.apply(key));
    }
    
    @Override
    public void put(@Nonnull final O key, @Nonnull final Cooldown cooldown) {
        Objects.requireNonNull(key, "key");
        Preconditions.checkArgument(cooldown.getTimeout() == this.base.getTimeout(), (Object)"different timeout");
        this.cache.put((Object)key, (Object)cooldown);
    }
    
    @Nonnull
    @Override
    public Map<O, Cooldown> getAll() {
        return this.cache.asMap();
    }
}
