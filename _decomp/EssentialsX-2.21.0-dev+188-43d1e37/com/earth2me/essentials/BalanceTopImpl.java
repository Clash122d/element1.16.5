// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Collections;
import java.util.Map;
import java.util.Iterator;
import java.util.List;
import java.util.LinkedList;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;
import java.util.concurrent.CompletableFuture;
import java.math.BigDecimal;
import java.util.UUID;
import java.util.LinkedHashMap;
import net.ess3.api.IEssentials;
import net.essentialsx.api.v2.services.BalanceTop;

public class BalanceTopImpl implements BalanceTop
{
    private final IEssentials ess;
    private LinkedHashMap<UUID, Entry> topCache;
    private BigDecimal balanceTopTotal;
    private long cacheAge;
    private CompletableFuture<Void> cacheLock;
    
    public BalanceTopImpl(final IEssentials ess) {
        this.topCache = new LinkedHashMap<UUID, Entry>();
        this.balanceTopTotal = BigDecimal.ZERO;
        this.cacheAge = 0L;
        this.ess = ess;
        ess.getServer().getServicesManager().register((Class)BalanceTop.class, (Object)this, (Plugin)ess, ServicePriority.Normal);
    }
    
    private void calculateBalanceTopMap() {
        final List<Entry> entries = new LinkedList<Entry>();
        BigDecimal newTotal = BigDecimal.ZERO;
        for (final UUID u : this.ess.getUsers().getAllUserUUIDs()) {
            final User user = this.ess.getUsers().loadUncachedUser(u);
            if (user != null) {
                if (!this.ess.getSettings().isNpcsInBalanceRanking() && user.isNPC()) {
                    continue;
                }
                if (user.isBaltopExempt()) {
                    continue;
                }
                final BigDecimal userMoney = user.getMoney();
                user.updateMoneyCache(userMoney);
                newTotal = newTotal.add(userMoney);
                String name;
                if (user.getBase() instanceof OfflinePlayerStub) {
                    name = user.getLastAccountName();
                }
                else if (user.isHidden()) {
                    name = user.getName();
                }
                else {
                    name = user.getDisplayName();
                }
                entries.add(new Entry(user.getUUID(), name, userMoney));
            }
        }
        final LinkedHashMap<UUID, Entry> sortedMap = new LinkedHashMap<UUID, Entry>();
        entries.sort((entry1, entry2) -> entry2.getBalance().compareTo(entry1.getBalance()));
        for (final Entry entry : entries) {
            sortedMap.put(entry.getUuid(), entry);
        }
        this.topCache = sortedMap;
        this.balanceTopTotal = newTotal;
        this.cacheAge = System.currentTimeMillis();
        this.cacheLock.complete(null);
        this.cacheLock = null;
    }
    
    @Override
    public CompletableFuture<Void> calculateBalanceTopMapAsync() {
        if (this.cacheLock != null) {
            return this.cacheLock;
        }
        this.cacheLock = new CompletableFuture<Void>();
        this.ess.runTaskAsynchronously(this::calculateBalanceTopMap);
        return this.cacheLock;
    }
    
    @Override
    public Map<UUID, Entry> getBalanceTopCache() {
        return Collections.unmodifiableMap((Map<? extends UUID, ? extends Entry>)this.topCache);
    }
    
    @Override
    public long getCacheAge() {
        return this.cacheAge;
    }
    
    @Override
    public BigDecimal getBalanceTopTotal() {
        return this.balanceTopTotal;
    }
    
    @Override
    public boolean isCacheLocked() {
        return this.cacheLock != null;
    }
}
