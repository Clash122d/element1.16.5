// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.protocol;

import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import net.kyori.adventure.text.Component;
import java.util.Optional;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.HashMap;

public final class OpenedWindowService
{
    private static HashMap<UUID, OpenedWindow> windows;
    
    public static Optional<OpenedWindow> getWindow(final Player player) {
        return Optional.ofNullable(OpenedWindowService.windows.get(player.getUniqueId()));
    }
    
    public static void setInventoryTitle(final Player player, final Component title) {
        getWindow(player).ifPresent(window -> {
            final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.OPEN_WINDOW);
            packet.getIntegers().write(0, (Object)window.id());
            packet.getModifier().write(1, window.type());
            packet.getChatComponents().write(0, (Object)WrappedChatComponent.fromJson((String)GsonComponentSerializer.gson().serialize(title)));
            ProtocolLibrary.getProtocolManager().sendServerPacket(player, packet);
        });
    }
    
    static void handleOpen(final Player player, final Integer windowID, final Object type) {
        final UUID uuid = player.getUniqueId();
        OpenedWindowService.windows.put(uuid, new OpenedWindow(windowID, type));
    }
    
    static void handleClose(final Player player, final int windowID) {
        getWindow(player).ifPresent(openedWindow -> {
            if (openedWindow.id() == windowID) {
                final UUID uuid = player.getUniqueId();
                OpenedWindowService.windows.remove(uuid);
            }
        });
    }
    
    private OpenedWindowService() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        OpenedWindowService.windows = new HashMap<UUID, OpenedWindow>();
    }
}
