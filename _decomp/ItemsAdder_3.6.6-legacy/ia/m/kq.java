// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import net.minecraft.world.entity.projectile.EntityArrow;
import net.minecraft.network.syncher.DataWatcher;
import net.minecraft.network.PacketDataSerializer;
import io.netty.buffer.Unpooled;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.syncher.DataWatcher$Item;
import com.comphenix.protocol.events.PacketEvent;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.network.protocol.game.PacketPlayOutUpdateAttributes;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.server.level.WorldServer;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.monster.EntityShulker;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import org.bukkit.Location;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftArrow;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Projectile;
import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftMob;
import org.bukkit.entity.Mob;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftLivingEntity;
import org.bukkit.entity.LivingEntity;
import java.util.Iterator;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.entity.Player;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.entity.EntityType;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import net.minecraft.world.level.entity.EntityInLevelCallback;
import net.minecraft.world.entity.EntitySize;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.syncher.DataWatcherObject;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = kN.class, version = Version.v1_17_R1)
public class kQ implements kN
{
    Field KF;
    Field KI;
    static Method KJ;
    DataWatcherObject<Byte> KK;
    
    public kQ() {
        this.KF = iV.b(Entity.class, EntitySize.class);
        this.KI = iV.b(Entity.class, EntityInLevelCallback.class);
        this.KK = (DataWatcherObject<Byte>)iV.a(Entity.class, DataWatcherObject.class, 0);
    }
    
    @Override
    public void a(final org.bukkit.entity.Entity entity, final float yRot) {
        if (((CraftEntity)entity).getHandle().getYRot() == yRot) {
            return;
        }
        ((CraftEntity)entity).getHandle().setYRot(yRot);
        if (entity.getType() != EntityType.ARMOR_STAND) {
            final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType$Play$Server.ENTITY_HEAD_ROTATION);
            packet.getIntegers().write(0, (Object)entity.getEntityId());
            packet.getBytes().write(0, (Object)(byte)(yRot * 256.0f / 360.0f));
            final Iterator<Player> iterator = rs.a(entity.getLocation(), 25).iterator();
            while (iterator.hasNext()) {
                ms.a(iterator.next(), packet);
            }
        }
    }
    
    @Override
    public float N(final org.bukkit.entity.Entity entity) {
        return ((CraftEntity)entity).getHandle().getHeadRotation();
    }
    
    @Override
    public float O(final org.bukkit.entity.Entity entity) {
        return ((CraftEntity)entity).getHandle().getXRot();
    }
    
    @Override
    public float P(final org.bukkit.entity.Entity entity) {
        if (entity instanceof LivingEntity) {
            return ((CraftLivingEntity)entity).getHandle().aX;
        }
        return ((CraftEntity)entity).getHandle().getYRot();
    }
    
    @Override
    public void c(final org.bukkit.entity.Entity entity, final float n) {
        ((CraftEntity)entity).getHandle().m(n);
    }
    
    @Override
    public void e(final org.bukkit.entity.Entity entity, final boolean invisible) {
        ((CraftEntity)entity).getHandle().setInvisible(invisible);
    }
    
    @Override
    public void Q(final org.bukkit.entity.Entity entity) {
        final Entity handle = ((CraftEntity)entity).getHandle();
        final PacketPlayOutEntityMetadata packetPlayOutEntityMetadata = new PacketPlayOutEntityMetadata(handle.getId(), handle.getDataWatcher(), false);
        ((ChunkProviderServer)handle.t.getChunkProvider()).a.broadcast(handle, (Packet)packetPlayOutEntityMetadata);
        if (handle instanceof EntityPlayer && ((EntityPlayer)handle).b != null) {
            ((EntityPlayer)handle).b.sendPacket((Packet)packetPlayOutEntityMetadata);
        }
    }
    
    @Override
    public void b(final org.bukkit.entity.Entity entity, final float o) {
        ((CraftEntity)entity).getHandle().O = o;
    }
    
    @Override
    public void a(final org.bukkit.entity.Entity entity, final double n, final double n2, final double n3) {
        ((CraftEntity)entity).getHandle().a(new AxisAlignedBB(entity.getLocation().getX() - n / 2.0, entity.getLocation().getY(), entity.getLocation().getZ() - n3 / 2.0, entity.getLocation().getX() + n / 2.0, entity.getLocation().getY() + n2, entity.getLocation().getZ() + n3 / 2.0));
    }
    
    @Override
    public void b(final org.bukkit.entity.Entity entity, final double n, final double n2, final double n3, final double n4, final double n5, final double n6) {
        ((CraftEntity)entity).getHandle().a(new AxisAlignedBB(n, n3, n5, n2, n4, n6));
    }
    
    @Override
    public void a(final org.bukkit.entity.Entity entity, final double n, final double n2, final double n3, final float headRotation, final float n4, final boolean b) {
        final Entity handle = ((CraftEntity)entity).getHandle();
        if (b) {
            handle.a(EntityInLevelCallback.a);
        }
        handle.setLocation(n, n2, n3, headRotation, n4);
        handle.setHeadRotation(headRotation);
    }
    
    @Override
    public void b(final org.bukkit.entity.Entity entity, final double n, final double n2, final double n3) {
        ((CraftEntity)entity).getHandle().g(n, n2, n3);
    }
    
    @Override
    public void a(final org.bukkit.entity.Entity entity, final Object o) {
        ((CraftEntity)entity).getHandle().a((EntityInLevelCallback)o);
    }
    
    @Override
    public Object R(final org.bukkit.entity.Entity entity) {
        return iV.a(this.KI, ((CraftEntity)entity).getHandle());
    }
    
    @Override
    public void S(final org.bukkit.entity.Entity entity) {
        ((CraftEntity)entity).getHandle().a(EntityInLevelCallback.a);
    }
    
    @Override
    public void a(final Mob mob, final boolean aware) {
        ((CraftMob)mob).getHandle().aware = aware;
    }
    
    @Override
    public boolean a(final Mob mob) {
        return ((CraftMob)mob).getHandle().aware;
    }
    
    @Override
    public void a(final org.bukkit.entity.Entity entity, final float n, final float n2) {
        if (this.KF != null) {
            final Entity handle = ((CraftEntity)entity).getHandle();
            iV.a(this.KF, handle, new EntitySize(n, n2, true));
            handle.b(handle.getPositionVector());
            return;
        }
        throw new RuntimeException("Can't set entity dimensions");
    }
    
    @Override
    public boolean T(final org.bukkit.entity.Entity entity) {
        return entity instanceof CraftMob;
    }
    
    @Override
    public void e(final Player player, final int n) {
        ms.kG().a(player, new PacketPlayOutEntityDestroy(new int[] { n }));
    }
    
    @Override
    public void a(final Player player, final int... array) {
        ms.kG().a(player, new PacketPlayOutEntityDestroy(array));
    }
    
    @Override
    public ItemStack d(final Projectile projectile) {
        if (kQ.KJ == null) {
            return null;
        }
        if (projectile instanceof CraftArrow) {
            final CraftArrow craftArrow = (CraftArrow)projectile;
            try {
                return CraftItemStack.asBukkitCopy((net.minecraft.world.item.ItemStack)kQ.KJ.invoke(craftArrow.getHandle(), new Object[0]));
            }
            catch (final IllegalAccessException | InvocationTargetException ex) {
                ((Throwable)ex).printStackTrace();
            }
        }
        return null;
    }
    
    @Override
    public void a(final org.bukkit.entity.Entity entity, final byte b) {
        final Entity handle = ((CraftEntity)entity).getHandle();
        handle.t.broadcastEntityEffect(handle, b);
    }
    
    @Override
    public int F(final Location location) {
        final WorldServer handle = ((CraftWorld)location.getWorld()).getHandle();
        final EntityShulker entityShulker = new EntityShulker(EntityTypes.ay, (World)handle);
        entityShulker.setPosition(location.getX(), location.getY(), location.getZ());
        entityShulker.setInvisible(true);
        entityShulker.setNoGravity(true);
        entityShulker.setInvulnerable(true);
        entityShulker.setMot(Vec3D.a);
        entityShulker.setGlowingTag(true);
        final PacketPlayOutSpawnEntity packetPlayOutSpawnEntity = new PacketPlayOutSpawnEntity((Entity)entityShulker);
        final PacketPlayOutEntityMetadata packetPlayOutEntityMetadata = new PacketPlayOutEntityMetadata(entityShulker.getId(), entityShulker.getDataWatcher(), true);
        for (final EntityPlayer entityPlayer : handle.getPlayers()) {
            if (entityPlayer.e((Entity)entityShulker) < 128.0f) {
                entityPlayer.b.sendPacket((Packet)packetPlayOutSpawnEntity);
                entityPlayer.b.sendPacket((Packet)packetPlayOutEntityMetadata);
            }
        }
        return entityShulker.getId();
    }
    
    @Override
    public void a(final Player player, final LivingEntity livingEntity) {
        final EntityLiving handle = ((CraftLivingEntity)livingEntity).getHandle();
        handle.getAttributeInstance(GenericAttributes.a).setValue(1.0);
        ms.kG().a(player, new PacketPlayOutUpdateAttributes(handle.getId(), handle.getAttributeMap().b()));
    }
    
    @Override
    public void a(final PacketEvent packetEvent, final boolean b) {
        final PacketContainer packet = packetEvent.getPacket();
        final EntityLiving handle = ((CraftLivingEntity)packet.getEntityModifier(packetEvent.getPlayer().getWorld()).read(0)).getHandle();
        final List b2 = ((PacketPlayOutEntityMetadata)packet.getHandle()).b();
        final DataWatcher$Item dataWatcher$Item = new DataWatcher$Item((DataWatcherObject)this.KK, (Object)this.a(b, (byte)handle.getDataWatcher().get((DataWatcherObject)this.KK), 5));
        for (int i = 0; i < b2.size(); ++i) {
            if (((DataWatcher$Item)b2.get(i)).a() == this.KK) {
                b2.set(i, dataWatcher$Item);
                return;
            }
        }
        b2.add(dataWatcher$Item);
    }
    
    @Override
    public void c(final LivingEntity livingEntity, final boolean b) {
        final EntityLiving handle = ((CraftLivingEntity)livingEntity).getHandle();
        final ArrayList list = new ArrayList();
        list.add(new DataWatcher$Item((DataWatcherObject)this.KK, (Object)this.a(b, (byte)handle.getDataWatcher().get((DataWatcherObject)this.KK), 5)));
        final PacketDataSerializer packetDataSerializer = new PacketDataSerializer(Unpooled.buffer(30));
        packetDataSerializer.d(handle.getId());
        DataWatcher.a((List)list, packetDataSerializer);
        ms.kG().b(handle, new PacketPlayOutEntityMetadata(packetDataSerializer));
    }
    
    private byte a(final boolean b, final byte b2, final int n) {
        if (b) {
            return (byte)(b2 | 1 << n);
        }
        return (byte)(b2 & ~(1 << n));
    }
    
    static {
        kQ.KJ = iV.c(EntityArrow.class, net.minecraft.world.item.ItemStack.class, 0);
        if (kQ.KJ == null) {
            ru.dU("Failed to find AbstractArrow getPickupItem method.");
        }
    }
}
