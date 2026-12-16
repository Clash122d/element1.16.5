// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.plugins;

import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import de.jeter.chatex.utils.Config;
import org.bukkit.entity.Player;
import net.milkbowl.vault.chat.Chat;

public class Vault implements PermissionsPlugin
{
    private static Chat chat;
    
    @Override
    public String getPrefix(final Player p) {
        if (!Config.MULTIPREFIXES.getBoolean()) {
            return Vault.chat.getPlayerPrefix(p.getWorld().getName(), (OfflinePlayer)p);
        }
        final StringBuilder finalPrefix = new StringBuilder();
        int i = 0;
        for (final String group : Vault.chat.getPlayerGroups(p)) {
            final String groupPrefix = Vault.chat.getGroupPrefix(p.getWorld(), group);
            if (groupPrefix != null && !groupPrefix.isEmpty()) {
                if (i > 1) {
                    finalPrefix.append(" ");
                }
                finalPrefix.append(groupPrefix);
                ++i;
            }
        }
        return finalPrefix.toString();
    }
    
    @Override
    public String getSuffix(final Player p) {
        if (!Config.MULTIPREFIXES.getBoolean()) {
            return Vault.chat.getPlayerSuffix(p.getWorld().getName(), (OfflinePlayer)p);
        }
        final StringBuilder finalSuffix = new StringBuilder();
        int i = 0;
        for (final String group : Vault.chat.getPlayerGroups(p)) {
            final String groupSuffix = Vault.chat.getGroupSuffix(p.getWorld(), group);
            if (groupSuffix != null && !groupSuffix.isEmpty()) {
                if (i > 1) {
                    finalSuffix.append(" ");
                }
                ++i;
                finalSuffix.append(groupSuffix);
            }
        }
        return finalSuffix.toString();
    }
    
    @Override
    public String[] getGroupNames(final Player p) {
        return Vault.chat.getPlayerGroups(p);
    }
    
    @Override
    public String getName() {
        return Vault.chat.getName();
    }
    
    @Override
    public String getMessageFormat(final Player p) {
        return Config.FORMAT.getString();
    }
    
    @Override
    public String getGlobalMessageFormat(final Player p) {
        return Config.GLOBALFORMAT.getString();
    }
    
    protected static boolean setupChat() {
        final RegisteredServiceProvider<Chat> chatProvider = (RegisteredServiceProvider<Chat>)Bukkit.getServer().getServicesManager().getRegistration((Class)Chat.class);
        if (chatProvider != null) {
            chatProvider.getProvider();
            Vault.chat = (Chat)chatProvider.getProvider();
            return Vault.chat.isEnabled();
        }
        return false;
    }
    
    static {
        Vault.chat = null;
    }
}
