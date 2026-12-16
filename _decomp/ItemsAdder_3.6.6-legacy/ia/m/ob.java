// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.World;
import org.bukkit.entity.Player;
import net.minecraft.network.PacketDataSerializer;
import io.netty.buffer.Unpooled;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType$Play$Server;
import net.minecraft.server.network.PlayerConnection;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import java.util.List;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.craftbukkit.v1_17_R1.util.CraftMagicNumbers;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import org.bukkit.Location;
import net.minecraft.world.entity.item.EntityFallingBlock;
import java.lang.reflect.Constructor;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = oA.class, version = Version.v1_17_R1)
public class oB extends oA
{
    private static final Constructor<EntityFallingBlock> NS;
    private EntityFallingBlock NT;
    
    public oB(final Location location) {
        this.NR = new rO(location.getX(), location.getY() + 0.35, location.getZ());
        try {
            (this.NT = oB.NS.newInstance(((CraftWorld)location.getWorld()).getHandle(), this.NR.Uo, this.NR.Up, this.NR.z, CraftMagicNumbers.getBlock(Material.BARRIER).getBlockData())).setNoGravity(true);
        }
        catch (final NullPointerException | InstantiationException | IllegalAccessException | InvocationTargetException ex) {
            ru.dU("Failed to get constructor for shadow.");
            ((Throwable)ex).printStackTrace();
        }
    }
    
    @Override
    public void m(final List<ah> list) {
        final Packet packet = this.NT.getPacket();
        final PacketPlayOutEntityMetadata packetPlayOutEntityMetadata = new PacketPlayOutEntityMetadata(this.NT.getId(), this.NT.getDataWatcher(), true);
        for (int i = 0; i < list.size(); ++i) {
            final ah ah = list.get(i);
            if (ah.br()) {
                this.a(ah.fb, (Packet<?>)packet);
                this.a(ah.fb, (Packet<?>)packetPlayOutEntityMetadata);
            }
        }
    }
    
    @Override
    public void n(final List<ah> list) {
        final PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(new int[] { this.NT.getId() });
        for (int i = 0; i < list.size(); ++i) {
            final PlayerConnection b = ((CraftPlayer)list.get(i).fb).getHandle().b;
            if (b != null) {
                ((ServerPlayerConnection)b).sendPacket((Packet)packetPlayOutEntityDestroy);
            }
        }
    }
    
    @Override
    public void a(final double d, final double n, final double d2, final List<ah> list) {
        if (d == this.NR.Uo && n == this.NR.Up && d2 == this.NR.z) {
            return;
        }
        this.NR.g(d, n, d2);
        for (int i = 0; i < list.size(); ++i) {
            final ah ah = list.get(i);
            if (ah.br() && ah.bt()) {
                if (!R.dk) {
                    if (this.NQ == null) {
                        this.NQ = new PacketContainer(PacketType$Play$Server.ENTITY_TELEPORT);
                        this.NQ.getModifier().write(0, (Object)this.NT.getId());
                    }
                    this.NQ.getModifier().write(1, (Object)d);
                    this.NQ.getModifier().write(2, (Object)(n + 0.35));
                    this.NQ.getModifier().write(3, (Object)d2);
                    this.a(ah.fb, this.NQ);
                }
                else {
                    final PacketDataSerializer packetDataSerializer = new PacketDataSerializer(Unpooled.buffer(30));
                    packetDataSerializer.writeByte(mt.Lx);
                    packetDataSerializer.d(this.NT.getId());
                    packetDataSerializer.writeDouble(d);
                    packetDataSerializer.writeDouble(n + 0.35);
                    packetDataSerializer.writeDouble(d2);
                    packetDataSerializer.writeByte(0);
                    packetDataSerializer.writeByte(0);
                    packetDataSerializer.writeBoolean(false);
                    ms.c(ah.fb, packetDataSerializer);
                }
            }
        }
    }
    
    public void a(final Player player, final Packet<?> packet) {
        final PlayerConnection b = ((CraftPlayer)player).getHandle().b;
        if (b != null) {
            ((ServerPlayerConnection)b).sendPacket((Packet)packet);
        }
    }
    
    static {
        NS = iV.b(EntityFallingBlock.class, World.class, Double.TYPE, Double.TYPE, Double.TYPE, IBlockData.class);
    }
}
