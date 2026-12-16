// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import java.util.Collection;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.HashMap;
import java.util.Map;
import com.onarandombox.MultiverseCore.api.MultiverseMessaging;

public class MVMessaging implements MultiverseMessaging
{
    private Map<String, Long> sentList;
    private int cooldown;
    
    public MVMessaging() {
        this.sentList = new HashMap<String, Long>();
        this.cooldown = 5000;
    }
    
    @Override
    public void setCooldown(final int milliseconds) {
        this.cooldown = milliseconds;
    }
    
    @Override
    public boolean sendMessage(final CommandSender sender, final String message, final boolean ignoreCooldown) {
        return this.sendMessages(sender, new String[] { message }, ignoreCooldown);
    }
    
    @Override
    public boolean sendMessages(final CommandSender sender, final String[] messages, final boolean ignoreCooldown) {
        if (!(sender instanceof Player) || ignoreCooldown) {
            sendMessages(sender, messages);
            return true;
        }
        if (!this.sentList.containsKey(sender.getName())) {
            sendMessages(sender, messages);
            this.sentList.put(sender.getName(), System.currentTimeMillis());
            return true;
        }
        final long time = System.currentTimeMillis();
        if (time >= this.sentList.get(sender.getName()) + this.cooldown) {
            sendMessages(sender, messages);
            this.sentList.put(sender.getName(), System.currentTimeMillis());
            return true;
        }
        return false;
    }
    
    @Override
    public boolean sendMessages(final CommandSender sender, final Collection<String> messages, final boolean ignoreCooldown) {
        return this.sendMessages(sender, messages.toArray(new String[0]), ignoreCooldown);
    }
    
    private static void sendMessages(final CommandSender sender, final String[] messages) {
        for (final String s : messages) {
            sender.sendMessage(s);
        }
    }
    
    @Override
    public int getCooldown() {
        return this.cooldown;
    }
}
