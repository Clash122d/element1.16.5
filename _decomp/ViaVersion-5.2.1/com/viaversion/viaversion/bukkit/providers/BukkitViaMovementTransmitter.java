// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.providers;

import io.netty.channel.ChannelHandlerContext;
import org.bukkit.entity.Player;
import com.viaversion.viaversion.util.PipelineUtil;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.MovementTracker;
import org.bukkit.Bukkit;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.bukkit.util.NMSUtil;
import com.viaversion.viaversion.api.Via;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import com.viaversion.viaversion.protocols.v1_8to1_9.provider.MovementTransmitterProvider;

public class BukkitViaMovementTransmitter extends MovementTransmitterProvider
{
    private static boolean USE_NMS;
    private Object idlePacket;
    private Object idlePacket2;
    private Method getHandle;
    private Field connection;
    private Method handleFlying;
    
    public BukkitViaMovementTransmitter() {
        BukkitViaMovementTransmitter.USE_NMS = Via.getConfig().isNMSPlayerTicking();
        Class<?> idlePacketClass;
        try {
            idlePacketClass = NMSUtil.nms("PacketPlayInFlying");
        }
        catch (final ClassNotFoundException e) {
            return;
        }
        try {
            this.idlePacket = idlePacketClass.newInstance();
            this.idlePacket2 = idlePacketClass.newInstance();
            final Field flying = idlePacketClass.getDeclaredField("f");
            flying.setAccessible(true);
            flying.set(this.idlePacket2, true);
        }
        catch (final NoSuchFieldException | InstantiationException | IllegalArgumentException | IllegalAccessException e2) {
            throw new RuntimeException("Couldn't make player idle packet, help!", e2);
        }
        if (BukkitViaMovementTransmitter.USE_NMS) {
            try {
                this.getHandle = NMSUtil.obc("entity.CraftPlayer").getDeclaredMethod("getHandle", (Class<?>[])new Class[0]);
            }
            catch (final NoSuchMethodException | ClassNotFoundException e3) {
                throw new RuntimeException("Couldn't find CraftPlayer", e3);
            }
            try {
                this.connection = NMSUtil.nms("EntityPlayer").getDeclaredField("playerConnection");
            }
            catch (final NoSuchFieldException | ClassNotFoundException e3) {
                throw new RuntimeException("Couldn't find Player Connection", e3);
            }
            try {
                this.handleFlying = NMSUtil.nms("PlayerConnection").getDeclaredMethod("a", idlePacketClass);
            }
            catch (final NoSuchMethodException | ClassNotFoundException e3) {
                throw new RuntimeException("Couldn't find CraftPlayer", e3);
            }
        }
    }
    
    public Object getFlyingPacket() {
        if (this.idlePacket == null) {
            throw new NullPointerException("Could not locate flying packet");
        }
        return this.idlePacket;
    }
    
    public Object getGroundPacket() {
        if (this.idlePacket == null) {
            throw new NullPointerException("Could not locate flying packet");
        }
        return this.idlePacket2;
    }
    
    @Override
    public void sendPlayer(final UserConnection info) {
        if (BukkitViaMovementTransmitter.USE_NMS) {
            final Player player = Bukkit.getPlayer(info.getProtocolInfo().getUuid());
            if (player != null) {
                try {
                    final Object entityPlayer = this.getHandle.invoke(player, new Object[0]);
                    final Object pc = this.connection.get(entityPlayer);
                    if (pc != null) {
                        this.handleFlying.invoke(pc, info.get(MovementTracker.class).isGround() ? this.idlePacket2 : this.idlePacket);
                        info.get(MovementTracker.class).incrementIdlePacket();
                    }
                }
                catch (final IllegalAccessException | InvocationTargetException e) {
                    Via.getPlatform().getLogger().log(Level.WARNING, "Failed to handle idle packet", e);
                }
            }
        }
        else {
            final ChannelHandlerContext context = PipelineUtil.getContextBefore("decoder", info.getChannel().pipeline());
            if (context != null) {
                if (info.get(MovementTracker.class).isGround()) {
                    context.fireChannelRead(this.getGroundPacket());
                }
                else {
                    context.fireChannelRead(this.getFlyingPacket());
                }
                info.get(MovementTracker.class).incrementIdlePacket();
            }
        }
    }
    
    static {
        BukkitViaMovementTransmitter.USE_NMS = true;
    }
}
