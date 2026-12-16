// 
// Decompiled by Procyon v0.6.0
// 

package wgextender;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import net.milkbowl.vault.chat.Chat;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.event.Listener;

public class VaultIntegration implements Listener
{
    private static final VaultIntegration instance;
    private Permission permissions;
    private Economy economy;
    private Chat chat;
    
    public static VaultIntegration getInstance() {
        return VaultIntegration.instance;
    }
    
    public Permission getPermissions() {
        return this.permissions;
    }
    
    public Economy getEconomy() {
        return this.economy;
    }
    
    public Chat getChat() {
        return this.chat;
    }
    
    public void hook() {
        Bukkit.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)WGExtender.getInstance());
        this.hook0();
    }
    
    protected void hook0() {
        try {
            this.economy = (Economy)Bukkit.getServicesManager().getRegistration((Class)Economy.class).getProvider();
        }
        catch (final Exception e) {
            this.economy = null;
        }
        try {
            this.permissions = (Permission)Bukkit.getServicesManager().getRegistration((Class)Permission.class).getProvider();
            if (!this.permissions.hasGroupSupport()) {
                throw new IllegalStateException();
            }
        }
        catch (final Exception e) {
            this.permissions = null;
        }
        try {
            this.chat = (Chat)Bukkit.getServicesManager().getRegistration((Class)Chat.class).getProvider();
        }
        catch (final Exception e) {
            this.chat = null;
        }
    }
    
    @EventHandler
    public void onPluginEnable(final PluginEnableEvent event) {
        this.hook0();
    }
    
    @EventHandler
    public void onPluginDisable(final PluginDisableEvent event) {
        this.hook0();
    }
    
    static {
        instance = new VaultIntegration();
    }
}
