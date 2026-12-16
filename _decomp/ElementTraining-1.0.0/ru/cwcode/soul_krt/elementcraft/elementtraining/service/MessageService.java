// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.service;

import org.slf4j.LoggerFactory;
import ru.cwcode.tkach.minedi.annotation.EventListener;
import com.comphenix.protocol.events.PacketListener;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.Message;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.wrappers.EnumWrappers;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTraining;
import lombok.Generated;
import org.slf4j.Logger;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class MessageService
{
    @Generated
    private static final Logger log;
    private ElementTraining elementTraining;
    private LevelRunnerService levelRunnerService;
    
    private MessageService() {
    }
    
    public void send(final Player player, final Component message) {
        final ProtocolManager manager = ProtocolLibrary.getProtocolManager();
        final PacketContainer packet = manager.createPacket(PacketType.Play.Server.CHAT);
        final String jsonMessage = (String)GsonComponentSerializer.gson().serialize(message);
        packet.getChatComponents().write(0, (Object)WrappedChatComponent.fromJson(jsonMessage));
        packet.getChatTypes().write(0, (Object)EnumWrappers.ChatType.SYSTEM);
        manager.sendServerPacket(player, packet, false);
    }
    
    public void send(final Player player, final Message message) {
        this.send(player, message.get());
    }
    
    public void send(final Player player, final Message message, final Placeholders placeholders) {
        this.send(player, message.get(placeholders));
    }
    
    @EventListener
    void beanConstructedEvent(final BeanConstructedEvent event) {
        final ProtocolManager manager = ProtocolLibrary.getProtocolManager();
        manager.addPacketListener((PacketListener)new PacketAdapter(this.elementTraining, new PacketType[] { PacketType.Play.Server.CHAT }) {
            public void onPacketSending(final PacketEvent event) {
                final Player player = event.getPlayer();
                final LevelRunner levelRunner = MessageService.this.levelRunnerService.getRunner(player).orElse(null);
                if (levelRunner == null) {
                    return;
                }
                if (!levelRunner.isRegistered()) {
                    return;
                }
                event.setCancelled(true);
            }
        });
    }
    
    static {
        log = LoggerFactory.getLogger((Class)MessageService.class);
    }
}
