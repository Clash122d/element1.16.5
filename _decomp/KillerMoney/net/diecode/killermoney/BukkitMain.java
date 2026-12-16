// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney;

import java.util.UUID;
import java.util.Iterator;
import net.diecode.killermoney.objects.KMPlayer;
import org.bukkit.entity.Player;
import net.diecode.killermoney.managers.KMPlayerManager;
import net.diecode.killermoney.functions.MultiplierHandler;
import net.diecode.killermoney.functions.LimitHandler;
import net.diecode.killermoney.functions.AntiFarmingHandler;
import net.diecode.killermoney.functions.CashTransferHandler;
import net.diecode.killermoney.functions.MessageHandler;
import net.diecode.killermoney.functions.CExpHandler;
import net.diecode.killermoney.functions.CCommandHandler;
import net.diecode.killermoney.functions.CItemHandler;
import net.diecode.killermoney.functions.MoneyHandler;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import net.diecode.killermoney.managers.EntityManager;
import org.bukkit.command.CommandExecutor;
import net.diecode.killermoney.commands.KMAdminCommand;
import net.diecode.killermoney.configs.DefaultConfig;
import net.diecode.killermoney.managers.ConfigManager;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import com.garbagemule.MobArena.MobArenaHandler;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.java.JavaPlugin;

public class BukkitMain extends JavaPlugin
{
    private static BukkitMain instance;
    private static Economy economy;
    private static MobArenaHandler mobArenaHandler;
    
    private boolean initEconomy() {
        final RegisteredServiceProvider<Economy> economyProvider = (RegisteredServiceProvider<Economy>)Bukkit.getServicesManager().getRegistration((Class)Economy.class);
        if (economyProvider != null) {
            BukkitMain.economy = (Economy)economyProvider.getProvider();
        }
        return BukkitMain.economy != null;
    }
    
    private void hookMobArena() {
        if (Bukkit.getPluginManager().getPlugin("MobArena") != null) {
            BukkitMain.mobArenaHandler = new MobArenaHandler();
            Logger.info("MobArena hooked");
        }
        else {
            Logger.info("MobArena not found");
        }
    }
    
    public void onEnable() {
        BukkitMain.instance = this;
        ConfigManager.init();
        if (!this.initEconomy()) {
            Logger.warning("Vault or economy plugin not found! Money reward disabled.");
        }
        if (DefaultConfig.isHookMobArena()) {
            this.hookMobArena();
        }
        this.getCommand("kmadmin").setExecutor((CommandExecutor)new KMAdminCommand());
        Bukkit.getPluginManager().registerEvents((Listener)new EntityManager(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new MoneyHandler(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new CItemHandler(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new CCommandHandler(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new CExpHandler(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new MessageHandler(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new CashTransferHandler(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new AntiFarmingHandler(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new LimitHandler(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new MultiplierHandler(), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new KMPlayerManager(), (Plugin)this);
        for (final Player p : Bukkit.getOnlinePlayers()) {
            final UUID pUUID = p.getUniqueId();
            if (!KMPlayerManager.getKMPlayers().containsKey(pUUID)) {
                KMPlayerManager.getKMPlayers().put(pUUID, new KMPlayer(p));
            }
        }
    }
    
    public void onDisable() {
        BukkitMain.instance = null;
    }
    
    public static BukkitMain getInstance() {
        return BukkitMain.instance;
    }
    
    public static Economy getEconomy() {
        return BukkitMain.economy;
    }
    
    public static MobArenaHandler getMobArenaHandler() {
        return BukkitMain.mobArenaHandler;
    }
}
