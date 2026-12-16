// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.froobworld.saml.Saml;
import org.bukkit.command.CommandExecutor;

public class Saml_ReloadCommand implements CommandExecutor
{
    private Saml saml;
    
    public Saml_ReloadCommand(final Saml saml) {
        this.saml = saml;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String cl, final String[] args) {
        this.saml.reloadSamlConfiguration();
        sender.sendMessage(ChatColor.YELLOW + "Configuration successfully reloaded.");
        return true;
    }
}
