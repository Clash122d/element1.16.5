// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.adapter.bukkit;

import java.util.Iterator;
import me.lucko.helper.text.serializer.ComponentSerializers;
import me.lucko.helper.text.Component;
import org.bukkit.command.CommandSender;
import java.util.List;

final class LegacyAdapter implements Adapter
{
    @Override
    public void sendComponent(final List<? extends CommandSender> viewers, final Component component) {
        final String legacy = ComponentSerializers.LEGACY.serialize(component);
        for (final CommandSender viewer : viewers) {
            viewer.sendMessage(legacy);
        }
        viewers.clear();
    }
}
