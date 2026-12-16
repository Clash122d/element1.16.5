// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import org.bukkit.entity.Player;
import net.diecode.killermoney.enums.KMPermission;
import org.bukkit.Bukkit;
import net.diecode.killermoney.Utils;
import java.math.BigDecimal;
import java.util.UUID;
import java.util.HashMap;
import net.diecode.killermoney.enums.DivisionMethod;

public class CashTransferProperties
{
    private final double percent;
    private final int maxAmount;
    private final double chance;
    private final String permission;
    private final int limit;
    private final DivisionMethod divisionMethod;
    private final boolean enabled;
    private final HashMap<UUID, BigDecimal> limitCounter;
    
    public CashTransferProperties(final double percent, final int maxAmount, final double chance, final String permission, final int limit, final DivisionMethod divisionMethod, final boolean enabled) {
        this.limitCounter = new HashMap<UUID, BigDecimal>();
        this.percent = percent;
        this.maxAmount = maxAmount;
        this.chance = chance;
        this.permission = permission;
        this.limit = limit;
        this.divisionMethod = divisionMethod;
        this.enabled = enabled;
    }
    
    public double getPercent() {
        return this.percent;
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
    
    public DivisionMethod getDivisionMethod() {
        return this.divisionMethod;
    }
    
    public HashMap<UUID, BigDecimal> getLimitCounter() {
        return this.limitCounter;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public boolean chanceGen() {
        return Utils.chanceGenerator(this.chance);
    }
    
    public boolean isReachedLimit(final UUID uuid) {
        if (this.limit < 1) {
            return false;
        }
        final Player player = Bukkit.getPlayer(uuid);
        if (player.hasPermission(KMPermission.BYPASS_MONEY_LIMIT.get())) {
            return false;
        }
        if (this.limitCounter.containsKey(uuid)) {
            final BigDecimal current = this.limitCounter.get(uuid);
            return current.doubleValue() >= this.limit;
        }
        return false;
    }
    
    public void increaseLimitCounter(final UUID uuid, final BigDecimal money) {
        if (this.limit == 0) {
            return;
        }
        if (this.limitCounter.containsKey(uuid)) {
            final BigDecimal incremented = this.limitCounter.get(uuid).add(money);
            this.limitCounter.put(uuid, incremented);
        }
        else {
            this.limitCounter.put(uuid, money);
        }
    }
    
    public BigDecimal getCurrentLimitValue(final UUID uuid) {
        if (this.limitCounter.containsKey(uuid)) {
            return this.limitCounter.get(uuid);
        }
        return BigDecimal.ZERO;
    }
}
