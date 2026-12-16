// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import net.citizensnpcs.nms.v1_16_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftParrot;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.server.v1_16_R3.EntityMinecartAbstract;
import net.minecraft.server.v1_16_R3.EntityBoat;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_16_R3.DamageSource;
import net.minecraft.server.v1_16_R3.SoundEffect;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.nms.v1_16_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityParrot;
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
        
        public EntityParrotNPC(final EntityTypes<? extends EntityParrot> types, final World world) {
            this(types, world, null);
        }
        
        public EntityParrotNPC(final EntityTypes<? extends EntityParrot> types, final World world, final NPC npc) {
            super((EntityTypes)types, world);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public void a(final float strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, strength, dx, dz, evt -> super.a((float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        public boolean a(final Tag<FluidType> tag, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.server.v1_16_R3.Entity)this, () -> super.a(tag, d0));
        }
        
        public EnumInteractionResult b(final EntityHuman paramEntityHuman, final EnumHand paramEnumHand) {
            if (this.npc == null || !this.npc.isProtected()) {
                return super.b(paramEntityHuman, paramEnumHand);
            }
            return EnumInteractionResult.FAIL;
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
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new ParrotNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public SoundEffect getSoundAmbient() {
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
        
        public boolean isLeashed() {
            return NMSImpl.isLeashed(this.npc, () -> super.isLeashed(), (EntityInsentient)this);
        }
        
        public void mobTick() {
            if (this.npc == null) {
                super.mobTick();
            }
            else {
                NMSImpl.updateMinecraftAIState(this.npc, (EntityInsentient)this);
                if (this.npc.useMinecraftAI()) {
                    super.mobTick();
                }
                this.npc.update();
            }
        }
        
        protected boolean n(final net.minecraft.server.v1_16_R3.Entity entity) {
            if (this.npc != null && (entity instanceof EntityBoat || entity instanceof EntityMinecartAbstract)) {
                return !this.npc.isProtected();
            }
            return super.n(entity);
        }
    }
    
    public static class ParrotNPC extends CraftParrot implements ForwardingNPCHolder
    {
        public ParrotNPC(final EntityParrotNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityParrot)entity);
        }
    }
}
