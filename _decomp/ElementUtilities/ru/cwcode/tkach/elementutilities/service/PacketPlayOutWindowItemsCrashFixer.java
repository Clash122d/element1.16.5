// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.service;

import ru.cwcode.tkach.minedi.annotation.EventListener;
import com.comphenix.protocol.events.PacketListener;
import java.util.Iterator;
import com.comphenix.protocol.utility.StreamSerializer;
import org.bukkit.event.player.PlayerKickEvent;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.ProtocolLibrary;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;
import org.bukkit.plugin.java.JavaPlugin;
import lombok.Generated;
import java.util.logging.Logger;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class PacketPlayOutWindowItemsCrashFixer
{
    @Generated
    private static final Logger log;
    private static long MAX_PACKET_SIZE;
    JavaPlugin plugin;
    
    @EventListener
    public void init(final BeanConstructedEvent event) {
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(this.plugin, ListenerPriority.LOWEST, new PacketType[] { PacketType.Play.Server.WINDOW_ITEMS }) {
            public void onPacketSending(final PacketEvent event) {
                if (event.getPlayer().hasPermission("packetplayoutwindowitemscrashfixer.bypass")) {
                    return;
                }
                final StreamSerializer serializer = event.getPacket().getByteArraySerializer();
                final List<ItemStack> items = (List<ItemStack>)event.getPacket().getItemListModifier().read(0);
                long size = 0L;
                try {
                    for (final ItemStack item : items) {
                        size += serializer.serializeItemStackToByteArray(item).length;
                        if (size > PacketPlayOutWindowItemsCrashFixer.MAX_PACKET_SIZE) {
                            throw new IllegalStateException("Packet size is greater than max allowed");
                        }
                    }
                }
                catch (final Exception e) {
                    event.getPacket().getItemListModifier().write(0, (Object)List.of());
                    PacketPlayOutWindowItemsCrashFixer.log.warning("%s tries to receive container with too much size at %s (%s)".formatted(event.getPlayer().getName(), event.getPlayer().getLocation().toString(), e.getMessage()));
                    event.getPlayer().kick((Component)Component.text("\u0411\u0430\u0433\u043e\u044e\u0437\u0435\u0440\u0441\u0442\u0432\u043e"), PlayerKickEvent.Cause.ILLEGAL_ACTION);
                }
            }
        });
    }
    
    static {
        log = Logger.getLogger(PacketPlayOutWindowItemsCrashFixer.class.getName());
        PacketPlayOutWindowItemsCrashFixer.MAX_PACKET_SIZE = 2097152L;
    }
}
