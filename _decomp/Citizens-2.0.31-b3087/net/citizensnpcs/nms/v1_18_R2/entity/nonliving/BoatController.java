// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity.nonliving;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.tags.TagsFluid;
import net.minecraft.core.BlockPosition;
import net.minecraft.util.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_18_R2.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.vehicle.EntityBoat;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import net.citizensnpcs.nms.v1_18_R2.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftBoat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Boat;
import net.citizensnpcs.nms.v1_18_R2.entity.MobEntityController;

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
        
        public EntityBoatNPC(final EntityTypes<? extends EntityBoat> types, final World level) {
            this(types, level, null);
        }
        
        public EntityBoatNPC(final EntityTypes<? extends EntityBoat> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new BoatNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        private EntityBoat.EnumStatus getStatus() {
            final EntityBoat.EnumStatus entityboat_Status = this.u();
            if (entityboat_Status != null) {
                this.aC = this.cw().e;
                return entityboat_Status;
            }
            if (this.t()) {
                return EntityBoat.EnumStatus.a;
            }
            final float f = this.l();
            if (f > 0.0f) {
                this.aD = f;
                return EntityBoat.EnumStatus.d;
            }
            return EntityBoat.EnumStatus.e;
        }
        
        public boolean bi() {
            return (this.npc == null) ? super.bi() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
        }
        
        protected AxisAlignedBB al() {
            return NMSBoundingBox.makeBB(this.npc, super.al());
        }
        
        public void i(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.i(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public void g(final net.minecraft.world.entity.Entity entity) {
            super.g(entity);
            if (this.npc != null) {
                Util.callCollisionEvent(this.npc, (Entity)entity.getBukkitEntity());
            }
        }
        
        public void z_() {
            if (this.npc == null) {
                super.z_();
            }
            else {
                NMSImpl.setSize((net.minecraft.world.entity.Entity)this, this.X);
            }
        }
        
        public boolean e(final NBTTagCompound save) {
            return this.npc == null && super.e(save);
        }
        
        private boolean t() {
            boolean m = false;
            final AxisAlignedBB axisalignedbb = this.cw();
            final int i = MathHelper.b(axisalignedbb.a);
            final int j = MathHelper.e(axisalignedbb.d);
            final int k = MathHelper.b(axisalignedbb.b);
            final int l = MathHelper.e(axisalignedbb.b + 0.001);
            final int i2 = MathHelper.b(axisalignedbb.c);
            final int j2 = MathHelper.e(axisalignedbb.f);
            final boolean flag = false;
            this.aC = Double.MIN_VALUE;
            final BlockPosition.MutableBlockPosition blockposition_mutableblockposition = new BlockPosition.MutableBlockPosition();
            for (int k2 = i; k2 < j; ++k2) {
                for (int l2 = k; l2 < l; ++l2) {
                    for (int i3 = i2; i3 < j2; ++i3) {
                        blockposition_mutableblockposition.d(k2, l2, i3);
                        final Fluid fluid = this.s.b_((BlockPosition)blockposition_mutableblockposition);
                        if (fluid.a(TagsFluid.a)) {
                            final float f = l2 + fluid.a((IBlockAccess)this.s, (BlockPosition)blockposition_mutableblockposition);
                            this.aC = Math.max(f, this.aC);
                            m = (flag | axisalignedbb.b < f);
                        }
                    }
                }
            }
            return m;
        }
        
        public net.minecraft.world.entity.Entity teleportTo(final WorldServer worldserver, final BlockPosition location) {
            if (this.npc == null) {
                return super.teleportTo(worldserver, location);
            }
            return NMSImpl.teleportAcrossWorld((net.minecraft.world.entity.Entity)this, worldserver, location);
        }
        
        public void k() {
            if (this.npc != null) {
                this.npc.update();
                this.aF = this.aE;
                this.aE = this.getStatus();
                double d1 = this.aM() ? 0.0 : -0.04;
                double d2 = 0.0;
                this.ap = 0.05000000074505806;
                if (this.aF == EntityBoat.EnumStatus.e && this.aE != EntityBoat.EnumStatus.e && this.aE != EntityBoat.EnumStatus.d) {
                    this.aC = this.e(1.0);
                    this.e(this.dc(), this.j() - this.cU() + 0.101, this.di());
                    this.g(this.da().d(1.0, 0.0, 1.0));
                    this.aE = EntityBoat.EnumStatus.a;
                }
                else {
                    if (this.aE == EntityBoat.EnumStatus.a) {
                        d2 = (this.aC - this.de()) / this.cU();
                        this.ap = 0.8999999761581421;
                    }
                    else if (this.aE == EntityBoat.EnumStatus.c) {
                        d1 = -7.0E-4;
                        this.ap = 0.8999999761581421;
                    }
                    else if (this.aE == EntityBoat.EnumStatus.b) {
                        d2 = 0.01;
                        this.ap = 0.44999998807907104;
                    }
                    else if (this.aE == EntityBoat.EnumStatus.e) {
                        this.ap = 0.8999999761581421;
                    }
                    else if (this.aE == EntityBoat.EnumStatus.d) {
                        this.ap = this.aD;
                        if (this.cE() instanceof EntityPlayer) {
                            this.aD /= 2.0f;
                        }
                    }
                    final Vec3D vec3d = this.da();
                    this.n(vec3d.b * this.ap, vec3d.c + d1, vec3d.d * this.ap);
                    this.ar *= this.ap;
                    if (d2 > 0.0) {
                        final Vec3D vec3d2 = this.da();
                        this.n(vec3d2.b, vec3d2.c + d2 * 0.0615, vec3d2.d);
                    }
                }
                this.a(EnumMoveType.a, this.da());
                if (this.bG()) {
                    this.o((float)(this.dn() + this.ar));
                }
            }
            else {
                super.k();
            }
        }
        
        private EntityBoat.EnumStatus u() {
            final AxisAlignedBB axisalignedbb = this.cw();
            final double d0 = axisalignedbb.e + 0.001;
            final int i = MathHelper.b(axisalignedbb.a);
            final int j = MathHelper.e(axisalignedbb.d);
            final int k = MathHelper.b(axisalignedbb.e);
            final int l = MathHelper.e(d0);
            final int i2 = MathHelper.b(axisalignedbb.c);
            final int j2 = MathHelper.e(axisalignedbb.f);
            boolean flag = false;
            final BlockPosition.MutableBlockPosition blockposition_mutableblockposition = new BlockPosition.MutableBlockPosition();
            for (int k2 = i; k2 < j; ++k2) {
                for (int l2 = k; l2 < l; ++l2) {
                    for (int i3 = i2; i3 < j2; ++i3) {
                        blockposition_mutableblockposition.d(k2, l2, i3);
                        final Fluid fluid = this.s.b_((BlockPosition)blockposition_mutableblockposition);
                        if (fluid.a(TagsFluid.a) && d0 < blockposition_mutableblockposition.v() + fluid.a((IBlockAccess)this.s, (BlockPosition)blockposition_mutableblockposition)) {
                            if (!fluid.b()) {
                                return EntityBoat.EnumStatus.c;
                            }
                            flag = true;
                        }
                    }
                }
            }
            return flag ? EntityBoat.EnumStatus.b : null;
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
    }
}
