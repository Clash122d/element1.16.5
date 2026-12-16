// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.adapter.bukkit;

import me.lucko.helper.text3.Component;
import org.bukkit.command.CommandSender;
import java.util.List;

interface Adapter
{
    void sendMessage(final List<? extends CommandSender> viewers, final Component component);
    
    void sendActionBar(final List<? extends CommandSender> viewers, final Component component);
}
