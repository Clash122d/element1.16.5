// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.bukkit.util;

import org.bukkit.help.HelpTopicFactory;
import com.sk89q.wepif.WEPIFRuntimeException;
import com.sk89q.wepif.PermissionsResolverManager;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.ChatColor;
import com.sk89q.minecraft.util.commands.CommandsManager;
import org.bukkit.command.Command;
import org.bukkit.help.HelpTopic;

public class DynamicPluginCommandHelpTopic extends HelpTopic
{
    private final DynamicPluginCommand cmd;
    
    public DynamicPluginCommandHelpTopic(final DynamicPluginCommand cmd) {
        this.cmd = cmd;
        this.name = "/" + cmd.getName();
        if (cmd.getRegisteredWith() instanceof final CommandInspector resolver) {
            this.shortText = resolver.getShortText(cmd);
            this.fullText = resolver.getFullText(cmd);
        }
        else {
            String fullTextTemp = null;
            final StringBuilder fullText = new StringBuilder();
            if (cmd.getRegisteredWith() instanceof CommandsManager) {
                Map<String, String> helpText = ((CommandsManager)cmd.getRegisteredWith()).getHelpMessages();
                final String lookupName = cmd.getName().replaceAll("/", "");
                if (helpText.containsKey(lookupName)) {
                    fullTextTemp = helpText.get(lookupName);
                }
                helpText = ((CommandsManager)cmd.getRegisteredWith()).getCommands();
                if (helpText.containsKey(cmd.getName())) {
                    final String shortText = helpText.get(cmd.getName());
                    if (fullTextTemp == null) {
                        fullTextTemp = this.name + " " + shortText;
                    }
                    this.shortText = shortText;
                }
            }
            else {
                this.shortText = cmd.getDescription();
            }
            final String[] split = (fullTextTemp == null) ? new String[2] : fullTextTemp.split("\n", 2);
            fullText.append(ChatColor.BOLD).append(ChatColor.GOLD).append("Usage: ").append(ChatColor.WHITE);
            fullText.append(split[0]).append("\n");
            if (!cmd.getAliases().isEmpty()) {
                fullText.append(ChatColor.BOLD).append(ChatColor.GOLD).append("Aliases: ").append(ChatColor.WHITE);
                boolean first = true;
                for (final String alias : cmd.getAliases()) {
                    if (!first) {
                        fullText.append(", ");
                    }
                    fullText.append(alias);
                    first = false;
                }
                fullText.append("\n");
            }
            if (split.length > 1) {
                fullText.append(split[1]);
            }
            this.fullText = fullText.toString();
        }
    }
    
    public boolean canSee(final CommandSender player) {
        if (this.cmd.getRegisteredWith() instanceof final CommandInspector resolver) {
            return resolver.testPermission(player, this.cmd);
        }
        if (this.cmd.getPermissions() != null && this.cmd.getPermissions().length > 0) {
            if (this.cmd.getRegisteredWith() instanceof final CommandsManager commandsManager) {
                try {
                    for (final String perm : this.cmd.getPermissions()) {
                        if (commandsManager.hasPermission(player, perm)) {
                            return true;
                        }
                    }
                }
                catch (final Throwable t) {}
            }
            if (player instanceof final OfflinePlayer offlinePlayer) {
                try {
                    for (final String perm : this.cmd.getPermissions()) {
                        if (PermissionsResolverManager.getInstance().hasPermission(offlinePlayer, perm)) {
                            return true;
                        }
                    }
                }
                catch (final WEPIFRuntimeException ex) {}
            }
            for (final String perm : this.cmd.getPermissions()) {
                if (player.hasPermission(perm)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public String getFullText(final CommandSender forWho) {
        if (this.fullText == null || this.fullText.isEmpty()) {
            return this.getShortText();
        }
        return this.fullText;
    }
    
    public static class Factory implements HelpTopicFactory<DynamicPluginCommand>
    {
        public HelpTopic createTopic(final DynamicPluginCommand command) {
            return new DynamicPluginCommandHelpTopic(command);
        }
    }
}
