// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener.debounce.legacy;

import javax.annotation.Nullable;
import com.sk89q.worldguard.bukkit.util.Events;
import org.bukkit.event.Event;
import org.bukkit.event.Cancellable;
import com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;

public class AbstractEventDebounce<K>
{
    private final LoadingCache<K, Entry> cache;
    
    AbstractEventDebounce(final int debounceTime) {
        this.cache = (LoadingCache<K, Entry>)CacheBuilder.newBuilder().maximumSize(1000L).expireAfterWrite((long)debounceTime, TimeUnit.MILLISECONDS).concurrencyLevel(2).build((CacheLoader)new CacheLoader<K, Entry>() {
            public Entry load(final K key) throws Exception {
                return new Entry();
            }
        });
    }
    
    protected <T extends Event & Cancellable> void debounce(final K key, final Cancellable originalEvent, final T firedEvent) {
        final Entry entry = (Entry)this.cache.getUnchecked((Object)key);
        if (entry.cancelled != null) {
            if (entry.cancelled) {
                originalEvent.setCancelled(true);
            }
        }
        else {
            final boolean cancelled = Events.fireAndTestCancel(firedEvent);
            if (cancelled) {
                originalEvent.setCancelled(true);
            }
            entry.cancelled = cancelled;
        }
    }
    
    @Nullable
    protected <T extends Event & Cancellable> Entry getEntry(final K key, final Cancellable originalEvent) {
        final Entry entry = (Entry)this.cache.getUnchecked((Object)key);
        if (entry.cancelled != null) {
            if (entry.cancelled) {
                originalEvent.setCancelled(true);
            }
            return null;
        }
        return entry;
    }
    
    public static class Entry
    {
        private Boolean cancelled;
        
        public void setCancelled(final boolean cancelled) {
            this.cancelled = cancelled;
        }
    }
}
