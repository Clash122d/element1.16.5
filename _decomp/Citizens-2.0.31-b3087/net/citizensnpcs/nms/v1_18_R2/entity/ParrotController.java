// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import net.citizensnpcs.nms.v1_18_R2.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftParrot;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import javax.annotation.Nullable;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import net.citizensnpcs.nms.v1_18_R2.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.util.NMS;
import net.minecraft.world.damagesource.DamageSource;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.entity.EntityInsentient;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import net.minecraft.world.entity.vehicle.EntityMinecartAbstract;
import net.minecraft.world.entity.vehicle.EntityBoat;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.animal.EntityParrot;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Parrot;

public class ParrotController extends MobEntityController
{
    public ParrotController() {
        super(EntityParrotNPC.class);
    }
    
    public Parrot getBukkitEntity() {
        return (Parrot)super.getBukkitEntity();
    }
    
    public static class EntityParrotNPC extends EntityParrot implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityParrotNPC(final EntityTypes<? extends EntityParrot> types, final World level) {
            this(types, level, null);
        }
        
        public EntityParrotNPC(final EntityTypes<? extends EntityParrot> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
        }
        
        protected boolean l(final net.minecraft.world.entity.Entity entity) {
            if (this.npc != null && (entity instanceof EntityBoat || entity instanceof EntityMinecartAbstract)) {
                return !this.npc.isProtected();
            }
            return super.l(entity);
        }
        
        public void dj() {
            if (this.npc == null) {
                super.dj();
            }
        }
        
        public void R() {
            if (this.npc == null) {
                super.R();
            }
            else {
                NMSImpl.updateMinecraftAIState(this.npc, (EntityInsentient)this);
                if (this.npc.useMinecraftAI()) {
                    super.R();
                }
                this.npc.update();
            }
        }
        
        public SoundEffect r() {
            return NMSImpl.getSoundEffect(this.npc, super.r(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new ParrotNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        protected SoundEffect x_() {
            return NMSImpl.getSoundEffect(this.npc, super.x_(), NPC.Metadata.DEATH_SOUND);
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
            if (this.npc == null) {
                return super.fq();
            }
            final boolean protectedDefault = this.npc.isProtected();
            if (!protectedDefault || !this.npc.data().get(NPC.Metadata.LEASH_PROTECTED, protectedDefault)) {
                return super.fq();
            }
            if (super.fq()) {
                this.a(true, false);
            }
            return false;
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
        
        public EnumInteractionResult b(final EntityHuman entityhuman, final EnumHand enumhand) {
            if (this.npc == null || !this.npc.isProtected()) {
                return super.b(entityhuman, enumhand);
            }
            return EnumInteractionResult.e;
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
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
    }
    
    public static class ParrotNPC extends CraftParrot implements ForwardingNPCHolder
    {
        public ParrotNPC(final EntityParrotNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityParrot)entity);
        }
    }
}
