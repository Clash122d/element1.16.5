// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore;

import java.util.ArrayList;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.plugin.RegisteredServiceProvider;
import fr.k0bus.creativemanager_libs.k0buscore.updater.UpdateChecker;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import java.util.UUID;
import java.util.List;
import net.milkbowl.vault.chat.Chat;
import net.milkbowl.vault.permission.Permission;
import net.milkbowl.vault.economy.Economy;
import fr.k0bus.creativemanager_libs.k0buscore.menu.MenuListener;
import org.bukkit.plugin.java.JavaPlugin;

public class K0busCore extends JavaPlugin
{
    private static K0busCore instance;
    private static MenuListener menuListener;
    private static Logger logger;
    private static Economy econ;
    private static Permission perms;
    private static Chat chat;
    private static final List<UUID> antiSpam;
    public static int antiSpamTick;
    
    public void onEnable() {
        K0busCore.instance = this;
        K0busCore.menuListener = new MenuListener();
        K0busCore.logger = new Logger(this, false);
        registerEvent((Listener)K0busCore.menuListener);
        if (this.getDescription().getSoftDepend().contains("Vault") || this.getDescription().getDepend().contains("Vault")) {
            if (this.getServer().getPluginManager().isPluginEnabled("Vault")) {
                if (this.setupEconomy()) {
                    this.getLogger().info("Vault Economy loaded successfully !");
                }
                if (this.setupChat()) {
                    this.getLogger().info("Vault Chat loaded successfully !");
                }
                if (this.setupPermissions()) {
                    this.getLogger().info("Vault Permission loaded successfully !");
                }
            }
            else {
                this.getLogger().info("Vault is not enabled on this server !");
            }
        }
    }
    
    public static void setMenuListener(final JavaPlugin plugin) {
        K0busCore.menuListener = new MenuListener();
        plugin.getServer().getPluginManager().registerEvents((Listener)K0busCore.menuListener, (Plugin)plugin);
    }
    
    protected void checkUpdate(final int id) {
        final UpdateChecker updateChecker = new UpdateChecker(this, id);
        if (updateChecker.isUpToDate()) {
            K0busCore.logger.log("&2" + this.getDescription().getName() + " &av" + this.getDescription().getVersion());
        }
        else {
            K0busCore.logger.log("&2" + this.getDescription().getName() + " &cv" + this.getDescription().getVersion() + " (Update " + updateChecker.getVersion() + " available on SpigotMC)");
        }
    }
    
    public static void registerEvent(final Listener listener) {
        getInstance().getServer().getPluginManager().registerEvents(listener, (Plugin)getInstance());
    }
    
    public void onDisable() {
    }
    
    private boolean setupEconomy() {
        if (this.getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        final RegisteredServiceProvider<Economy> rsp = (RegisteredServiceProvider<Economy>)this.getServer().getServicesManager().getRegistration((Class)Economy.class);
        if (rsp != null) {
            K0busCore.econ = (Economy)rsp.getProvider();
        }
        return K0busCore.econ != null;
    }
    
    private boolean setupChat() {
        final RegisteredServiceProvider<Chat> rsp = (RegisteredServiceProvider<Chat>)this.getServer().getServicesManager().getRegistration((Class)Chat.class);
        if (rsp != null) {
            K0busCore.chat = (Chat)rsp.getProvider();
        }
        return K0busCore.chat != null;
    }
    
    private boolean setupPermissions() {
        final RegisteredServiceProvider<Permission> rsp = (RegisteredServiceProvider<Permission>)this.getServer().getServicesManager().getRegistration((Class)Permission.class);
        if (rsp != null) {
            K0busCore.perms = (Permission)rsp.getProvider();
        }
        return K0busCore.perms != null;
    }
    
    public static K0busCore getInstance() {
        return K0busCore.instance;
    }
    
    public static MenuListener getMenuListener() {
        return K0busCore.menuListener;
    }
    
    public static Logger getLog() {
        return K0busCore.logger;
    }
    
    public static Economy getEcon() {
        return K0busCore.econ;
    }
    
    public static Chat getChat() {
        return K0busCore.chat;
    }
    
    public static Permission getPerms() {
        return K0busCore.perms;
    }
    
    public static boolean isVaultEnabled() {
        return getEcon() != null;
    }
    
    public static void sendMessage(final HumanEntity p, final String str) {
        if (K0busCore.antiSpam.contains(p.getUniqueId())) {
            return;
        }
        K0busCore.antiSpam.add(p.getUniqueId());
        p.sendMessage(str);
        Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)getInstance(), () -> K0busCore.antiSpam.remove(p.getUniqueId()), (long)K0busCore.antiSpamTick);
    }
    
    static {
        K0busCore.econ = null;
        K0busCore.perms = null;
        K0busCore.chat = null;
        antiSpam = new ArrayList<UUID>();
        K0busCore.antiSpamTick = 5;
    }
}
