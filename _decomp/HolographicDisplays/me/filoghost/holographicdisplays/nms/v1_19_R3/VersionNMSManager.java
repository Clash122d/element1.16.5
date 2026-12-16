// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_19_R3;

import net.minecraft.world.entity.Entity;
import io.netty.channel.Channel;
import net.minecraft.server.network.PlayerConnection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import io.netty.channel.ChannelPipeline;
import java.util.function.Consumer;
import io.netty.channel.ChannelHandler;
import me.filoghost.holographicdisplays.nms.common.PacketListener;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.nms.common.entity.ClickableNMSPacketEntity;
import me.filoghost.holographicdisplays.nms.common.entity.ItemNMSPacketEntity;
import me.filoghost.holographicdisplays.nms.common.entity.TextNMSPacketEntity;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import me.filoghost.holographicdisplays.nms.common.FallbackEntityIDGenerator;
import java.util.Objects;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;
import java.util.function.Supplier;
import net.minecraft.network.NetworkManager;
import java.util.concurrent.atomic.AtomicInteger;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.ReflectField;
import me.filoghost.holographicdisplays.nms.common.NMSManager;

public class VersionNMSManager implements NMSManager
{
    private static final ReflectField<AtomicInteger> ENTITY_ID_COUNTER_FIELD;
    private static final ReflectField<NetworkManager> NETWORK_MANAGER_FIELD;
    private final Supplier<Integer> entityIDGenerator;
    
    public VersionNMSManager(final ErrorCollector errorCollector) {
        this.entityIDGenerator = this.getEntityIDGenerator(errorCollector);
        DataWatcherKey.ENTITY_STATUS.getIndex();
    }
    
    private Supplier<Integer> getEntityIDGenerator(final ErrorCollector errorCollector) {
        try {
            final AtomicInteger obj;
            final AtomicInteger nmsEntityIDCounter = obj = VersionNMSManager.ENTITY_ID_COUNTER_FIELD.getStatic();
            Objects.requireNonNull(obj);
            return obj::incrementAndGet;
        }
        catch (final ReflectiveOperationException e) {
            errorCollector.add(e, "Could not get the NMS entity ID generator. There is a small chance of entity ID conflicts, causing client-side issues on single entities.");
            return new FallbackEntityIDGenerator();
        }
    }
    
    private EntityID newEntityID() {
        return new EntityID(this.entityIDGenerator);
    }
    
    @Override
    public TextNMSPacketEntity newTextPacketEntity() {
        return new VersionTextNMSPacketEntity(this.newEntityID());
    }
    
    @Override
    public ItemNMSPacketEntity newItemPacketEntity() {
        return new VersionItemNMSPacketEntity(this.newEntityID(), this.newEntityID());
    }
    
    @Override
    public ClickableNMSPacketEntity newClickablePacketEntity() {
        return new VersionClickableNMSPacketEntity(this.newEntityID());
    }
    
    @Override
    public void injectPacketListener(final Player player, final PacketListener packetListener) {
        this.modifyPipeline(player, pipeline -> {
            final ChannelHandler currentListener = pipeline.get("holographic_displays_listener");
            if (currentListener != null) {
                pipeline.remove("holographic_displays_listener");
            }
            pipeline.addBefore("packet_handler", "holographic_displays_listener", (ChannelHandler)new InboundPacketHandler(player, packetListener));
        });
    }
    
    @Override
    public void uninjectPacketListener(final Player player) {
        this.modifyPipeline(player, pipeline -> {
            final ChannelHandler currentListener = pipeline.get("holographic_displays_listener");
            if (currentListener != null) {
                pipeline.remove("holographic_displays_listener");
            }
        });
    }
    
    private void modifyPipeline(final Player player, final Consumer<ChannelPipeline> pipelineModifierTask) {
        final PlayerConnection playerConnection = ((CraftPlayer)player).getHandle().b;
        NetworkManager networkManager;
        try {
            networkManager = VersionNMSManager.NETWORK_MANAGER_FIELD.get(playerConnection);
        }
        catch (final ReflectiveOperationException e) {
            Log.warning("Unexpected error while modifying the channel pipeline.", e);
            return;
        }
        final Channel channel = networkManager.m;
        channel.eventLoop().execute(() -> {
            if (!(!player.isOnline())) {
                try {
                    pipelineModifierTask.accept(channel.pipeline());
                }
                catch (final Exception e2) {
                    Log.warning("Unexpected error while modifying the channel pipeline.", e2);
                }
            }
        });
    }
    
    static {
        ENTITY_ID_COUNTER_FIELD = ReflectField.lookup(AtomicInteger.class, Entity.class, "d");
        NETWORK_MANAGER_FIELD = ReflectField.lookup(NetworkManager.class, PlayerConnection.class, "h");
    }
}
