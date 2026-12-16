// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import net.citizensnpcs.nms.v1_16_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftTropicalFish;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.server.v1_16_R3.EntityMinecartAbstract;
import net.minecraft.server.v1_16_R3.EntityBoat;
import net.citizensnpcs.nms.v1_16_R3.util.EntityMoveControl;
import net.minecraft.server.v1_16_R3.EntityFish;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_16_R3.DamageSource;
import net.minecraft.server.v1_16_R3.SoundEffect;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.Items;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.citizensnpcs.nms.v1_16_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.minecraft.server.v1_16_R3.ControllerMove;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityTropicalFish;
import org.bukkit.entity.Entity;
import org.bukkit.entity.TropicalFish;

public class TropicalFishController extends MobEntityController
{
    public TropicalFishController() {
        super(EntityTropicalFishNPC.class);
    }
    
    public TropicalFish getBukkitEntity() {
        return (TropicalFish)super.getBukkitEntity();
    }
    
    public static class EntityTropicalFishNPC extends EntityTropicalFish implements NPCHolder
    {
        private final CitizensNPC npc;
        private ControllerMove oldMoveController;
        
        public EntityTropicalFishNPC(final EntityTypes<? extends EntityTropicalFish> types, final World world) {
            this(types, world, null);
        }
        
        public EntityTropicalFishNPC(final EntityTypes<? extends EntityTropicalFish> types, final World world, final NPC npc) {
            super((EntityTypes)types, world);
            this.npc = (CitizensNPC)npc;
            if (npc != null) {
                this.oldMoveController = this.moveController;
                this.moveController = new ControllerMove((EntityInsentient)this);
            }
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        protected void a(final double d0, final boolean flag, final IBlockData block, final BlockPosition blockposition) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.a(d0, flag, block, blockposition);
            }
        }
        
        public void a(final float strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, strength, dx, dz, evt -> super.a((float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        public boolean a(final Tag<FluidType> tag, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.server.v1_16_R3.Entity)this, () -> super.a(tag, d0));
        }
        
        public EnumInteractionResult b(final EntityHuman entityhuman, final EnumHand enumhand) {
            if (this.npc == null || !this.npc.isProtected()) {
                return super.b(entityhuman, enumhand);
            }
            final ItemStack itemstack = entityhuman.b(enumhand);
            if (itemstack.getItem() == Items.WATER_BUCKET && this.isAlive()) {
                return EnumInteractionResult.FAIL;
            }
            return super.b(entityhuman, enumhand);
        }
        
        public boolean b(final float f, final float f1) {
            return (this.npc == null || !this.npc.isFlyable()) && super.b(f, f1);
        }
        
        public int bP() {
            return NMS.getFallDistance(this.npc, super.bP());
        }
        
        public void checkDespawn() {
            if (this.npc == null) {
                super.checkDespawn();
            }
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
        
        public void g(final Vec3D vec3d) {
            if (this.npc == null || !this.npc.isFlyable()) {
                if (!NMSImpl.moveFish(this.npc, (EntityInsentient)this, vec3d)) {
                    super.g(vec3d);
                }
            }
            else {
                NMSImpl.flyingMoveLogic((EntityLiving)this, vec3d);
            }
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new TropicalFishNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        protected SoundEffect getSoundAmbient() {
            return NMSImpl.getSoundEffect(this.npc, super.getSoundAmbient(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        protected SoundEffect getSoundDeath() {
            return NMSImpl.getSoundEffect(this.npc, super.getSoundDeath(), NPC.Metadata.DEATH_SOUND);
        }
        
        protected SoundEffect getSoundHurt(final DamageSource damagesource) {
            return NMSImpl.getSoundEffect(this.npc, super.getSoundHurt(damagesource), NPC.Metadata.HURT_SOUND);
        }
        
        public void i(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.i(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public boolean isClimbing() {
            return (this.npc == null || !this.npc.isFlyable()) && super.isClimbing();
        }
        
        public boolean isLeashed() {
            return NMSImpl.isLeashed(this.npc, () -> super.isLeashed(), (EntityInsentient)this);
        }
        
        public void mobTick() {
            if (this.npc != null) {
                if (!this.npc.useMinecraftAI()) {
                    NMSImpl.setNotInSchool((EntityFish)this);
                }
                NMSImpl.updateMinecraftAIState(this.npc, (EntityInsentient)this);
                if (this.npc.useMinecraftAI() && this.moveController != this.oldMoveController) {
                    this.moveController = this.oldMoveController;
                }
                if (!this.npc.useMinecraftAI() && this.moveController == this.oldMoveController) {
                    this.moveController = new EntityMoveControl((EntityLiving)this);
                }
            }
            super.mobTick();
            if (this.npc != null) {
                this.npc.update();
            }
        }
        
        public void movementTick() {
            final boolean lastInWater = this.v;
            if (this.npc != null) {
                this.v = false;
            }
            super.movementTick();
            if (this.npc != null) {
                this.v = lastInWater;
            }
        }
        
        protected boolean n(final net.minecraft.server.v1_16_R3.Entity entity) {
            if (this.npc != null && (entity instanceof EntityBoat || entity instanceof EntityMinecartAbstract)) {
                return !this.npc.isProtected();
            }
            return super.n(entity);
        }
    }
    
    public static class TropicalFishNPC extends CraftTropicalFish implements ForwardingNPCHolder
    {
        public TropicalFishNPC(final EntityTropicalFishNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityTropicalFish)entity);
        }
    }
}
