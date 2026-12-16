// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import net.diecode.killermoney.Utils;
import java.util.UUID;
import java.util.HashMap;

public class CExpProperties
{
    private final int minAmount;
    private final int maxAmount;
    private final double chance;
    private final String permission;
    private final int limit;
    private final boolean enabled;
    private final HashMap<UUID, Integer> limitCounter;
    
    public CExpProperties(final int minAmount, final int maxAmount, final double chance, final String permission, final int limit, final boolean enabled) {
        this.limitCounter = new HashMap<UUID, Integer>();
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.chance = chance;
        this.permission = permission;
        this.limit = limit;
        this.enabled = enabled;
    }
    
    public int getMinAmount() {
        return this.minAmount;
    }
    
    public int getMaxAmount() {
        return this.maxAmount;
    }
    
    public double getChance() {
        return this.chance;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public int getLimit() {
        return this.limit;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public boolean chanceGen() {
        return Utils.chanceGenerator(this.chance);
    }
    
    public HashMap<UUID, Integer> getLimitCounter() {
        return this.limitCounter;
    }
    
    public boolean isReachedLimit(final UUID uuid) {
        if (this.limit < 1) {
            return false;
        }
        if (this.limitCounter.containsKey(uuid)) {
            final int current = this.limitCounter.get(uuid);
            return current >= this.limit;
        }
        return false;
    }
    
    public void increaseLimitCounter(final UUID uuid, final int counter) {
        if (this.limit == 0) {
            return;
        }
        if (this.limitCounter.containsKey(uuid)) {
            final int current = this.limitCounter.get(uuid);
            this.limitCounter.put(uuid, current + counter);
        }
        else {
            this.limitCounter.put(uuid, counter);
        }
    }
    
    public int getCurrentLimitValue(final UUID uuid) {
        if (this.limitCounter.containsKey(uuid)) {
            return this.limitCounter.get(uuid);
        }
        return 0;
    }
}
