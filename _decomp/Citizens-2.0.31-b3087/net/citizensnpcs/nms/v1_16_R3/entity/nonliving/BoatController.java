// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity.nonliving;

import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.EnumMoveType;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.Fluid;
import net.minecraft.server.v1_16_R3.IBlockAccess;
import net.minecraft.server.v1_16_R3.TagsFluid;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.MathHelper;
import org.bukkit.util.Vector;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import net.citizensnpcs.nms.v1_16_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityBoat;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import net.citizensnpcs.nms.v1_16_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftBoat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Boat;
import net.citizensnpcs.nms.v1_16_R3.entity.MobEntityController;

public class BoatController extends MobEntityController
{
    public BoatController() {
        super(EntityBoatNPC.class);
    }
    
    public Boat getBukkitEntity() {
        return (Boat)super.getBukkitEntity();
    }
    
    public static class BoatNPC extends CraftBoat implements ForwardingNPCHolder
    {
        public BoatNPC(final EntityBoatNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityBoat)entity);
        }
    }
    
    public static class EntityBoatNPC extends EntityBoat implements NPCHolder
    {
        private double aC;
        private float aD;
        private EntityBoat.EnumStatus aE;
        private EntityBoat.EnumStatus aF;
        private double ap;
        private double ar;
        private final CitizensNPC npc;
        
        public EntityBoatNPC(final EntityTypes<? extends EntityBoat> types, final World world) {
            this(types, world, null);
        }
        
        public EntityBoatNPC(final EntityTypes<? extends EntityBoat> types, final World world, final NPC npc) {
            super((EntityTypes)types, world);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public boolean a(final Tag<FluidType> tag, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.server.v1_16_R3.Entity)this, () -> super.a(tag, d0));
        }
        
        public void collide(final net.minecraft.server.v1_16_R3.Entity entity) {
            super.collide(entity);
            if (this.npc != null) {
                Util.callCollisionEvent(this.npc, (Entity)entity.getBukkitEntity());
            }
        }
        
        public boolean d(final NBTTagCompound save) {
            return this.npc == null && super.d(save);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new BoatNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        private EntityBoat.EnumStatus getStatus() {
            final EntityBoat.EnumStatus entityboat_enumstatus = this.u();
            if (entityboat_enumstatus != null) {
                this.aC = this.getBoundingBox().maxY;
                return entityboat_enumstatus;
            }
            if (this.t()) {
                return EntityBoat.EnumStatus.IN_WATER;
            }
            final float f = this.k();
            if (f > 0.0f) {
                this.aD = f;
                return EntityBoat.EnumStatus.ON_LAND;
            }
            return EntityBoat.EnumStatus.IN_AIR;
        }
        
        public void i(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.i(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        private boolean t() {
            boolean m = false;
            final AxisAlignedBB axisalignedbb = this.getBoundingBox();
            final int i = MathHelper.floor(axisalignedbb.minX);
            final int j = MathHelper.f(axisalignedbb.maxX);
            final int k = MathHelper.floor(axisalignedbb.minY);
            final int l = MathHelper.f(axisalignedbb.minY + 0.001);
            final int i2 = MathHelper.floor(axisalignedbb.minZ);
            final int j2 = MathHelper.f(axisalignedbb.maxZ);
            final boolean flag = false;
            this.aC = Double.MIN_VALUE;
            final BlockPosition.MutableBlockPosition blockposition_mutableblockposition = new BlockPosition.MutableBlockPosition();
            for (int k2 = i; k2 < j; ++k2) {
                for (int l2 = k; l2 < l; ++l2) {
                    for (int i3 = i2; i3 < j2; ++i3) {
                        blockposition_mutableblockposition.d(k2, l2, i3);
                        final Fluid fluid = this.world.getFluid((BlockPosition)blockposition_mutableblockposition);
                        if (fluid.a((Tag)TagsFluid.WATER)) {
                            final float f = l2 + fluid.getHeight((IBlockAccess)this.world, (BlockPosition)blockposition_mutableblockposition);
                            this.aC = Math.max(f, this.aC);
                            m = (flag | axisalignedbb.minY < f);
                        }
                    }
                }
            }
            return m;
        }
        
        public void tick() {
            if (this.npc != null) {
                this.npc.update();
                this.aF = this.aE;
                this.aE = this.getStatus();
                double d1 = this.isNoGravity() ? 0.0 : -0.04;
                double d2 = 0.0;
                this.ap = 0.05000000074505806;
                if (this.aF == EntityBoat.EnumStatus.IN_AIR && this.aE != EntityBoat.EnumStatus.IN_AIR && this.aE != EntityBoat.EnumStatus.ON_LAND) {
                    this.aC = this.e(1.0);
                    this.setPosition(this.locX(), this.i() - this.getHeight() + 0.101, this.locZ());
                    this.setMot(this.getMot().d(1.0, 0.0, 1.0));
                    this.aE = EntityBoat.EnumStatus.IN_WATER;
                }
                else {
                    if (this.aE == EntityBoat.EnumStatus.IN_WATER) {
                        d2 = (this.aC - this.locY()) / this.getHeight();
                        this.ap = 0.8999999761581421;
                    }
                    else if (this.aE == EntityBoat.EnumStatus.UNDER_FLOWING_WATER) {
                        d1 = -7.0E-4;
                        this.ap = 0.8999999761581421;
                    }
                    else if (this.aE == EntityBoat.EnumStatus.UNDER_WATER) {
                        d2 = 0.01;
                        this.ap = 0.44999998807907104;
                    }
                    else if (this.aE == EntityBoat.EnumStatus.IN_AIR) {
                        this.ap = 0.8999999761581421;
                    }
                    else if (this.aE == EntityBoat.EnumStatus.ON_LAND) {
                        this.ap = this.aD;
                        if (this.getRidingPassenger() instanceof EntityHuman) {
                            this.aD /= 2.0f;
                        }
                    }
                    final Vec3D vec3d = this.getMot();
                    this.setMot(vec3d.x * this.ap, vec3d.y + d1, vec3d.z * this.ap);
                    this.ar *= this.ap;
                    if (d2 > 0.0) {
                        final Vec3D vec3d2 = this.getMot();
                        this.setMot(vec3d2.x, vec3d2.y + d2 * 0.0615, vec3d2.z);
                    }
                }
                this.move(EnumMoveType.SELF, this.getMot());
                if (this.isVehicle()) {
                    this.yaw += (float)this.ar;
                }
            }
            else {
                super.tick();
            }
        }
        
        private EntityBoat.EnumStatus u() {
            final AxisAlignedBB axisalignedbb = this.getBoundingBox();
            final double d0 = axisalignedbb.maxY + 0.001;
            final int i = MathHelper.floor(axisalignedbb.minX);
            final int j = MathHelper.f(axisalignedbb.maxX);
            final int k = MathHelper.floor(axisalignedbb.maxY);
            final int l = MathHelper.f(d0);
            final int i2 = MathHelper.floor(axisalignedbb.minZ);
            final int j2 = MathHelper.f(axisalignedbb.maxZ);
            boolean flag = false;
            final BlockPosition.MutableBlockPosition blockposition_mutableblockposition = new BlockPosition.MutableBlockPosition();
            for (int k2 = i; k2 < j; ++k2) {
                for (int l2 = k; l2 < l; ++l2) {
                    for (int i3 = i2; i3 < j2; ++i3) {
                        blockposition_mutableblockposition.d(k2, l2, i3);
                        final Fluid fluid = this.world.getFluid((BlockPosition)blockposition_mutableblockposition);
                        if (fluid.a((Tag)TagsFluid.WATER) && d0 < blockposition_mutableblockposition.getY() + fluid.getHeight((IBlockAccess)this.world, (BlockPosition)blockposition_mutableblockposition)) {
                            if (!fluid.isSource()) {
                                return EntityBoat.EnumStatus.UNDER_FLOWING_WATER;
                            }
                            flag = true;
                        }
                    }
                }
            }
            return flag ? EntityBoat.EnumStatus.UNDER_WATER : null;
        }
        
        public void updateSize() {
            if (this.npc == null) {
                super.updateSize();
            }
            else {
                NMSImpl.setSize((net.minecraft.server.v1_16_R3.Entity)this, this.justCreated);
            }
        }
    }
}
