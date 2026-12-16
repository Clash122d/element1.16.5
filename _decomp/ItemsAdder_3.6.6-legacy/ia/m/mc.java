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
import org.bukkit.craftbukkit.v1_20_R1.entity.CraftPlayer;
import io.netty.channel.ChannelHandlerContext;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.PacketDataSerializer;

@iS(type = mr.class, version = Version.v1_20_R1)
public class mC implements mr<PacketDataSerializer, Packet<?>, Entity>
{
    private static final boolean LL;
    static Field LJ;
    private static final Field LM;
    
    public ChannelHandlerContext aZ(final Player player) {
        final PlayerConnection c = ((CraftPlayer)player).getHandle().c;
        if (!c.isDisconnected()) {
            ChannelHandlerContext context = mC.Lr.get(player);
            if (context == null) {
                try {
                    context = ((NetworkManager)mC.LJ.get(c)).m.pipeline().context("encoder");
                    mC.Lr.put(player, context);
                }
                catch (final IllegalAccessException ex) {
                    ru.a("Failed to read player connection field. Some features might not work correctly!", ex);
                }
            }
            return context;
        }
        return null;
    }
    
    public void a(final Player player, final PacketDataSerializer packetDataSerializer) {
        final ChannelHandlerContext az = this.aZ(player);
        if (az != null) {
            if (R.dm) {
                sx.a(az, packetDataSerializer);
            }
            else {
                az.writeAndFlush((Object)packetDataSerializer);
            }
        }
    }
    
    @Override
    public void aY(final Player player) {
        super.aY(player);
        final PlayerConnection c = ((CraftPlayer)player).getHandle().c;
        if (!c.isDisconnected()) {
            try {
                final NetworkManager networkManager = (NetworkManager)mC.LJ.get(c);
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
        final PlayerConnection c = ((CraftPlayer)key).getHandle().c;
        if (!c.isDisconnected()) {
            ChannelPipeline pipeline = null;
            if (!mC.Ls.containsKey(key)) {
                try {
                    pipeline = ((NetworkManager)mC.LJ.get(c)).m.pipeline();
                    mC.Ls.put(key, pipeline);
                }
                catch (final IllegalAccessException ex) {
                    ru.a("Failed to read player connection field. Some features might not work correctly!", ex);
                }
            }
            else {
                pipeline = mC.Ls.get(key);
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
        if (mC.LL && entity.tracker != null) {
            entity.tracker.b((Packet)packet);
            return;
        }
        ((ChunkProviderServer)entity.dI().J()).a.a(entity, (Packet)packet);
        if (entity instanceof final EntityPlayer entityPlayer) {
            if (!entityPlayer.c.isDisconnected()) {
                entityPlayer.c.a((Packet)packet);
            }
        }
    }
    
    @Override
    public void c(final Object o, final Object o2) {
        if (mC.LM == null) {
            return;
        }
        iV.a(mC.LM, o, Holder.a(o2));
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
        LL = (iV.b(Entity.class, PlayerChunkMap$EntityTracker.class) != null);
        mC.LJ = iV.b(PlayerConnection.class, NetworkManager.class);
        LM = iV.b(PacketPlayOutNamedSoundEffect.class, Holder.class);
    }
}
