// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.entity;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_19_R3.CraftServer;
import net.citizensnpcs.nms.v1_19_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftMagmaCube;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.core.Position;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.minecraft.world.entity.player.EntityHuman;
import net.citizensnpcs.nms.v1_19_R3.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.entity.EntityInsentient;
import net.citizensnpcs.util.NMS;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import net.citizensnpcs.nms.v1_19_R3.util.NMSImpl;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.vehicle.EntityMinecartAbstract;
import net.minecraft.world.entity.vehicle.EntityBoat;
import net.minecraft.world.entity.EntityLiving;
import net.citizensnpcs.nms.v1_19_R3.util.EntityMoveControl;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.monster.EntityMagmaCube;
import org.bukkit.entity.Entity;
import org.bukkit.entity.MagmaCube;

public class MagmaCubeController extends MobEntityController
{
    public MagmaCubeController() {
        super(EntityMagmaCubeNPC.class);
    }
    
    public MagmaCube getBukkitEntity() {
        return (MagmaCube)super.getBukkitEntity();
    }
    
    public static class EntityMagmaCubeNPC extends EntityMagmaCube implements NPCHolder
    {
        private final CitizensNPC npc;
        private ControllerMove oldMoveController;
        
        public EntityMagmaCubeNPC(final EntityTypes<? extends EntityMagmaCube> types, final World level) {
            this(types, level, null);
        }
        
        public EntityMagmaCubeNPC(final EntityTypes<? extends EntityMagmaCube> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
            if (npc != null) {
                this.a(3, true);
                this.oldMoveController = this.bK;
                this.bK = new EntityMoveControl((EntityLiving)this);
            }
        }
        
        protected boolean l(final net.minecraft.world.entity.Entity entity) {
            if (this.npc != null && (entity instanceof EntityBoat || entity instanceof EntityMinecartAbstract)) {
                return !this.npc.isProtected();
            }
            return super.l(entity);
        }
        
        public boolean a(final float f, final float f1, final DamageSource damagesource) {
            return (this.npc == null || !this.npc.isFlyable()) && super.a(f, f1, damagesource);
        }
        
        public void ds() {
            if (this.npc == null) {
                super.ds();
            }
        }
        
        protected void a(final double d0, final boolean flag, final IBlockData iblockdata, final BlockPosition blockposition) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.a(d0, flag, iblockdata, blockposition);
            }
        }
        
        protected SoundEffect s() {
            return NMSImpl.getSoundEffect(this.npc, super.s(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new MagmaCubeNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        protected SoundEffect x_() {
            return NMSImpl.getSoundEffect(this.npc, super.x_(), NPC.Metadata.DEATH_SOUND);
        }
        
        protected SoundEffect d(final DamageSource damagesource) {
            return NMSImpl.getSoundEffect(this.npc, super.d(damagesource), NPC.Metadata.HURT_SOUND);
        }
        
        public int cp() {
            return NMS.getFallDistance(this.npc, super.cp());
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public boolean fI() {
            return NMSImpl.isLeashed(this.npc, () -> super.fI(), (EntityInsentient)this);
        }
        
        public boolean bn() {
            return (this.npc == null) ? super.bn() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
        }
        
        public void q(final double strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, (float)strength, dx, dz, evt -> super.q((double)(float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        protected AxisAlignedBB am() {
            return NMSBoundingBox.makeBB(this.npc, super.am());
        }
        
        public boolean z_() {
            return (this.npc == null || !this.npc.isFlyable()) && super.z_();
        }
        
        public void b_(final EntityHuman human) {
            if (this.npc == null) {
                super.b_(human);
            }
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
        
        public net.minecraft.world.entity.Entity teleportTo(final WorldServer worldserver, final Position location) {
            if (this.npc == null) {
                return super.teleportTo(worldserver, location);
            }
            return NMSImpl.teleportAcrossWorld((net.minecraft.world.entity.Entity)this, worldserver, location);
        }
        
        public void l() {
            super.l();
            if (this.npc != null) {
                NMSImpl.updateMinecraftAIState(this.npc, (EntityInsentient)this);
                if (this.npc.useMinecraftAI() && this.bK != this.oldMoveController) {
                    this.bK = this.oldMoveController;
                }
                if (!this.npc.useMinecraftAI() && this.bK == this.oldMoveController) {
                    this.bK = new EntityMoveControl((EntityLiving)this);
                }
                this.npc.update();
            }
        }
        
        public void h(final Vec3D vec3d) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.h(vec3d);
            }
            else {
                NMSImpl.flyingMoveLogic((EntityLiving)this, vec3d);
            }
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
    }
    
    public static class MagmaCubeNPC extends CraftMagmaCube implements ForwardingNPCHolder
    {
        public MagmaCubeNPC(final EntityMagmaCubeNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityMagmaCube)entity);
        }
    }
}
