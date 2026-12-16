// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import lombok.Generated;
import java.math.RoundingMode;
import net.diecode.killermoney.configs.DefaultConfig;
import net.diecode.killermoney.functions.MultiplierHandler;
import org.bukkit.entity.Player;
import net.diecode.killermoney.enums.KMPermission;
import org.bukkit.Bukkit;
import net.diecode.killermoney.Utils;
import java.math.BigDecimal;
import java.util.UUID;
import java.util.HashMap;
import net.diecode.killermoney.enums.DivisionMethod;
import org.bukkit.entity.EntityType;

public class MoneyProperties
{
    private final EntityType entityType;
    private final double chance;
    private final double minMoney;
    private final double maxMoney;
    private final double minSpawnerMoney;
    private final double maxSpawnerMoney;
    private final String permission;
    private final int limit;
    private final DivisionMethod divisionMethod;
    private final boolean enabled;
    private final HashMap<UUID, BigDecimal> limitCounter;
    
    public MoneyProperties(final EntityType entityType, final double chance, final double minMoney, final double maxMoney, final double minSpawnerMoney, final double maxSpawnerMoney, final String permission, final int limit, final DivisionMethod divisionMethod, final boolean enabled) {
        this.limitCounter = new HashMap<UUID, BigDecimal>();
        this.entityType = entityType;
        this.chance = chance;
        this.minMoney = minMoney;
        this.maxMoney = maxMoney;
        this.minSpawnerMoney = minSpawnerMoney;
        this.maxSpawnerMoney = maxSpawnerMoney;
        this.permission = permission;
        this.limit = limit;
        this.divisionMethod = divisionMethod;
        this.enabled = enabled;
    }
    
    public EntityType getEntityType() {
        return this.entityType;
    }
    
    public double getChance() {
        return this.chance;
    }
    
    public double getMinMoney() {
        return this.minMoney;
    }
    
    public double getMaxMoney() {
        return this.maxMoney;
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
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public HashMap<UUID, BigDecimal> getLimitCounter() {
        return this.limitCounter;
    }
    
    public boolean chanceGen() {
        return Utils.chanceGenerator(this.chance);
    }
    
    public boolean isReachedLimit(final UUID uuid) {
        if (this.limit < 1) {
            return false;
        }
        final Player player = Bukkit.getPlayer(uuid);
        if (player != null && player.hasPermission(KMPermission.BYPASS_MONEY_LIMIT.get())) {
            return false;
        }
        final BigDecimal limit = this.getLimit(player);
        if (this.limitCounter.containsKey(uuid)) {
            final BigDecimal current = this.limitCounter.get(uuid);
            return current.compareTo(limit) >= 0;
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
    
    public BigDecimal getLimit(final Player player) {
        if (player == null) {
            return new BigDecimal(this.limit);
        }
        return new BigDecimal(this.limit * MultiplierHandler.getPermBasedMoneyLimitMultiplier(player)).setScale(DefaultConfig.getDecimalPlaces(), RoundingMode.HALF_EVEN);
    }
    
    @Generated
    public double getMinSpawnerMoney() {
        return this.minSpawnerMoney;
    }
    
    @Generated
    public double getMaxSpawnerMoney() {
        return this.maxSpawnerMoney;
    }
}
