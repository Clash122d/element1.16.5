// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import net.minecraft.server.v1_15_R1.EntityLiving;
import net.minecraft.server.v1_15_R1.DataWatcher$Item;
import java.util.List;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Projectile;
import net.minecraft.server.v1_15_R1.PacketPlayOutEntityDestroy;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftMob;
import org.bukkit.entity.Mob;
import net.minecraft.server.v1_15_R1.AxisAlignedBB;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftLivingEntity;
import org.bukkit.entity.LivingEntity;
import java.util.Iterator;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.entity.Player;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.entity.EntityType;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftEntity;
import net.minecraft.server.v1_15_R1.EntitySize;
import net.minecraft.server.v1_15_R1.Entity;
import net.minecraft.server.v1_15_R1.DataWatcherObject;
import java.lang.reflect.Field;
import lonelibs.dev.lone.fastnbt.nms.Version;

@iS(type = kN.class, version = Version.v1_15_R1)
public class kO implements kN
{
    Field KF;
    DataWatcherObject<Byte> KG;
    
    public kO() {
        this.KF = iV.b(Entity.class, EntitySize.class);
        this.KG = (DataWatcherObject<Byte>)iV.a(Entity.class, DataWatcherObject.class, 0);
    }
    
    @Override
    public void a(final org.bukkit.entity.Entity entity, final float yaw) {
        if (((CraftEntity)entity).getHandle().yaw == yaw) {
            return;
        }
        ((CraftEntity)entity).getHandle().yaw = yaw;
        if (entity.getType() != EntityType.ARMOR_STAND) {
            final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType$Play$Server.ENTITY_HEAD_ROTATION);
            packet.getIntegers().write(0, (Object)entity.getEntityId());
            packet.getBytes().write(0, (Object)(byte)(yaw * 256.0f / 360.0f));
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
        return ((CraftEntity)entity).getHandle().pitch;
    }
    
    @Override
    public float P(final org.bukkit.entity.Entity entity) {
        if (entity instanceof LivingEntity) {
            return ((CraftLivingEntity)entity).getHandle().aI;
        }
        return ((CraftEntity)entity).getHandle().getHeadRotation();
    }
    
    @Override
    public void c(final org.bukkit.entity.Entity entity, final float n) {
        ((CraftEntity)entity).getHandle().l(n);
    }
    
    @Override
    public void e(final org.bukkit.entity.Entity entity, final boolean invisible) {
        ((CraftEntity)entity).getHandle().setInvisible(invisible);
    }
    
    @Override
    public void Q(final org.bukkit.entity.Entity entity) {
    }
    
    @Override
    public void b(final org.bukkit.entity.Entity entity, final float h) {
        ((CraftEntity)entity).getHandle().H = h;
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
    public void a(final org.bukkit.entity.Entity entity, final double n, final double n2, final double n3, final float n4, final float n5, final boolean b) {
        ((CraftEntity)entity).getHandle().setLocation(n, n2, n3, n4, n5);
    }
    
    @Override
    public void b(final org.bukkit.entity.Entity entity, final double n, final double n2, final double n3) {
        ((CraftEntity)entity).getHandle().setPositionRaw(n, n2, n3);
    }
    
    @Override
    public void a(final org.bukkit.entity.Entity entity, final Object o) {
    }
    
    @Override
    public Object R(final org.bukkit.entity.Entity entity) {
        return null;
    }
    
    @Override
    public void S(final org.bukkit.entity.Entity entity) {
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
            final EntitySize entitySize = new EntitySize(n, n2, true);
            final Entity handle = ((CraftEntity)entity).getHandle();
            iV.a(this.KF, handle, entitySize);
            handle.a(this.b(handle.locX(), handle.locY(), handle.locZ(), n, n2));
            return;
        }
        throw new RuntimeException("Can't set entity dimensions");
    }
    
    public AxisAlignedBB b(final double n, final double n2, final double n3, final float n4, final float n5) {
        final float n6 = n4 / 2.0f;
        return new AxisAlignedBB(n - n6, n2, n3 - n6, n + n6, n2 + n5, n3 + n6);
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
        return null;
    }
    
    @Override
    public void a(final org.bukkit.entity.Entity entity, final byte b) {
        final Entity handle = ((CraftEntity)entity).getHandle();
        handle.getWorld().broadcastEntityEffect(handle, b);
    }
    
    @Override
    public int F(final Location location) {
        return 0;
    }
    
    @Override
    public void a(final PacketEvent packetEvent, final boolean b) {
        final PacketContainer packet = packetEvent.getPacket();
        final EntityLiving handle = ((CraftLivingEntity)packet.getEntityModifier(packetEvent.getPlayer().getWorld()).read(0)).getHandle();
        final List list = (List)packet.getModifier().read(1);
        final DataWatcher$Item dataWatcher$Item = new DataWatcher$Item((DataWatcherObject)this.KG, (Object)this.a(b, (byte)handle.getDataWatcher().get((DataWatcherObject)this.KG), 5));
        for (int i = 0; i < list.size(); ++i) {
            if (((DataWatcher$Item)list.get(i)).a() == this.KG) {
                list.set(i, dataWatcher$Item);
                return;
            }
        }
        list.add(dataWatcher$Item);
    }
    
    @Override
    public void c(final LivingEntity livingEntity, final boolean b) {
        final EntityLiving handle = ((CraftLivingEntity)livingEntity).getHandle();
        final ArrayList list = new ArrayList();
        list.add(new DataWatcher$Item((DataWatcherObject)this.KG, (Object)this.a(b, (byte)handle.getDataWatcher().get((DataWatcherObject)this.KG), 5)));
        final PacketContainer packetContainer = new PacketContainer(PacketType$Play$Server.ENTITY_METADATA);
        packetContainer.getModifier().write(0, (Object)livingEntity.getEntityId());
        packetContainer.getModifier().write(1, (Object)list);
        ms.kG().b(handle, packetContainer.getHandle());
    }
    
    private byte a(final boolean b, final byte b2, final int n) {
        if (b) {
            return (byte)(b2 | 1 << n);
        }
        return (byte)(b2 & ~(1 << n));
    }
}
