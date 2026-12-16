// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.messageannouncer.compatibility;

import java.util.Iterator;
import java.util.List;
import net.minecraft.server.v1_16_R1.Packet;
import org.bukkit.craftbukkit.v1_16_R1.entity.CraftPlayer;
import net.minecraft.server.v1_16_R1.PacketPlayOutChat;
import net.minecraft.server.v1_16_R1.ChatMessageType;
import net.minecraft.server.v1_16_R1.IChatBaseComponent;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class Announcer_1_16_R1 implements Announcer
{
    @Override
    public void send(final Player p, final String json) {
        try {
            final IChatBaseComponent icbc = (IChatBaseComponent)IChatBaseComponent.ChatSerializer.a(ChatColor.translateAlternateColorCodes('&', json));
            final PacketPlayOutChat chat = new PacketPlayOutChat(icbc, ChatMessageType.CHAT, p.getUniqueId());
            ((CraftPlayer)p).getHandle().playerConnection.sendPacket((Packet)chat);
        }
        catch (final Exception e) {
            System.out.println(("[MessageAnnouncer] There was an error sending the following message to: " + p != null) ? p.getName() : "unknown player");
            System.out.println(("[MessageAnnouncer] Message: " + json != null) ? json : "null");
            System.out.println(("[MessageAnnouncer] Reason: " + e.getMessage() != null) ? e.getMessage() : "unknown error");
        }
    }
    
    @Override
    public void send(final Player p, final List<String> json) {
        if (json == null || json.isEmpty()) {
            return;
        }
        final String first = json.get(0);
        try {
            final IChatBaseComponent icbc = (IChatBaseComponent)IChatBaseComponent.ChatSerializer.a(ChatColor.translateAlternateColorCodes('&', first));
            for (final String line : json) {
                if (line != null && !line.isEmpty()) {
                    if (line.equals(first)) {
                        continue;
                    }
                    icbc.getSiblings().add(IChatBaseComponent.ChatSerializer.a(ChatColor.translateAlternateColorCodes('&', line)));
                }
            }
            final PacketPlayOutChat chat = new PacketPlayOutChat(icbc, ChatMessageType.CHAT, p.getUniqueId());
            ((CraftPlayer)p).getHandle().playerConnection.sendPacket((Packet)chat);
        }
        catch (final Exception e) {
            System.out.println(("[MessageAnnouncer] There was an error sending the following message to: " + p != null) ? p.getName() : "unknown player");
            System.out.println(("[MessageAnnouncer] Message: " + json != null) ? json.toString() : "null");
            System.out.println(("[MessageAnnouncer] Reason: " + e.getMessage() != null) ? e.getMessage() : "unknown error");
        }
    }
}
