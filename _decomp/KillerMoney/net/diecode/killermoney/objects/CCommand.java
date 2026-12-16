// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import net.diecode.killermoney.Utils;
import java.util.UUID;
import java.util.HashMap;

public class CCommand
{
    private final String command;
    private final String permission;
    private final double chance;
    private final int limit;
    private final HashMap<UUID, Integer> limitCounter;
    
    public CCommand(final String command, final String permission, final double chance, final int limit) {
        this.limitCounter = new HashMap<UUID, Integer>();
        this.command = command;
        this.permission = permission;
        this.chance = chance;
        this.limit = limit;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public double getChance() {
        return this.chance;
    }
    
    public int getLimit() {
        return this.limit;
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
    
    public void increaseLimitCounter(final UUID uuid) {
        if (this.limit == 0) {
            return;
        }
        if (this.limitCounter.containsKey(uuid)) {
            final int current = this.limitCounter.get(uuid);
            this.limitCounter.put(uuid, current + 1);
        }
        else {
            this.limitCounter.put(uuid, 1);
        }
    }
    
    public int getCurrentLimitValue(final UUID uuid) {
        if (this.limitCounter.containsKey(uuid)) {
            return this.limitCounter.get(uuid);
        }
        return 0;
    }
}
