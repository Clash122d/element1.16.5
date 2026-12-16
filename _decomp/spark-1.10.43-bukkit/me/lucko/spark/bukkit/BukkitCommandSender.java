// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import me.lucko.spark.lib.adventure.text.Component;
import org.bukkit.entity.Player;
import java.util.UUID;
import me.lucko.spark.lib.adventure.platform.bukkit.BukkitAudiences;
import me.lucko.spark.lib.adventure.audience.Audience;
import org.bukkit.command.CommandSender;
import me.lucko.spark.common.command.sender.AbstractCommandSender;

public class BukkitCommandSender extends AbstractCommandSender<org.bukkit.command.CommandSender>
{
    private final Audience audience;
    
    public BukkitCommandSender(final org.bukkit.command.CommandSender sender, final BukkitAudiences audienceFactory) {
        super(sender);
        this.audience = audienceFactory.sender(sender);
    }
    
    @Override
    public String getName() {
        return ((org.bukkit.command.CommandSender)this.delegate).getName();
    }
    
    @Override
    public UUID getUniqueId() {
        if (super.delegate instanceof Player) {
            return ((Player)super.delegate).getUniqueId();
        }
        return null;
    }
    
    @Override
    public void sendMessage(final Component message) {
        this.audience.sendMessage(message);
    }
    
    @Override
    public boolean hasPermission(final String permission) {
        return ((org.bukkit.command.CommandSender)super.delegate).hasPermission(permission);
    }
}
