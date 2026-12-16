// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.entity.nonliving;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.core.Position;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.tags.TagsFluid;
import net.minecraft.core.BlockPosition;
import net.minecraft.util.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_19_R3.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.nms.v1_19_R3.util.NMSImpl;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.minecraft.world.entity.vehicle.EntityBoat;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_19_R3.CraftServer;
import net.citizensnpcs.nms.v1_19_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftChestBoat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ChestBoat;
import net.citizensnpcs.nms.v1_19_R3.entity.MobEntityController;

public class ChestBoatController extends MobEntityController
{
    public ChestBoatController() {
        super(EntityChestBoatNPC.class);
    }
    
    public ChestBoat getBukkitEntity() {
        return (ChestBoat)super.getBukkitEntity();
    }
    
    public static class ChestBoatNPC extends CraftChestBoat implements ForwardingNPCHolder
    {
        public ChestBoatNPC(final EntityChestBoatNPC entity) {
            super((CraftServer)Bukkit.getServer(), (net.minecraft.world.entity.vehicle.ChestBoat)entity);
        }
    }
    
    public static class EntityChestBoatNPC extends net.minecraft.world.entity.vehicle.ChestBoat implements NPCHolder
    {
        private double aC;
        private float aD;
        private EntityBoat.EnumStatus aE;
        private EntityBoat.EnumStatus aF;
        private double ap;
        private double ar;
        private final CitizensNPC npc;
        
        public EntityChestBoatNPC(final EntityTypes<? extends EntityBoat> types, final World level) {
            this(types, level, null);
        }
        
        public EntityChestBoatNPC(final EntityTypes<? extends EntityBoat> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new ChestBoatNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        private EntityBoat.EnumStatus getStatus() {
            final EntityBoat.EnumStatus entityboat_Status = this.u();
            if (entityboat_Status != null) {
                this.aC = this.cD().e;
                return entityboat_Status;
            }
            if (this.t()) {
                return EntityBoat.EnumStatus.a;
            }
            final float f = this.o();
            if (f > 0.0f) {
                this.aD = f;
                return EntityBoat.EnumStatus.d;
            }
            return EntityBoat.EnumStatus.e;
        }
        
        public boolean bn() {
            return (this.npc == null) ? super.bn() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
        }
        
        protected AxisAlignedBB am() {
            return NMSBoundingBox.makeBB(this.npc, super.am());
        }
        
        public void j(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.j(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public void g(final net.minecraft.world.entity.Entity entity) {
            super.g(entity);
            if (this.npc != null) {
                Util.callCollisionEvent(this.npc, (Entity)entity.getBukkitEntity());
            }
        }
        
        public void c_() {
            if (this.npc == null) {
                super.c_();
            }
            else {
                NMSImpl.setSize((net.minecraft.world.entity.Entity)this, this.al);
            }
        }
        
        public boolean e(final NBTTagCompound save) {
            return this.npc == null && super.e(save);
        }
        
        private boolean t() {
            boolean m = false;
            final AxisAlignedBB axisalignedbb = this.cD();
            final int i = MathHelper.a(axisalignedbb.a);
            final int j = MathHelper.c(axisalignedbb.d);
            final int k = MathHelper.a(axisalignedbb.b);
            final int l = MathHelper.c(axisalignedbb.b + 0.001);
            final int i2 = MathHelper.a(axisalignedbb.c);
            final int j2 = MathHelper.c(axisalignedbb.f);
            final boolean flag = false;
            this.aC = Double.MIN_VALUE;
            final BlockPosition.MutableBlockPosition blockposition_mutableblockposition = new BlockPosition.MutableBlockPosition();
            for (int k2 = i; k2 < j; ++k2) {
                for (int l2 = k; l2 < l; ++l2) {
                    for (int i3 = i2; i3 < j2; ++i3) {
                        blockposition_mutableblockposition.d(k2, l2, i3);
                        final Fluid fluid = this.H.b_((BlockPosition)blockposition_mutableblockposition);
                        if (fluid.a(TagsFluid.a)) {
                            final float f = l2 + fluid.a((IBlockAccess)this.H, (BlockPosition)blockposition_mutableblockposition);
                            this.aC = Math.max(f, this.aC);
                            m = (flag | axisalignedbb.b < f);
                        }
                    }
                }
            }
            return m;
        }
        
        public net.minecraft.world.entity.Entity teleportTo(final WorldServer worldserver, final Position location) {
            if (this.npc == null) {
                return super.teleportTo(worldserver, location);
            }
            return NMSImpl.teleportAcrossWorld((net.minecraft.world.entity.Entity)this, worldserver, location);
        }
        
        public void l() {
            if (this.npc != null) {
                this.npc.update();
                this.aF = this.aE;
                this.aE = this.getStatus();
                double d1 = this.aP() ? 0.0 : -0.04;
                double d2 = 0.0;
                this.ap = 0.05000000074505806;
                if (this.aF == EntityBoat.EnumStatus.e && this.aE != EntityBoat.EnumStatus.e && this.aE != EntityBoat.EnumStatus.d) {
                    this.aC = this.e(1.0);
                    this.e(this.dl(), this.k() - this.dd() + 0.101, this.dr());
                    this.f(this.dj().d(1.0, 0.0, 1.0));
                    this.aE = EntityBoat.EnumStatus.a;
                }
                else {
                    if (this.aE == EntityBoat.EnumStatus.a) {
                        d2 = (this.aC - this.dn()) / this.dd();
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
                        if (this.cK() instanceof EntityPlayer) {
                            this.aD /= 2.0f;
                        }
                    }
                    final Vec3D vec3d = this.dj();
                    this.o(vec3d.c * this.ap, vec3d.d + d1, vec3d.e * this.ap);
                    this.ar *= this.ap;
                    if (d2 > 0.0) {
                        final Vec3D vec3d2 = this.dj();
                        this.o(vec3d2.c, vec3d2.d + d2 * 0.0615, vec3d2.e);
                    }
                }
                this.a(EnumMoveType.a, this.dj());
                if (this.bM()) {
                    this.f((float)(this.dw() + this.ar));
                }
            }
            else {
                super.l();
            }
        }
        
        private EntityBoat.EnumStatus u() {
            final AxisAlignedBB axisalignedbb = this.cD();
            final double d0 = axisalignedbb.e + 0.001;
            final int i = MathHelper.a(axisalignedbb.a);
            final int j = MathHelper.c(axisalignedbb.d);
            final int k = MathHelper.a(axisalignedbb.e);
            final int l = MathHelper.c(d0);
            final int i2 = MathHelper.a(axisalignedbb.c);
            final int j2 = MathHelper.c(axisalignedbb.f);
            boolean flag = false;
            final BlockPosition.MutableBlockPosition blockposition_mutableblockposition = new BlockPosition.MutableBlockPosition();
            for (int k2 = i; k2 < j; ++k2) {
                for (int l2 = k; l2 < l; ++l2) {
                    for (int i3 = i2; i3 < j2; ++i3) {
                        blockposition_mutableblockposition.d(k2, l2, i3);
                        final Fluid fluid = this.H.b_((BlockPosition)blockposition_mutableblockposition);
                        if (fluid.a(TagsFluid.a) && d0 < blockposition_mutableblockposition.v() + fluid.a((IBlockAccess)this.H, (BlockPosition)blockposition_mutableblockposition)) {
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
