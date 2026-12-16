// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.network.protocol.game.PacketPlayOutNamedSoundEffect;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import io.netty.channel.ChannelPipeline;
import java.util.Iterator;
import net.minecraft.server.network.PlayerConnection;
import io.netty.channel.ChannelHandlerContext;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.PacketDataSerializer;

@iS(type = mr.class, version = Version.v1_17_R1)
public class mx implements mr<PacketDataSerializer, Packet<?>, Entity>
{
    private static final Field LE;
    
    public void a(final Player player, final PacketDataSerializer packetDataSerializer) {
        final PlayerConnection b = ((CraftPlayer)player).getHandle().b;
        if (b.a != null && b.a.isConnected()) {
            ChannelHandlerContext context = mx.Lr.get(player);
            if (context == null) {
                context = b.a.k.pipeline().context("encoder");
                mx.Lr.put(player, context);
            }
            if (context != null) {
                if (R.dm) {
                    sx.a(context, packetDataSerializer);
                }
                else {
                    context.writeAndFlush((Object)packetDataSerializer);
                }
            }
        }
    }
    
    @Override
    public void aY(final Player player) {
        super.aY(player);
        final PlayerConnection b = ((CraftPlayer)player).getHandle().b;
        if (b.a != null && b.a.isConnected()) {
            final Iterator iterator = b.a.k.pipeline().names().iterator();
            while (iterator.hasNext()) {
                sx.a(b.a.k.pipeline().context((String)iterator.next()));
            }
        }
    }
    
    public void b(final Player key, final Packet<?> packet) {
        final PlayerConnection b = ((CraftPlayer)key).getHandle().b;
        if (!b.isDisconnected()) {
            ChannelPipeline pipeline;
            if (!mx.Ls.containsKey(key)) {
                pipeline = b.a.k.pipeline();
                mx.Ls.put(key, pipeline);
            }
            else {
                pipeline = mx.Ls.get(key);
            }
            if (pipeline != null) {
                pipeline.writeAndFlush((Object)packet);
            }
        }
    }
    
    public Packet<?> P(final int n) {
        return (Packet<?>)new PacketPlayOutEntityDestroy(new int[] { n });
    }
    
    public void a(final Entity entity, final Packet<?> packet) {
        ((ChunkProviderServer)entity.t.getChunkProvider()).a.broadcast(entity, (Packet)packet);
        if (entity instanceof EntityPlayer) {
            final EntityPlayer entityPlayer = (EntityPlayer)entity;
            if (!entityPlayer.b.isDisconnected()) {
                entityPlayer.b.sendPacket((Packet)packet);
            }
        }
    }
    
    @Override
    public void c(final Object o, final Object o2) {
        if (mx.LE == null) {
            return;
        }
        iV.a(mx.LE, o, o2);
    }
    
    @Override
    public Object bT(final String s) {
        return new SoundEffect(new MinecraftKey(s));
    }
    
    @Override
    public String g(final Object o) {
        return ((PacketPlayOutNamedSoundEffect)o).b().a().toString();
    }
    
    static {
        LE = iV.b(PacketPlayOutNamedSoundEffect.class, SoundEffect.class);
    }
}
