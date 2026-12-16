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
import org.bukkit.plugin.Plugin;
import net.krinsoft.privileges.Privileges;
import net.milkbowl.vault.chat.Chat;

public class Chat_Privileges extends Chat
{
    private static final String FRIENDLY_NAME = "Privileges - Chat";
    private static final String PLUGIN_NAME = "Privileges";
    private static final String CHAT_PREFIX_KEY = "prefix";
    private static final String CHAT_SUFFIX_KEY = "suffix";
    private Privileges privs;
    private final Plugin plugin;
    
    public Chat_Privileges(final Plugin plugin, final Permission perms) {
        super(perms);
        this.plugin = plugin;
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(), plugin);
        if (this.privs == null) {
            final Plugin privsPlugin = plugin.getServer().getPluginManager().getPlugin("Privileges");
            if (privsPlugin != null && privsPlugin.isEnabled()) {
                this.privs = (Privileges)privsPlugin;
                plugin.getLogger().info(String.format("[%s][Chat] %s hooked.", plugin.getDescription().getName(), "Privileges - Chat"));
            }
        }
    }
    
    @Override
    public String getName() {
        return "Privileges - Chat";
    }
    
    @Override
    public boolean isEnabled() {
        return this.privs != null && this.privs.isEnabled();
    }
    
    private String getPlayerOrGroupInfoString(final String world, final String player, final String key, final String defaultValue) {
        String value = this.getPlayerInfoString(world, player, key, null);
        if (value != null) {
            return value;
        }
        value = this.getGroupInfoString(world, this.getPrimaryGroup(world, player), key, null);
        if (value != null) {
            return value;
        }
        return defaultValue;
    }
    
    private void worldCheck(final String world) {
        if (world != null && !world.isEmpty()) {
            throw new UnsupportedOperationException("Privileges does not support multiple worlds for player/group metadata.");
        }
    }
    
    @Override
    public String getPlayerPrefix(final String world, final String player) {
        return this.getPlayerOrGroupInfoString(world, player, "prefix", null);
    }
    
    @Override
    public void setPlayerPrefix(final String world, final String player, final String prefix) {
        this.setPlayerInfoString(world, player, "prefix", prefix);
    }
    
    @Override
    public String getPlayerSuffix(final String world, final String player) {
        return this.getPlayerOrGroupInfoString(world, player, "suffix", null);
    }
    
    @Override
    public void setPlayerSuffix(final String world, final String player, final String suffix) {
        this.setPlayerInfoString(world, player, "suffix", suffix);
    }
    
    @Override
    public String getGroupPrefix(final String world, final String group) {
        return this.getGroupInfoString(world, group, "prefix", null);
    }
    
    @Override
    public void setGroupPrefix(final String world, final String group, final String prefix) {
        this.setGroupInfoString(world, group, "prefix", prefix);
    }
    
    @Override
    public String getGroupSuffix(final String world, final String group) {
        return this.getGroupInfoString(world, group, "suffix", null);
    }
    
    @Override
    public void setGroupSuffix(final String world, final String group, final String suffix) {
        this.setGroupInfoString(world, group, "suffix", suffix);
    }
    
    @Override
    public int getPlayerInfoInteger(final String world, final String player, final String node, final int defaultValue) {
        return this.privs.getUserNode(player).getInt(node, defaultValue);
    }
    
    @Override
    public void setPlayerInfoInteger(final String world, final String player, final String node, final int value) {
        this.worldCheck(world);
        this.privs.getUserNode(player).set(node, (Object)value);
    }
    
    @Override
    public int getGroupInfoInteger(final String world, final String group, final String node, final int defaultValue) {
        return this.privs.getGroupNode(group).getInt(node, defaultValue);
    }
    
    @Override
    public void setGroupInfoInteger(final String world, final String group, final String node, final int value) {
        this.worldCheck(world);
        this.privs.getGroupNode(group).set(node, (Object)value);
    }
    
    @Override
    public double getPlayerInfoDouble(final String world, final String player, final String node, final double defaultValue) {
        return this.privs.getUserNode(player).getDouble(node, defaultValue);
    }
    
    @Override
    public void setPlayerInfoDouble(final String world, final String player, final String node, final double value) {
        this.worldCheck(world);
        this.privs.getUserNode(player).set(node, (Object)value);
    }
    
    @Override
    public double getGroupInfoDouble(final String world, final String group, final String node, final double defaultValue) {
        return this.privs.getGroupNode(group).getDouble(node, defaultValue);
    }
    
    @Override
    public void setGroupInfoDouble(final String world, final String group, final String node, final double value) {
        this.worldCheck(world);
        this.privs.getGroupNode(group).set(node, (Object)value);
    }
    
    @Override
    public boolean getPlayerInfoBoolean(final String world, final String player, final String node, final boolean defaultValue) {
        return this.privs.getUserNode(player).getBoolean(node, defaultValue);
    }
    
    @Override
    public void setPlayerInfoBoolean(final String world, final String player, final String node, final boolean value) {
        this.worldCheck(world);
        this.privs.getUserNode(player).set(node, (Object)value);
    }
    
    @Override
    public boolean getGroupInfoBoolean(final String world, final String group, final String node, final boolean defaultValue) {
        return this.privs.getGroupNode(group).getBoolean(node, defaultValue);
    }
    
    @Override
    public void setGroupInfoBoolean(final String world, final String group, final String node, final boolean value) {
        this.worldCheck(world);
        this.privs.getGroupNode(group).set(node, (Object)value);
    }
    
    @Override
    public String getPlayerInfoString(final String world, final String player, final String node, final String defaultValue) {
        return this.privs.getUserNode(player).getString(node, defaultValue);
    }
    
    @Override
    public void setPlayerInfoString(final String world, final String player, final String node, final String value) {
        this.worldCheck(world);
        this.privs.getUserNode(player).set(node, (Object)value);
    }
    
    @Override
    public String getGroupInfoString(final String world, final String group, final String node, final String defaultValue) {
        return this.privs.getGroupNode(group).getString(node, defaultValue);
    }
    
    @Override
    public void setGroupInfoString(final String world, final String group, final String node, final String value) {
        this.worldCheck(world);
        this.privs.getGroupNode(group).set(node, (Object)value);
    }
    
    public class PermissionServerListener implements Listener
    {
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (Chat_Privileges.this.privs == null) {
                final Plugin permChat = event.getPlugin();
                if ("Privileges".equals(permChat.getDescription().getName()) && permChat.isEnabled()) {
                    Chat_Privileges.this.privs = (Privileges)permChat;
                    Chat_Privileges.this.plugin.getLogger().info(String.format("[Chat] %s hooked.", "Privileges - Chat"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (Chat_Privileges.this.privs != null && "Privileges".equals(event.getPlugin().getDescription().getName())) {
                Chat_Privileges.this.privs = null;
                Chat_Privileges.this.plugin.getLogger().info(String.format("[Chat] %s un-hooked.", "Privileges - Chat"));
            }
        }
    }
}
