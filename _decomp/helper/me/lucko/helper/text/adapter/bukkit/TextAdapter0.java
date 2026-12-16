// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text.adapter.bukkit;

import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.Iterables;
import java.util.ArrayList;
import me.lucko.helper.text.Component;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.google.common.collect.ImmutableList;
import java.util.List;

final class TextAdapter0
{
    private static final List<Adapter> ADAPTERS;
    
    private static List<Adapter> pickAdapters() {
        final ImmutableList.Builder<Adapter> adapters = (ImmutableList.Builder<Adapter>)ImmutableList.builder();
        if (isSpigotAdapterSupported()) {
            adapters.add((Object)new SpigotAdapter());
        }
        adapters.add((Object)new CraftBukkitAdapter());
        adapters.add((Object)new LegacyAdapter());
        return (List<Adapter>)adapters.build();
    }
    
    private static boolean isSpigotAdapterSupported() {
        try {
            Player.class.getMethod("spigot", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final NoSuchMethodException e) {
            return false;
        }
    }
    
    static void sendComponent(final Iterable<? extends CommandSender> viewers, final Component component) {
        final List<CommandSender> list = new ArrayList<CommandSender>();
        Iterables.addAll((Collection)list, (Iterable)viewers);
        final Iterator<Adapter> it = TextAdapter0.ADAPTERS.iterator();
        while (it.hasNext() && !list.isEmpty()) {
            final Adapter adapter = it.next();
            adapter.sendComponent(list, component);
        }
    }
    
    static {
        ADAPTERS = pickAdapters();
    }
}
