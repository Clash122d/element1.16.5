// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.connector.container;

import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;

public class SpigotCommandSenderContainer implements CommandSenderContainer
{
    private final CommandSender sender;
    
    public SpigotCommandSenderContainer(final CommandSender commandSender) {
        this.sender = commandSender;
    }
    
    @Override
    public void sendMessage(final String message) {
        this.sender.sendMessage(message);
    }
    
    @Override
    public boolean isOp() {
        return this.sender.isOp();
    }
    
    @Override
    public SpigotPlayerContainer getPlayerContainer() {
        if (this.sender instanceof final Player player) {
            return new SpigotPlayerContainer(player);
        }
        return null;
    }
    
    @Override
    public boolean hasPermission(final String permission) {
        return this.sender.hasPermission(permission);
    }
}
