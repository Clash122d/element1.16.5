// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.adapter.bukkit;

import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.Iterables;
import java.util.LinkedList;
import com.sk89q.worldedit.util.formatting.text.Component;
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
            final Class<?> spigot = Player.class.getMethod("spigot", (Class<?>[])new Class[0]).getReturnType();
            spigot.getMethod("sendMessage", Class.forName("net.md_5.bungee.api.ChatMessageType"), Class.forName("net.md_5.bungee.api.chat.BaseComponent"));
            return true;
        }
        catch (final NoSuchMethodException | ClassNotFoundException e) {
            return false;
        }
    }
    
    static void sendComponent(final Iterable<? extends CommandSender> viewers, final Component component, final boolean actionBar) {
        final List<CommandSender> list = new LinkedList<CommandSender>();
        Iterables.addAll((Collection)list, (Iterable)viewers);
        final Iterator<Adapter> it = TextAdapter0.ADAPTERS.iterator();
        while (it.hasNext() && !list.isEmpty()) {
            final Adapter adapter = it.next();
            if (actionBar) {
                adapter.sendActionBar(list, component);
            }
            else {
                adapter.sendMessage(list, component);
            }
        }
    }
    
    static {
        ADAPTERS = pickAdapters();
    }
}
