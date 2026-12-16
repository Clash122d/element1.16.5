// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.network.protocol.game.PacketPlayOutNamedSoundEffect;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.Holder;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import io.netty.channel.ChannelPipeline;
import java.util.Iterator;
import net.minecraft.server.network.PlayerConnection;
import io.netty.channel.ChannelHandlerContext;
import org.bukkit.craftbukkit.v1_19_R2.entity.CraftPlayer;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.PacketDataSerializer;

@iS(type = mr.class, version = Version.v1_19_R2)
public class mA implements mr<PacketDataSerializer, Packet<?>, Entity>
{
    private static final Field LH;
    
    public void a(final Player player, final PacketDataSerializer packetDataSerializer) {
        final PlayerConnection b = ((CraftPlayer)player).getHandle().b;
        if (b.b != null && b.b.h()) {
            ChannelHandlerContext context = mA.Lr.get(player);
            if (context == null) {
                context = b.b.m.pipeline().context("encoder");
                mA.Lr.put(player, context);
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
        if (b.b != null && b.b.h()) {
            final Iterator iterator = b.b.m.pipeline().names().iterator();
            while (iterator.hasNext()) {
                sx.a(b.b.m.pipeline().context((String)iterator.next()));
            }
        }
    }
    
    public void b(final Player key, final Packet<?> packet) {
        final PlayerConnection b = ((CraftPlayer)key).getHandle().b;
        if (!b.isDisconnected()) {
            ChannelPipeline pipeline;
            if (!mA.Ls.containsKey(key)) {
                pipeline = b.b.m.pipeline();
                mA.Ls.put(key, pipeline);
            }
            else {
                pipeline = mA.Ls.get(key);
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
        ((ChunkProviderServer)entity.Z().J()).a.a(entity, (Packet)packet);
        if (entity instanceof final EntityPlayer entityPlayer) {
            if (!entityPlayer.b.isDisconnected()) {
                entityPlayer.b.a((Packet)packet);
            }
        }
    }
    
    @Override
    public void c(final Object o, final Object o2) {
        if (mA.LH == null) {
            return;
        }
        iV.a(mA.LH, o, Holder.a(o2));
    }
    
    @Override
    public Object bT(final String s) {
        return SoundEffect.a(new MinecraftKey(s));
    }
    
    @Override
    public String g(final Object o) {
        return ((SoundEffect)((PacketPlayOutNamedSoundEffect)o).b().a()).a().toString();
    }
    
    static {
        LH = iV.b(PacketPlayOutNamedSoundEffect.class, Holder.class);
    }
}
