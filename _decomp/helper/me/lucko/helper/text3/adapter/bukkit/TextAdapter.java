// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.adapter.bukkit;

import java.util.Collections;
import me.lucko.helper.text3.Component;
import org.bukkit.command.CommandSender;

public interface TextAdapter
{
    default void sendMessage(final CommandSender viewer, final Component component) {
        sendComponent(Collections.singleton(viewer), component);
    }
    
    default void sendMessage(final Iterable<? extends CommandSender> viewers, final Component component) {
        TextAdapter0.sendComponent(viewers, component, false);
    }
    
    @Deprecated
    default void sendComponent(final CommandSender viewer, final Component component) {
        sendComponent(Collections.singleton(viewer), component);
    }
    
    @Deprecated
    default void sendComponent(final Iterable<? extends CommandSender> viewers, final Component component) {
        TextAdapter0.sendComponent(viewers, component, false);
    }
    
    default void sendActionBar(final CommandSender viewer, final Component component) {
        sendActionBar(Collections.singleton(viewer), component);
    }
    
    default void sendActionBar(final Iterable<? extends CommandSender> viewers, final Component component) {
        TextAdapter0.sendComponent(viewers, component, true);
    }
}
