// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import java.util.Collection;
import org.bukkit.command.CommandSender;

public interface MultiverseMessaging
{
    void setCooldown(final int p0);
    
    boolean sendMessage(final CommandSender p0, final String p1, final boolean p2);
    
    boolean sendMessages(final CommandSender p0, final String[] p1, final boolean p2);
    
    boolean sendMessages(final CommandSender p0, final Collection<String> p1, final boolean p2);
    
    int getCooldown();
}
