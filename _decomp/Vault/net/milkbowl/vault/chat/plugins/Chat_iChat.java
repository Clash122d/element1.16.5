// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.chat.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.entity.Player;
import net.TheDgtl.iChat.iChat;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import net.milkbowl.vault.permission.Permission;
import net.TheDgtl.iChat.iChatAPI;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.chat.Chat;

public class Chat_iChat extends Chat
{
    private final Logger log;
    private final String name = "iChat";
    private Plugin plugin;
    private iChatAPI iChat;
    
    public Chat_iChat(final Plugin plugin, final Permission perms) {
        super(perms);
        this.plugin = null;
        this.iChat = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(this), plugin);
        if (this.iChat == null) {
            final Plugin chat = plugin.getServer().getPluginManager().getPlugin("iChat");
            if (chat != null) {
                this.iChat = ((iChat)chat).API;
                this.log.info(String.format("[%s][Chat] %s hooked.", plugin.getDescription().getName(), "iChat"));
            }
        }
    }
    
    @Override
    public String getName() {
        return "iChat";
    }
    
    @Override
    public boolean isEnabled() {
        return this.iChat != null;
    }
    
    @Override
    public String getPlayerPrefix(final String world, final String player) {
        final Player p = this.plugin.getServer().getPlayer(player);
        if (p == null) {
            throw new UnsupportedOperationException("iChat does not support offline player info nodes!");
        }
        if (!p.getWorld().getName().equals(world)) {
            return null;
        }
        return this.iChat.getPrefix(p);
    }
    
    @Override
    public void setPlayerPrefix(final String world, final String player, final String prefix) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public String getPlayerSuffix(final String world, final String player) {
        final Player p = this.plugin.getServer().getPlayer(player);
        if (p == null) {
            throw new UnsupportedOperationException("iChat does not support offline player info nodes!");
        }
        if (!p.getWorld().getName().equals(world)) {
            return null;
        }
        return this.iChat.getSuffix(p);
    }
    
    @Override
    public void setPlayerSuffix(final String world, final String player, final String suffix) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public String getGroupPrefix(final String world, final String group) {
        throw new UnsupportedOperationException("iChat does not support group info nodes!");
    }
    
    @Override
    public void setGroupPrefix(final String world, final String group, final String prefix) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public String getGroupSuffix(final String world, final String group) {
        throw new UnsupportedOperationException("iChat does not support group info nodes!");
    }
    
    @Override
    public void setGroupSuffix(final String world, final String group, final String suffix) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public int getPlayerInfoInteger(final String world, final String player, final String node, final int defaultValue) {
        final String val = this.getPlayerInfoString(world, player, node, null);
        if (val == null) {
            return defaultValue;
        }
        Integer i = defaultValue;
        try {
            i = Integer.valueOf(val);
            return i;
        }
        catch (final NumberFormatException e) {
            return defaultValue;
        }
    }
    
    @Override
    public void setPlayerInfoInteger(final String world, final String player, final String node, final int value) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public int getGroupInfoInteger(final String world, final String group, final String node, final int defaultValue) {
        throw new UnsupportedOperationException("iChat does not support group info nodes!");
    }
    
    @Override
    public void setGroupInfoInteger(final String world, final String group, final String node, final int value) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public double getPlayerInfoDouble(final String world, final String player, final String node, final double defaultValue) {
        final String val = this.getPlayerInfoString(world, player, node, null);
        if (val == null) {
            return defaultValue;
        }
        double d = defaultValue;
        try {
            d = Double.valueOf(val);
            return d;
        }
        catch (final NumberFormatException e) {
            return defaultValue;
        }
    }
    
    @Override
    public void setPlayerInfoDouble(final String world, final String player, final String node, final double value) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public double getGroupInfoDouble(final String world, final String group, final String node, final double defaultValue) {
        throw new UnsupportedOperationException("iChat does not support group info nodes!");
    }
    
    @Override
    public void setGroupInfoDouble(final String world, final String group, final String node, final double value) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public boolean getPlayerInfoBoolean(final String world, final String player, final String node, final boolean defaultValue) {
        final String val = this.getPlayerInfoString(world, player, node, null);
        if (val == null) {
            return defaultValue;
        }
        final Boolean v = Boolean.valueOf(val);
        return (v != null) ? v : defaultValue;
    }
    
    @Override
    public void setPlayerInfoBoolean(final String world, final String player, final String node, final boolean value) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public boolean getGroupInfoBoolean(final String world, final String group, final String node, final boolean defaultValue) {
        throw new UnsupportedOperationException("iChat does not support group info nodes!");
    }
    
    @Override
    public void setGroupInfoBoolean(final String world, final String group, final String node, final boolean value) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public String getPlayerInfoString(final String world, final String player, final String node, final String defaultValue) {
        final Player p = this.plugin.getServer().getPlayer(player);
        if (p == null) {
            throw new UnsupportedOperationException("iChat does not support offline player info nodes!");
        }
        if (!p.getWorld().getName().equals(world)) {
            return null;
        }
        final String val = this.iChat.getInfo(p, node);
        return (val != null) ? val : defaultValue;
    }
    
    @Override
    public void setPlayerInfoString(final String world, final String player, final String node, final String value) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    @Override
    public String getGroupInfoString(final String world, final String group, final String node, final String defaultValue) {
        throw new UnsupportedOperationException("iChat does not support group info nodes!");
    }
    
    @Override
    public void setGroupInfoString(final String world, final String group, final String node, final String value) {
        throw new UnsupportedOperationException("iChat does not support mutable info nodes!");
    }
    
    public class PermissionServerListener implements Listener
    {
        Chat_iChat chat;
        
        public PermissionServerListener(final Chat_iChat chat) {
            this.chat = null;
            this.chat = chat;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.chat.iChat == null) {
                final Plugin chat = event.getPlugin();
                if (chat.getDescription().getName().equals("iChat")) {
                    this.chat.iChat = ((iChat)chat).API;
                    Chat_iChat.this.log.info(String.format("[%s][Chat] %s hooked.", Chat_iChat.this.plugin.getDescription().getName(), "iChat"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.chat.iChat != null && event.getPlugin().getDescription().getName().equals("iChat")) {
                this.chat.iChat = null;
                Chat_iChat.this.log.info(String.format("[%s][Chat] %s un-hooked.", Chat_iChat.this.plugin.getDescription().getName(), "iChat"));
            }
        }
    }
}
