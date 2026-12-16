// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import net.citizensnpcs.nms.v1_18_R2.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftPufferFish;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.phys.Vec3D;
import net.citizensnpcs.trait.versioned.PufferFishTrait;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import net.citizensnpcs.nms.v1_18_R2.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.util.NMS;
import net.minecraft.world.entity.EntitySize;
import net.minecraft.world.entity.EntityPose;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.entity.EntityLiving;
import net.citizensnpcs.nms.v1_18_R2.util.EntityMoveControl;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.vehicle.EntityMinecartAbstract;
import net.minecraft.world.entity.vehicle.EntityBoat;
import net.minecraft.world.entity.EntityInsentient;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.animal.EntityPufferFish;
import org.bukkit.entity.Entity;
import org.bukkit.entity.PufferFish;

public class PufferFishController extends MobEntityController
{
    public PufferFishController() {
        super(EntityPufferFishNPC.class);
    }
    
    public PufferFish getBukkitEntity() {
        return (PufferFish)super.getBukkitEntity();
    }
    
    public static class EntityPufferFishNPC extends EntityPufferFish implements NPCHolder
    {
        private final CitizensNPC npc;
        private ControllerMove oldMoveController;
        
        public EntityPufferFishNPC(final EntityTypes<? extends EntityPufferFish> types, final World level) {
            this(types, level, null);
        }
        
        public EntityPufferFishNPC(final EntityTypes<? extends EntityPufferFish> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
            if (npc != null) {
                this.oldMoveController = this.bN;
                this.bN = new ControllerMove((EntityInsentient)this);
            }
        }
        
        public void w_() {
            final boolean lastInWater = this.A;
            final int lastPuffState = this.fB();
            if (this.npc != null) {
                this.A = false;
                this.b(0);
            }
            super.w_();
            if (this.npc != null) {
                this.A = lastInWater;
                this.b(lastPuffState);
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
        
        public void dj() {
            if (this.npc == null) {
                super.dj();
            }
        }
        
        protected void a(final double d0, final boolean flag, final IBlockData iblockdata, final BlockPosition blockposition) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.a(d0, flag, iblockdata, blockposition);
            }
        }
        
        public void R() {
            super.R();
            if (this.npc != null) {
                NMSImpl.updateMinecraftAIState(this.npc, (EntityInsentient)this);
                if (this.npc.useMinecraftAI() && this.bN != this.oldMoveController) {
                    this.bN = this.oldMoveController;
                }
                if (!this.npc.useMinecraftAI() && this.bN == this.oldMoveController) {
                    this.bN = new EntityMoveControl((EntityLiving)this);
                }
                this.npc.update();
            }
        }
        
        protected SoundEffect r() {
            return NMSImpl.getSoundEffect(this.npc, super.r(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new PufferFishNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        protected SoundEffect x_() {
            return NMSImpl.getSoundEffect(this.npc, super.x_(), NPC.Metadata.DEATH_SOUND);
        }
        
        public EntitySize a(final EntityPose entitypose) {
            if (this.npc == null) {
                return super.a(entitypose);
            }
            return super.a(entitypose).a(1.0f / s(this.fB())).a(0.5f);
        }
        
        protected SoundEffect c(final DamageSource damagesource) {
            return NMSImpl.getSoundEffect(this.npc, super.c(damagesource), NPC.Metadata.HURT_SOUND);
        }
        
        public int cj() {
            return NMS.getFallDistance(this.npc, super.cj());
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public boolean fq() {
            return NMSImpl.isLeashed(this.npc, () -> super.fq(), (EntityInsentient)this);
        }
        
        public boolean bi() {
            return (this.npc == null) ? super.bi() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
        }
        
        public void p(final double strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, (float)strength, dx, dz, evt -> super.p((double)(float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        protected AxisAlignedBB al() {
            return NMSBoundingBox.makeBB(this.npc, super.al());
        }
        
        protected EnumInteractionResult b(final EntityHuman entityhuman, final EnumHand enumhand) {
            if (this.npc == null || !this.npc.isProtected()) {
                return super.b(entityhuman, enumhand);
            }
            final ItemStack itemstack = entityhuman.b(enumhand);
            if (itemstack.c() == Items.nX && this.bl()) {
                return EnumInteractionResult.e;
            }
            return super.b(entityhuman, enumhand);
        }
        
        public boolean b_() {
            return (this.npc == null || !this.npc.isFlyable()) && super.b_();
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
        
        public boolean e(final NBTTagCompound save) {
            return this.npc == null && super.e(save);
        }
        
        public net.minecraft.world.entity.Entity teleportTo(final WorldServer worldserver, final BlockPosition location) {
            if (this.npc == null) {
                return super.teleportTo(worldserver, location);
            }
            return NMSImpl.teleportAcrossWorld((net.minecraft.world.entity.Entity)this, worldserver, location);
        }
        
        public void k() {
            if (this.npc != null) {
                NMSImpl.resetPuffTicks(this);
            }
            super.k();
            PufferFishTrait trait = null;
            if (this.npc != null && (trait = this.npc.getTraitNullable(PufferFishTrait.class)) != null) {
                this.b(trait.getPuffState());
            }
        }
        
        public void h(final Vec3D vec3d) {
            if (this.npc == null || !this.npc.isFlyable()) {
                if (!NMSImpl.moveFish(this.npc, (EntityInsentient)this, vec3d)) {
                    super.h(vec3d);
                }
            }
            else {
                NMSImpl.flyingMoveLogic((EntityLiving)this, vec3d);
            }
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
        
        private static float s(final int i) {
            switch (i) {
                case 0: {
                    return 0.5f;
                }
                case 1: {
                    return 0.7f;
                }
                default: {
                    return 1.0f;
                }
            }
        }
    }
    
    public static class PufferFishNPC extends CraftPufferFish implements ForwardingNPCHolder
    {
        public PufferFishNPC(final EntityPufferFishNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityPufferFish)entity);
        }
    }
}
