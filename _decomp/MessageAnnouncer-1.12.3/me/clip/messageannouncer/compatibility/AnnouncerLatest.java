// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.messageannouncer.compatibility;

import java.util.stream.Stream;
import java.util.Arrays;
import java.util.function.Function;
import java.util.List;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.chat.ComponentSerializer;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import me.clip.messageannouncer.MessageAnnouncer;

public class AnnouncerLatest implements Announcer
{
    private final MessageAnnouncer plugin;
    
    public AnnouncerLatest(final MessageAnnouncer plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void send(final Player p, final String json) {
        final BaseComponent[] component = ComponentSerializer.parse(ChatColor.translateAlternateColorCodes('&', json));
        p.spigot().sendMessage(component);
    }
    
    @Override
    public void send(final Player p, final List<String> json) {
        if (json != null && !json.isEmpty()) {
            p.spigot().sendMessage((BaseComponent[])json.stream().map(string -> ChatColor.translateAlternateColorCodes('&', string)).map((Function<? super Object, ?>)ComponentSerializer::parse).flatMap((Function<? super Object, ? extends Stream<?>>)Arrays::stream).toArray(BaseComponent[]::new));
        }
    }
}
