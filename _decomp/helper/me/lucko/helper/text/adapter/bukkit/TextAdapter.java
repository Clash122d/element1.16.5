// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.adapter.bukkit;

import java.util.Collections;
import me.lucko.helper.text.Component;
import org.bukkit.command.CommandSender;

public interface TextAdapter
{
    default void sendComponent(final CommandSender viewer, final Component component) {
        sendComponent(Collections.singleton(viewer), component);
    }
    
    default void sendComponent(final Iterable<? extends CommandSender> viewers, final Component component) {
        TextAdapter0.sendComponent(viewers, component);
    }
}
