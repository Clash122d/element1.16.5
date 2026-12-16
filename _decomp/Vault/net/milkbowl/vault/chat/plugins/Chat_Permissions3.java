// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.chat.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import net.milkbowl.vault.permission.Permission;
import com.nijikokun.bukkit.Permissions.Permissions;
import org.bukkit.plugin.Plugin;
import com.nijiko.permissions.PermissionHandler;
import java.util.logging.Logger;
import net.milkbowl.vault.chat.Chat;

public class Chat_Permissions3 extends Chat
{
    private final Logger log;
    private String name;
    private PermissionHandler perms;
    private Plugin plugin;
    private Permissions chat;
    
    public Chat_Permissions3(final Plugin plugin, final Permission perms) {
        super(perms);
        this.name = "Permissions 3 (Yeti) - Chat";
        this.plugin = null;
        this.chat = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(), plugin);
        if (this.chat == null) {
            final Plugin p = plugin.getServer().getPluginManager().getPlugin("Permissions");
            if (p == null) {
                plugin.getServer().getPluginManager().getPlugin("vPerms");
                this.name = "vPerms - Chat";
            }
            if (p != null && p.isEnabled() && p.getDescription().getVersion().startsWith("3")) {
                this.chat = (Permissions)p;
                this.perms = this.chat.getHandler();
                this.log.info(String.format("[%s][Chat] %s hooked.", plugin.getDescription().getName(), this.name));
            }
        }
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public boolean isEnabled() {
        return this.chat != null && this.chat.isEnabled();
    }
    
    @Override
    public int getPlayerInfoInteger(final String world, final String playerName, final String node, final int defaultValue) {
        final Integer i = this.perms.getPermissionInteger(world, playerName, node);
        return (i == null) ? defaultValue : i;
    }
    
    @Override
    public double getPlayerInfoDouble(final String world, final String playerName, final String node, final double defaultValue) {
        final Double d = this.perms.getPermissionDouble(world, playerName, node);
        return (d == null) ? defaultValue : d;
    }
    
    @Override
    public boolean getPlayerInfoBoolean(final String world, final String playerName, final String node, final boolean defaultValue) {
        final Boolean b = this.perms.getPermissionBoolean(world, playerName, node);
        return (b == null) ? defaultValue : b;
    }
    
    @Override
    public String getPlayerInfoString(final String world, final String playerName, final String node, final String defaultValue) {
        final String s = this.perms.getPermissionString(world, playerName, node);
        return (s == null) ? defaultValue : s;
    }
    
    @Override
    public String getPlayerPrefix(final String world, final String playerName) {
        return this.getPlayerInfoString(world, playerName, "prefix", null);
    }
    
    @Override
    public String getPlayerSuffix(final String world, final String playerName) {
        return this.getPlayerInfoString(world, playerName, "suffix", null);
    }
    
    @Override
    public void setPlayerSuffix(final String world, final String player, final String suffix) {
    }
    
    @Override
    public void setPlayerPrefix(final String world, final String player, final String prefix) {
    }
    
    public void setPlayerInfo(final String world, final String playerName, final String node, final Object value) {
    }
    
    @Override
    public void setPlayerInfoInteger(final String world, final String playerName, final String node, final int value) {
        this.setPlayerInfo(world, playerName, node, value);
    }
    
    @Override
    public void setPlayerInfoDouble(final String world, final String playerName, final String node, final double value) {
        this.setPlayerInfo(world, playerName, node, value);
    }
    
    @Override
    public void setPlayerInfoBoolean(final String world, final String playerName, final String node, final boolean value) {
        this.setPlayerInfo(world, playerName, node, value);
    }
    
    @Override
    public void setPlayerInfoString(final String world, final String playerName, final String node, final String value) {
        this.setPlayerInfo(world, playerName, node, value);
    }
    
    @Override
    public int getGroupInfoInteger(final String world, final String groupName, final String node, final int defaultValue) {
        final int i = this.perms.getGroupPermissionInteger(world, groupName, node);
        return (i != -1) ? i : defaultValue;
    }
    
    public void setGroupInfo(final String world, final String groupName, final String node, final Object value) {
        this.perms.addGroupInfo(world, groupName, node, value);
    }
    
    @Override
    public void setGroupInfoInteger(final String world, final String groupName, final String node, final int value) {
        this.setGroupInfo(world, groupName, node, value);
    }
    
    @Override
    public double getGroupInfoDouble(final String world, final String groupName, final String node, final double defaultValue) {
        final double d = this.perms.getGroupPermissionDouble(world, groupName, node);
        return (d != -1.0) ? d : defaultValue;
    }
    
    @Override
    public void setGroupInfoDouble(final String world, final String groupName, final String node, final double value) {
        this.setGroupInfo(world, groupName, node, value);
    }
    
    @Override
    public boolean getGroupInfoBoolean(final String world, final String groupName, final String node, final boolean defaultValue) {
        return this.perms.getGroupPermissionBoolean(world, groupName, node);
    }
    
    @Override
    public void setGroupInfoBoolean(final String world, final String groupName, final String node, final boolean value) {
        this.setGroupInfo(world, groupName, node, value);
    }
    
    @Override
    public String getGroupInfoString(final String world, final String groupName, final String node, final String defaultValue) {
        final String s = this.perms.getGroupPermissionString(world, groupName, node);
        return (s != null) ? s : defaultValue;
    }
    
    @Override
    public void setGroupInfoString(final String world, final String groupName, final String node, final String value) {
        this.setGroupInfo(world, groupName, node, value);
    }
    
    @Override
    public String getGroupPrefix(final String world, final String group) {
        return this.perms.getGroupPrefix(world, group);
    }
    
    @Override
    public void setGroupPrefix(final String world, final String group, final String prefix) {
        this.perms.addGroupInfo(world, group, "prefix", (Object)prefix);
    }
    
    @Override
    public String getGroupSuffix(final String world, final String group) {
        return this.perms.getGroupSuffix(world, group);
    }
    
    @Override
    public void setGroupSuffix(final String world, final String group, final String suffix) {
        this.perms.addGroupInfo(world, group, "suffix", (Object)suffix);
    }
    
    public class PermissionServerListener implements Listener
    {
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (Chat_Permissions3.this.chat == null) {
                final Plugin permChat = event.getPlugin();
                if ((permChat.getDescription().getName().equals("Permissions") || permChat.getDescription().getName().equals("vPerms")) && permChat.getDescription().getVersion().startsWith("3") && permChat.isEnabled()) {
                    Chat_Permissions3.this.chat = (Permissions)permChat;
                    Chat_Permissions3.this.perms = Chat_Permissions3.this.chat.getHandler();
                    Chat_Permissions3.this.log.info(String.format("[%s][Chat] %s hooked.", Chat_Permissions3.this.plugin.getDescription().getName(), Chat_Permissions3.this.name));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (Chat_Permissions3.this.chat != null && (event.getPlugin().getDescription().getName().equals("Permissions") || event.getPlugin().getDescription().getName().equals("vPerms"))) {
                Chat_Permissions3.this.chat = null;
                Chat_Permissions3.this.perms = null;
                Chat_Permissions3.this.log.info(String.format("[%s][Chat] %s un-hooked.", Chat_Permissions3.this.plugin.getDescription().getName(), Chat_Permissions3.this.name));
            }
        }
    }
}
