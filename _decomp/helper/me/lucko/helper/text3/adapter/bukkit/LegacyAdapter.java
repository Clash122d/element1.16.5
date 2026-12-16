// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.adapter.bukkit;

import java.util.Iterator;
import me.lucko.helper.text3.serializer.legacy.LegacyComponentSerializer;
import me.lucko.helper.text3.Component;
import org.bukkit.command.CommandSender;
import java.util.List;

final class LegacyAdapter implements Adapter
{
    @Override
    public void sendMessage(final List<? extends CommandSender> viewers, final Component component) {
        final String legacy = LegacyComponentSerializer.legacy().serialize(component);
        for (final CommandSender viewer : viewers) {
            viewer.sendMessage(legacy);
        }
        viewers.clear();
    }
    
    @Override
    public void sendActionBar(final List<? extends CommandSender> viewers, final Component component) {
    }
}
