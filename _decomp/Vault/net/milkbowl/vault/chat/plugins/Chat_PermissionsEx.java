// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.chat.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import ru.tehkode.permissions.PermissionGroup;
import ru.tehkode.permissions.PermissionUser;
import org.bukkit.OfflinePlayer;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import net.milkbowl.vault.permission.Permission;
import ru.tehkode.permissions.bukkit.PermissionsEx;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.chat.Chat;

public class Chat_PermissionsEx extends Chat
{
    private final Logger log;
    private final String name = "PermissionsEx_Chat";
    private Plugin plugin;
    private PermissionsEx chat;
    
    public Chat_PermissionsEx(final Plugin plugin, final Permission perms) {
        super(perms);
        this.plugin = null;
        this.chat = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(this), plugin);
        if (this.chat == null) {
            final Plugin p = plugin.getServer().getPluginManager().getPlugin("PermissionsEx");
            if (p != null && p.isEnabled()) {
                this.chat = (PermissionsEx)p;
                this.log.info(String.format("[%s][Chat] %s hooked.", plugin.getDescription().getName(), "PermissionsEx_Chat"));
            }
        }
    }
    
    @Override
    public String getName() {
        return "PermissionsEx_Chat";
    }
    
    @Override
    public boolean isEnabled() {
        return this.chat != null && this.chat.isEnabled();
    }
    
    private PermissionUser getUser(final OfflinePlayer op) {
        return PermissionsEx.getPermissionManager().getUser(op.getUniqueId());
    }
    
    private PermissionUser getUser(final String playerName) {
        return PermissionsEx.getPermissionManager().getUser(playerName);
    }
    
    @Override
    public int getPlayerInfoInteger(final String world, final String playerName, final String node, final int defaultValue) {
        return this.getUser(playerName).getOptionInteger(node, world, defaultValue);
    }
    
    @Override
    public double getPlayerInfoDouble(final String world, final String playerName, final String node, final double defaultValue) {
        return this.getUser(playerName).getOptionDouble(node, world, defaultValue);
    }
    
    @Override
    public boolean getPlayerInfoBoolean(final String world, final String playerName, final String node, final boolean defaultValue) {
        return this.getUser(playerName).getOptionBoolean(node, world, defaultValue);
    }
    
    @Override
    public String getPlayerInfoString(final String world, final String playerName, final String node, final String defaultValue) {
        return this.getUser(playerName).getOption(node, world, defaultValue);
    }
    
    @Override
    public int getPlayerInfoInteger(final String world, final OfflinePlayer op, final String node, final int defaultValue) {
        return this.getUser(op).getOptionInteger(node, world, defaultValue);
    }
    
    @Override
    public double getPlayerInfoDouble(final String world, final OfflinePlayer op, final String node, final double defaultValue) {
        return this.getUser(op).getOptionDouble(node, world, defaultValue);
    }
    
    @Override
    public boolean getPlayerInfoBoolean(final String world, final OfflinePlayer op, final String node, final boolean defaultValue) {
        return this.getUser(op).getOptionBoolean(node, world, defaultValue);
    }
    
    @Override
    public String getPlayerInfoString(final String world, final OfflinePlayer op, final String node, final String defaultValue) {
        return this.getUser(op).getOption(node, world, defaultValue);
    }
    
    @Override
    public void setPlayerInfoInteger(final String world, final OfflinePlayer op, final String node, final int value) {
        final PermissionUser user = this.getUser(op);
        if (user != null) {
            user.setOption(node, String.valueOf(value), world);
        }
    }
    
    @Override
    public void setPlayerInfoDouble(final String world, final OfflinePlayer op, final String node, final double value) {
        final PermissionUser user = this.getUser(op);
        if (user != null) {
            user.setOption(node, String.valueOf(value), world);
        }
    }
    
    @Override
    public void setPlayerInfoBoolean(final String world, final OfflinePlayer op, final String node, final boolean value) {
        final PermissionUser user = this.getUser(op);
        if (user != null) {
            user.setOption(node, String.valueOf(value), world);
        }
    }
    
    @Override
    public void setPlayerInfoString(final String world, final OfflinePlayer op, final String node, final String value) {
        final PermissionUser user = this.getUser(op);
        if (user != null) {
            user.setOption(node, String.valueOf(value), world);
        }
    }
    
    @Override
    public void setPlayerInfoInteger(final String world, final String playerName, final String node, final int value) {
        final PermissionUser user = this.getUser(playerName);
        if (user != null) {
            user.setOption(node, String.valueOf(value), world);
        }
    }
    
    @Override
    public void setPlayerInfoDouble(final String world, final String playerName, final String node, final double value) {
        final PermissionUser user = this.getUser(playerName);
        if (user != null) {
            user.setOption(node, String.valueOf(value), world);
        }
    }
    
    @Override
    public void setPlayerInfoBoolean(final String world, final String playerName, final String node, final boolean value) {
        final PermissionUser user = this.getUser(playerName);
        if (user != null) {
            user.setOption(node, String.valueOf(value), world);
        }
    }
    
    @Override
    public void setPlayerInfoString(final String world, final String playerName, final String node, final String value) {
        final PermissionUser user = this.getUser(playerName);
        if (user != null) {
            user.setOption(node, String.valueOf(value), world);
        }
    }
    
    @Override
    public int getGroupInfoInteger(final String world, final String groupName, final String node, final int defaultValue) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        if (group == null) {
            return defaultValue;
        }
        return group.getOptionInteger(node, world, defaultValue);
    }
    
    @Override
    public void setGroupInfoInteger(final String world, final String groupName, final String node, final int value) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        if (group == null) {
            return;
        }
        group.setOption(node, world, String.valueOf(value));
    }
    
    @Override
    public double getGroupInfoDouble(final String world, final String groupName, final String node, final double defaultValue) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        if (group == null) {
            return defaultValue;
        }
        return group.getOptionDouble(node, world, defaultValue);
    }
    
    @Override
    public void setGroupInfoDouble(final String world, final String groupName, final String node, final double value) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        if (group == null) {
            return;
        }
        group.setOption(node, world, String.valueOf(value));
    }
    
    @Override
    public boolean getGroupInfoBoolean(final String world, final String groupName, final String node, final boolean defaultValue) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        if (group == null) {
            return defaultValue;
        }
        return group.getOptionBoolean(node, world, defaultValue);
    }
    
    @Override
    public void setGroupInfoBoolean(final String world, final String groupName, final String node, final boolean value) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        if (group == null) {
            return;
        }
        group.setOption(node, world, String.valueOf(value));
    }
    
    @Override
    public String getGroupInfoString(final String world, final String groupName, final String node, final String defaultValue) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        if (group == null) {
            return defaultValue;
        }
        return group.getOption(node, world, defaultValue);
    }
    
    @Override
    public void setGroupInfoString(final String world, final String groupName, final String node, final String value) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        if (group == null) {
            return;
        }
        group.setOption(node, world, value);
    }
    
    @Override
    public String getPlayerPrefix(final String world, final OfflinePlayer op) {
        final PermissionUser user = this.getUser(op);
        if (user != null) {
            return user.getPrefix(world);
        }
        return null;
    }
    
    @Override
    public String getPlayerSuffix(final String world, final OfflinePlayer op) {
        final PermissionUser user = this.getUser(op);
        if (user != null) {
            return user.getSuffix(world);
        }
        return null;
    }
    
    @Override
    public void setPlayerSuffix(final String world, final OfflinePlayer player, final String suffix) {
        final PermissionUser user = this.getUser(player);
        if (user != null) {
            user.setSuffix(suffix, world);
        }
    }
    
    @Override
    public void setPlayerPrefix(final String world, final OfflinePlayer player, final String prefix) {
        final PermissionUser user = this.getUser(player);
        if (user != null) {
            user.setPrefix(prefix, world);
        }
    }
    
    @Override
    public String getPlayerPrefix(final String world, final String playerName) {
        final PermissionUser user = this.getUser(playerName);
        if (user != null) {
            return user.getPrefix(world);
        }
        return null;
    }
    
    @Override
    public String getPlayerSuffix(final String world, final String playerName) {
        final PermissionUser user = this.getUser(playerName);
        if (user != null) {
            return user.getSuffix(world);
        }
        return null;
    }
    
    @Override
    public void setPlayerSuffix(final String world, final String player, final String suffix) {
        final PermissionUser user = this.getUser(player);
        if (user != null) {
            user.setSuffix(suffix, world);
        }
    }
    
    @Override
    public void setPlayerPrefix(final String world, final String player, final String prefix) {
        final PermissionUser user = this.getUser(player);
        if (user != null) {
            user.setPrefix(prefix, world);
        }
    }
    
    @Override
    public String getGroupPrefix(final String world, final String group) {
        final PermissionGroup pGroup = PermissionsEx.getPermissionManager().getGroup(group);
        if (group != null) {
            return pGroup.getPrefix(world);
        }
        return null;
    }
    
    @Override
    public void setGroupPrefix(final String world, final String group, final String prefix) {
        final PermissionGroup pGroup = PermissionsEx.getPermissionManager().getGroup(group);
        if (group != null) {
            pGroup.setPrefix(prefix, world);
        }
    }
    
    @Override
    public String getGroupSuffix(final String world, final String group) {
        final PermissionGroup pGroup = PermissionsEx.getPermissionManager().getGroup(group);
        if (group != null) {
            return pGroup.getSuffix(world);
        }
        return null;
    }
    
    @Override
    public void setGroupSuffix(final String world, final String group, final String suffix) {
        final PermissionGroup pGroup = PermissionsEx.getPermissionManager().getGroup(group);
        if (group != null) {
            pGroup.setSuffix(suffix, world);
        }
    }
    
    public class PermissionServerListener implements Listener
    {
        Chat_PermissionsEx chat;
        
        public PermissionServerListener(final Chat_PermissionsEx chat) {
            this.chat = null;
            this.chat = chat;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.chat.chat == null) {
                final Plugin perms = event.getPlugin();
                if (perms.getDescription().getName().equals("PermissionsEx") && perms.isEnabled()) {
                    this.chat.chat = (PermissionsEx)perms;
                    Chat_PermissionsEx.this.log.info(String.format("[%s][Chat] %s hooked.", Chat_PermissionsEx.this.plugin.getDescription().getName(), "PermissionsEx_Chat"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.chat.chat != null && event.getPlugin().getDescription().getName().equals("PermissionsEx")) {
                this.chat.chat = null;
                Chat_PermissionsEx.this.log.info(String.format("[%s][Chat] %s un-hooked.", Chat_PermissionsEx.this.plugin.getDescription().getName(), "PermissionsEx_Chat"));
            }
        }
    }
}
