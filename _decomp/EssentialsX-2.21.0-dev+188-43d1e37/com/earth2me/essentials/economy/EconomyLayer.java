// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.economy;

import java.math.BigDecimal;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.Plugin;

public interface EconomyLayer
{
    String getName();
    
    String getBackendName();
    
    void enable(final Plugin plugin);
    
    boolean onServerLoad();
    
    void disable();
    
    String getPluginName();
    
    String getPluginVersion();
    
    boolean hasAccount(final OfflinePlayer player);
    
    boolean createPlayerAccount(final OfflinePlayer player);
    
    BigDecimal getBalance(final OfflinePlayer player);
    
    boolean deposit(final OfflinePlayer player, final BigDecimal amount);
    
    boolean withdraw(final OfflinePlayer player, final BigDecimal amount);
    
    default boolean set(final OfflinePlayer player, final BigDecimal amount) {
        return this.withdraw(player, this.getBalance(player)) && (amount.equals(BigDecimal.ZERO) || this.deposit(player, amount));
    }
}
