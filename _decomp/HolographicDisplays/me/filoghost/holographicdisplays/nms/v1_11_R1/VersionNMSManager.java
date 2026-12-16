// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_11_R1;

import net.minecraft.server.v1_11_R1.Entity;
import io.netty.channel.Channel;
import net.minecraft.server.v1_11_R1.NetworkManager;
import net.minecraft.server.v1_11_R1.PlayerConnection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import org.bukkit.craftbukkit.v1_11_R1.entity.CraftPlayer;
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
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;
import java.util.function.Supplier;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.ReflectField;
import me.filoghost.holographicdisplays.nms.common.NMSManager;

public class VersionNMSManager implements NMSManager
{
    private static final ReflectField<Integer> ENTITY_ID_COUNTER_FIELD;
    private final Supplier<Integer> fallbackEntityIDGenerator;
    private final Supplier<Integer> entityIDGenerator;
    
    public VersionNMSManager(final ErrorCollector errorCollector) {
        this.fallbackEntityIDGenerator = new FallbackEntityIDGenerator();
        this.entityIDGenerator = this.getEntityIDGenerator(errorCollector);
        DataWatcherKey.ENTITY_STATUS.getIndex();
    }
    
    private Supplier<Integer> getEntityIDGenerator(final ErrorCollector errorCollector) {
        try {
            this.testStaticFieldReadWrite(VersionNMSManager.ENTITY_ID_COUNTER_FIELD);
            return () -> {
                try {
                    final int nmsEntityIDCounter = VersionNMSManager.ENTITY_ID_COUNTER_FIELD.getStatic();
                    VersionNMSManager.ENTITY_ID_COUNTER_FIELD.setStatic(nmsEntityIDCounter + 1);
                    return Integer.valueOf(nmsEntityIDCounter);
                }
                catch (final ReflectiveOperationException e2) {
                    return Integer.valueOf(this.fallbackEntityIDGenerator.get());
                }
            };
        }
        catch (final ReflectiveOperationException e) {
            errorCollector.add(e, "Could not get the NMS entity ID generator. There is a small chance of entity ID conflicts, causing client-side issues on single entities.");
            return this.fallbackEntityIDGenerator;
        }
    }
    
    private <T> void testStaticFieldReadWrite(final ReflectField<T> field) throws ReflectiveOperationException {
        final T value = field.getStatic();
        field.setStatic(value);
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
        final PlayerConnection playerConnection = ((CraftPlayer)player).getHandle().playerConnection;
        final NetworkManager networkManager = playerConnection.a();
        final Channel channel = networkManager.channel;
        channel.eventLoop().execute(() -> {
            if (!(!player.isOnline())) {
                try {
                    pipelineModifierTask.accept(channel.pipeline());
                }
                catch (final Exception e) {
                    Log.warning("Unexpected error while modifying the channel pipeline.", e);
                }
            }
        });
    }
    
    static {
        ENTITY_ID_COUNTER_FIELD = ReflectField.lookup(Integer.TYPE, Entity.class, "entityCount");
    }
}
