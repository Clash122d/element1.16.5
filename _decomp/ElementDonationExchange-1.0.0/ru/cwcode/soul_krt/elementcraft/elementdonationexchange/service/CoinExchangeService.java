// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service;

import ru.cwcode.tkach.minedi.annotation.EventListener;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;
import java.util.concurrent.CompletableFuture;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.Bukkit;
import java.util.HashMap;
import java.util.Map;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.sql.CoinExchangeSqlService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.ElementDonationExchange;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class CoinExchangeService
{
    private ElementDonationExchange elementDonationExchange;
    private CoinExchangeSqlService coinExchangeSqlService;
    private final Map<String, Integer> coinsCache;
    
    private CoinExchangeService() {
        this.coinsCache = new HashMap<String, Integer>();
    }
    
    private void updateCache() {
        final Map<String, Integer> newCoinsCache = this.coinExchangeSqlService.getCoins(Bukkit.getOnlinePlayers());
        this.coinsCache.clear();
        this.coinsCache.putAll(newCoinsCache);
        Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)this.elementDonationExchange, this::updateCache, 20L);
    }
    
    public void onQuit(final Player player) {
        this.coinsCache.remove(player.getName());
    }
    
    public int getCachedCoins(final String player) {
        return this.coinsCache.getOrDefault(player, 0);
    }
    
    public int getCachedCoins(final Player player) {
        return this.getCachedCoins(player.getName());
    }
    
    public CompletableFuture<Integer> getCoins(final String player) {
        return CompletableFuture.supplyAsync(() -> this.coinExchangeSqlService.getCoins(player));
    }
    
    public CompletableFuture<Integer> getCoins(final Player player) {
        return this.getCoins(player.getName());
    }
    
    public CompletableFuture<Boolean> giveCoins(final String player, final int amount) {
        return CompletableFuture.supplyAsync(() -> this.coinExchangeSqlService.giveCoins(player, amount));
    }
    
    public CompletableFuture<Boolean> giveCoins(final Player player, final int amount) {
        return this.giveCoins(player.getName(), amount);
    }
    
    public CompletableFuture<Boolean> takeCoins(final String player, final int amount) {
        return CompletableFuture.supplyAsync(() -> this.coinExchangeSqlService.takeCoins(player, amount));
    }
    
    public CompletableFuture<Boolean> takeCoins(final Player player, final int amount) {
        return this.takeCoins(player.getName(), amount);
    }
    
    @EventListener
    void onConstructed(final BeanConstructedEvent event) {
        if (!this.coinExchangeSqlService.isConnected()) {
            return;
        }
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.elementDonationExchange, this::updateCache);
    }
}
