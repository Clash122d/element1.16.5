// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;
import java.util.Map;

public class CooldownStorage
{
    private final Map<UUID, Long> cooldown;
    
    public CooldownStorage() {
        this.cooldown = new ConcurrentHashMap<UUID, Long>();
    }
    
    public boolean hasCooldown(final UUID uuid) {
        final Long expire = this.cooldown.get(uuid);
        return expire != null && expire > System.currentTimeMillis();
    }
    
    public int getCooldownSeconds(final UUID uuid) {
        return (int)TimeUnit.MILLISECONDS.toSeconds(this.cooldown.get(uuid) - System.currentTimeMillis());
    }
    
    public void setCooldown(final UUID uuid, final int cooldownTime, final TimeUnit timeunit) {
        this.cooldown.put(uuid, System.currentTimeMillis() + timeunit.toMillis(cooldownTime));
    }
    
    public void cleanup() {
        final long current = System.currentTimeMillis();
        this.cooldown.values().removeIf(expire -> expire <= current);
    }
}
