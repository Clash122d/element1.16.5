// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import org.bukkit.Bukkit;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import com.google.common.base.Strings;
import com.comphenix.protocol.wrappers.EnumWrappers;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import java.util.ArrayList;
import com.comphenix.protocol.events.PacketContainer;
import java.util.List;
import com.comphenix.protocol.ProtocolManager;
import java.util.UUID;

public final class ChatExtensions
{
    private static final UUID SERVER_UUID;
    private final ProtocolManager manager;
    
    public ChatExtensions(final ProtocolManager manager) {
        this.manager = manager;
    }
    
    public static List<PacketContainer> createChatPackets(final String message) {
        final List<PacketContainer> packets = new ArrayList<PacketContainer>();
        final WrappedChatComponent[] fromChatMessage;
        final WrappedChatComponent[] components = fromChatMessage = WrappedChatComponent.fromChatMessage(message);
        for (final WrappedChatComponent component : fromChatMessage) {
            PacketContainer packet;
            if (MinecraftVersion.WILD_UPDATE.atOrAbove()) {
                packet = new PacketContainer(PacketType.Play.Server.SYSTEM_CHAT);
                packet.getChatComponents().write(0, component);
                packet.getBooleans().write(0, false);
            }
            else {
                packet = new PacketContainer(PacketType.Play.Server.CHAT);
                packet.getChatComponents().write(0, component);
                packet.getChatTypes().writeSafely(0, EnumWrappers.ChatType.SYSTEM);
                packet.getBytes().writeSafely(0, (Byte)1);
                packet.getUUIDs().writeSafely(0, ChatExtensions.SERVER_UUID);
            }
            packets.add(packet);
        }
        return packets;
    }
    
    public static String[] toFlowerBox(final String[] message, final String marginChar, final int marginWidth, final int marginHeight) {
        final String[] output = new String[message.length + marginHeight * 2];
        final int width = getMaximumLength(message);
        final String topButtomMargin = Strings.repeat(marginChar, width + marginWidth * 2);
        final String leftRightMargin = Strings.repeat(marginChar, marginWidth);
        for (int i = 0; i < message.length; ++i) {
            output[i + marginHeight] = leftRightMargin + Strings.padEnd(message[i], width, ' ') + leftRightMargin;
        }
        for (int i = 0; i < marginHeight; ++i) {
            output[i] = topButtomMargin;
            output[output.length - i - 1] = topButtomMargin;
        }
        return output;
    }
    
    private static int getMaximumLength(final String[] lines) {
        int current = 0;
        for (final String line : lines) {
            if (current < line.length()) {
                current = line.length();
            }
        }
        return current;
    }
    
    public void sendMessageSilently(final CommandSender receiver, final String message) {
        if (receiver == null) {
            throw new IllegalArgumentException("receiver cannot be NULL.");
        }
        if (message == null) {
            throw new IllegalArgumentException("message cannot be NULL.");
        }
        if (receiver instanceof Player) {
            this.sendMessageSilently((Player)receiver, message);
        }
        else {
            receiver.sendMessage(message);
        }
    }
    
    private void sendMessageSilently(final Player player, final String message) {
        for (final PacketContainer packet : createChatPackets(message)) {
            this.manager.sendServerPacket(player, packet, false);
        }
    }
    
    public void broadcastMessageSilently(final String message, final String permission) {
        if (message == null) {
            throw new IllegalArgumentException("message cannot be NULL.");
        }
        for (final Player player : Bukkit.getOnlinePlayers()) {
            if (permission == null || player.hasPermission(permission)) {
                this.sendMessageSilently(player, message);
            }
        }
    }
    
    static {
        SERVER_UUID = new UUID(0L, 0L);
    }
}
