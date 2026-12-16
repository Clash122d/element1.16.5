// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.commandapi.command;

import java.util.Iterator;
import org.bukkit.util.StringUtil;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;
import com.dbsoftwares.commandapi.event.CommandCreateEvent;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import com.dbsoftwares.commandapi.utils.MessageConfig;
import java.util.List;
import org.bukkit.command.Command;

public abstract class SpigotCommand extends Command
{
    protected String name;
    protected List<String> aliases;
    protected String permission;
    private MessageConfig messageConfig;
    
    public SpigotCommand(final String name) {
        this(name, Lists.newArrayList());
    }
    
    public SpigotCommand(final String name, final String... aliases) {
        this(name, Lists.newArrayList((Object[])aliases));
    }
    
    public SpigotCommand(final String name, final List<String> aliases) {
        this(name, aliases, null);
    }
    
    public SpigotCommand(final String name, final List<String> aliases, final String permission) {
        super(name);
        this.messageConfig = new MessageConfig();
        this.setAliases((List)aliases);
        this.name = name;
        this.aliases = aliases;
        this.permission = permission;
        Bukkit.getPluginManager().callEvent((Event)new CommandCreateEvent(this));
    }
    
    public boolean execute(final CommandSender sender, final String alias, final String[] args) {
        if (this.permission != null && !sender.hasPermission(this.permission)) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', this.messageConfig.getNoPermissionMessage().replace("{permission}", this.permission)));
            return false;
        }
        try {
            if (sender instanceof Player) {
                this.onExecute((Player)sender, args);
            }
            else {
                this.onExecute(sender, args);
            }
            return true;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<String> tabComplete(final CommandSender sender, final String alias, final String[] args) throws IllegalArgumentException {
        List<String> tabCompletion;
        if (sender instanceof Player) {
            tabCompletion = this.onTabComplete((Player)sender, args);
        }
        else {
            tabCompletion = this.onTabComplete(sender, args);
        }
        if (tabCompletion != null) {
            return tabCompletion;
        }
        if (args.length == 0) {
            final List<String> list = Lists.newArrayList();
            for (final Player p : Bukkit.getOnlinePlayers()) {
                list.add(p.getName());
            }
            return list;
        }
        final String lastWord = args[args.length - 1];
        final List<String> list2 = Lists.newArrayList();
        for (final Player p2 : Bukkit.getOnlinePlayers()) {
            if (StringUtil.startsWithIgnoreCase(p2.getName(), lastWord)) {
                list2.add(p2.getName());
            }
        }
        return list2;
    }
    
    public abstract List<String> onTabComplete(final Player p0, final String[] p1);
    
    public abstract List<String> onTabComplete(final CommandSender p0, final String[] p1);
    
    public abstract void onExecute(final Player p0, final String[] p1);
    
    public abstract void onExecute(final CommandSender p0, final String[] p1);
    
    public String getName() {
        return this.name;
    }
    
    public List<String> getAliases() {
        return this.aliases;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public MessageConfig getMessageConfig() {
        return this.messageConfig;
    }
    
    public void setMessageConfig(final MessageConfig messageConfig) {
        this.messageConfig = messageConfig;
    }
}
