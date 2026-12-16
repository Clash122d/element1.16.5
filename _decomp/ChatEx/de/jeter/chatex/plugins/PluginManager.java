// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.plugins;

import de.jeter.chatex.utils.Utils;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.jeter.chatex.EssentialsAFKListener;
import de.jeter.chatex.utils.Config;
import de.jeter.chatex.ChatEx;
import de.jeter.chatex.utils.HookManager;

public class PluginManager implements PermissionsPlugin
{
    private static PermissionsPlugin handler;
    private static PluginManager INSTANCE;
    
    public static PermissionsPlugin getInstance() {
        return PluginManager.INSTANCE;
    }
    
    public static void load() {
        PluginManager.INSTANCE = new PluginManager();
        if (HookManager.checkVault() && Vault.setupChat()) {
            PluginManager.handler = new Vault();
        }
        else {
            PluginManager.handler = new Nothing();
        }
        ChatEx.getInstance().getLogger().info("Successfully hooked into: " + PluginManager.handler.getName());
        if (HookManager.checkPlaceholderAPI()) {
            ChatEx.getInstance().getLogger().info("Hooked into PlaceholderAPI");
        }
        if (Config.AFK_PLACEHOLDER.getBoolean()) {
            if (HookManager.checkEssentials()) {
                ChatEx.getInstance().getLogger().info("Hooked into Essentials");
                ChatEx.getInstance().getServer().getPluginManager().registerEvents((Listener)new EssentialsAFKListener(), (Plugin)ChatEx.getInstance());
            }
            else {
                ChatEx.getInstance().getLogger().warning("Error while enabling AFK placeholder, neither essentials nor purpur were found!");
            }
        }
    }
    
    @Override
    public String getName() {
        return PluginManager.handler.getName();
    }
    
    @Override
    public String getPrefix(final Player p) {
        return PluginManager.handler.getPrefix(p);
    }
    
    @Override
    public String getSuffix(final Player p) {
        return PluginManager.handler.getSuffix(p);
    }
    
    @Override
    public String[] getGroupNames(final Player p) {
        return PluginManager.handler.getGroupNames(p);
    }
    
    @Override
    public String getMessageFormat(final Player p) {
        return Utils.replaceColors(PluginManager.handler.getMessageFormat(p));
    }
    
    @Override
    public String getGlobalMessageFormat(final Player p) {
        return Utils.replaceColors(PluginManager.handler.getGlobalMessageFormat(p));
    }
}
