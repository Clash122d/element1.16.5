// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.adapter.bukkit;

import me.lucko.helper.text.Component;
import org.bukkit.command.CommandSender;
import java.util.List;

interface Adapter
{
    void sendComponent(final List<? extends CommandSender> viewers, final Component component);
}
