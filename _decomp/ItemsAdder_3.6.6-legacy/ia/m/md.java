// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.network.ServerCommonPacketListenerImpl;
import net.minecraft.server.level.PlayerChunkMap$EntityTracker;
import net.minecraft.network.protocol.game.PacketPlayOutRemoveEntityEffect;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEffect;
import net.minecraft.world.effect.MobEffect;
import org.bukkit.craftbukkit.v1_20_R2.potion.CraftPotionEffectType;
import org.bukkit.potion.PotionEffectType;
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
import org.bukkit.craftbukkit.v1_20_R2.entity.CraftPlayer;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.PacketDataSerializer;

@iS(type = mr.class, version = Version.v1_20_R2)
public class mD implements mr<PacketDataSerializer, Packet<?>, Entity>
{
    private static final boolean LN;
    static Field LJ;
    private static final Field LO;
    
    public void a(final Player player, final PacketDataSerializer packetDataSerializer) {
        final PlayerConnection c = ((CraftPlayer)player).getHandle().c;
        if (!c.isDisconnected()) {
            ChannelHandlerContext context = mD.Lr.get(player);
            if (context == null) {
                try {
                    context = ((NetworkManager)mD.LJ.get(c)).n.pipeline().context("encoder");
                    mD.Lr.put(player, context);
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
        final PlayerConnection c = ((CraftPlayer)player).getHandle().c;
        if (!c.isDisconnected()) {
            try {
                final NetworkManager networkManager = (NetworkManager)mD.LJ.get(c);
                final Iterator iterator = networkManager.n.pipeline().names().iterator();
                while (iterator.hasNext()) {
                    sx.a(networkManager.n.pipeline().context((String)iterator.next()));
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
            if (!mD.Ls.containsKey(key)) {
                try {
                    pipeline = ((NetworkManager)mD.LJ.get(c)).n.pipeline();
                    mD.Ls.put(key, pipeline);
                }
                catch (final IllegalAccessException ex) {
                    ru.a("Failed to read player connection field. Some features might not work correctly!", ex);
                }
            }
            else {
                pipeline = mD.Ls.get(key);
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
        if (mD.LN && entity.tracker != null) {
            entity.tracker.b((Packet)packet);
            return;
        }
        ((ChunkProviderServer)entity.dL().J()).a.a(entity, (Packet)packet);
        if (entity instanceof final EntityPlayer entityPlayer) {
            if (!entityPlayer.c.isDisconnected()) {
                entityPlayer.c.b((Packet)packet);
            }
        }
    }
    
    @Override
    public void c(final Object o, final Object o2) {
        if (mD.LO == null) {
            return;
        }
        iV.a(mD.LO, o, Holder.a(o2));
    }
    
    @Override
    public Object bT(final String s) {
        return SoundEffect.a(new MinecraftKey(s));
    }
    
    @Override
    public String g(final Object o) {
        return ((SoundEffect)((PacketPlayOutNamedSoundEffect)o).a().a()).a().toString();
    }
    
    @Override
    public void a(final Player player, final PotionEffectType potionEffectType, final byte b, final int n, final boolean b2, final int n2) {
        this.b(player, (Packet<?>)new PacketPlayOutEntityEffect(n2, new MobEffect(CraftPotionEffectType.bukkitToMinecraft(potionEffectType), n, (int)b, false, false)));
    }
    
    @Override
    public void a(final Player player, final PotionEffectType potionEffectType) {
        this.b(player, (Packet<?>)new PacketPlayOutRemoveEntityEffect(player.getEntityId(), CraftPotionEffectType.bukkitToMinecraft(potionEffectType)));
    }
    
    static {
        LN = (iV.b(Entity.class, PlayerChunkMap$EntityTracker.class) != null);
        mD.LJ = iV.b(ServerCommonPacketListenerImpl.class, NetworkManager.class);
        LO = iV.b(PacketPlayOutNamedSoundEffect.class, Holder.class);
    }
}
