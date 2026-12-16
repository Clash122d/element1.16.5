// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.level.PlayerChunkMap$EntityTracker;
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
import net.minecraft.network.NetworkManager;
import io.netty.channel.ChannelHandlerContext;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.PacketDataSerializer;

@iS(type = mr.class, version = Version.v1_19_R3)
public class mB implements mr<PacketDataSerializer, Packet<?>, Entity>
{
    private static final boolean LI;
    static Field LJ;
    private static final Field LK;
    
    public void a(final Player player, final PacketDataSerializer packetDataSerializer) {
        final PlayerConnection b = ((CraftPlayer)player).getHandle().b;
        if (!b.isDisconnected()) {
            ChannelHandlerContext context = mB.Lr.get(player);
            if (context == null) {
                try {
                    context = ((NetworkManager)mB.LJ.get(b)).m.pipeline().context("encoder");
                    mB.Lr.put(player, context);
                }
                catch (final IllegalAccessException ex) {
                    ru.a("Failed to read player connection field. Some features might not work correctly!", ex);
                }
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
        if (!b.isDisconnected()) {
            try {
                final NetworkManager networkManager = (NetworkManager)mB.LJ.get(b);
                final Iterator iterator = networkManager.m.pipeline().names().iterator();
                while (iterator.hasNext()) {
                    sx.a(networkManager.m.pipeline().context((String)iterator.next()));
                }
            }
            catch (final IllegalAccessException ex) {
                ru.a("Failed to read player connection field. Some features might not work correctly!", ex);
            }
        }
    }
    
    public void b(final Player key, final Packet<?> packet) {
        final PlayerConnection b = ((CraftPlayer)key).getHandle().b;
        if (!b.isDisconnected()) {
            ChannelPipeline pipeline = null;
            if (!mB.Ls.containsKey(key)) {
                try {
                    pipeline = ((NetworkManager)mB.LJ.get(b)).m.pipeline();
                    mB.Ls.put(key, pipeline);
                }
                catch (final IllegalAccessException ex) {
                    ru.a("Failed to read player connection field. Some features might not work correctly!", ex);
                }
            }
            else {
                pipeline = mB.Ls.get(key);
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
        if (mB.LI && entity.tracker != null) {
            entity.tracker.b((Packet)packet);
            return;
        }
        ((ChunkProviderServer)entity.Y().I()).a.a(entity, (Packet)packet);
        if (entity instanceof final EntityPlayer entityPlayer) {
            if (!entityPlayer.b.isDisconnected()) {
                entityPlayer.b.a((Packet)packet);
            }
        }
    }
    
    @Override
    public void c(final Object o, final Object o2) {
        if (mB.LK == null) {
            return;
        }
        iV.a(mB.LK, o, Holder.a(o2));
    }
    
    @Override
    public Object bT(final String s) {
        return SoundEffect.a(new MinecraftKey(s));
    }
    
    @Override
    public String g(final Object o) {
        return ((SoundEffect)((PacketPlayOutNamedSoundEffect)o).a().a()).a().toString();
    }
    
    static {
        LI = (iV.b(Entity.class, PlayerChunkMap$EntityTracker.class) != null);
        mB.LJ = iV.b(PlayerConnection.class, NetworkManager.class);
        LK = iV.b(PacketPlayOutNamedSoundEffect.class, Holder.class);
    }
}
