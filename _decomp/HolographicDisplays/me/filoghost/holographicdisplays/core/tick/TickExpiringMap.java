// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tick;

import java.util.function.BiPredicate;
import java.util.Map;

public class TickExpiringMap<K, V extends TickExpiringValue>
{
    private final Map<K, V> map;
    private final long expirationTicks;
    
    public TickExpiringMap(final Map<K, V> map, final long expirationTicks) {
        this.map = map;
        this.expirationTicks = expirationTicks;
    }
    
    public void removeEntries(final BiPredicate<? super K, ? super V> filter) {
        this.map.entrySet().removeIf(entry -> filter.test(entry.getKey(), entry.getValue()));
    }
    
    public void clearUnusedEntries(final long currentTick) {
        this.map.values().removeIf(value -> currentTick - value.getLastUseTick() >= this.expirationTicks);
    }
    
    public V get(final K key) {
        return this.map.get(key);
    }
    
    public void put(final K key, final V value) {
        this.map.put(key, value);
    }
}
