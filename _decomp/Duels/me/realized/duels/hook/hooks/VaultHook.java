// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import lombok.Generated;
import java.util.Arrays;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;
import me.realized.duels.util.Log;
import org.bukkit.Bukkit;
import net.milkbowl.vault.economy.Economy;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class VaultHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "Vault";
    private Economy economy;
    
    public VaultHook(final DuelsPlugin plugin) {
        super(plugin, "Vault");
        final RegisteredServiceProvider<Economy> provider = (RegisteredServiceProvider<Economy>)Bukkit.getServicesManager().getRegistration((Class)Economy.class);
        if (provider == null) {
            Log.warn("Found no available economy plugin that supports Vault. Money betting will not be available.");
            return;
        }
        this.economy = (Economy)provider.getProvider();
        Log.info("Using Economy Provider: " + this.economy.getClass().getName());
    }
    
    public boolean has(final int amount, final Player... players) {
        if (this.economy == null) {
            return false;
        }
        for (final Player player : players) {
            if (!this.economy.has((OfflinePlayer)player, (double)amount)) {
                return false;
            }
        }
        return true;
    }
    
    public void add(final int amount, final Player... players) {
        if (this.economy != null) {
            Arrays.stream(players).forEach(player -> this.economy.depositPlayer((OfflinePlayer)player, (double)amount));
        }
    }
    
    public void remove(final int amount, final Player... players) {
        if (this.economy != null) {
            Arrays.stream(players).forEach(player -> this.economy.withdrawPlayer((OfflinePlayer)player, (double)amount));
        }
    }
    
    @Generated
    public Economy getEconomy() {
        return this.economy;
    }
}
