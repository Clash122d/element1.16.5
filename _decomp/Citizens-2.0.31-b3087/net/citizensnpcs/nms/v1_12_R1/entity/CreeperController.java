// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.entity;

import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.server.v1_12_R1.EntityLightning;
import net.minecraft.server.v1_12_R1.EntityInsentient;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.minecraft.server.v1_12_R1.DamageSource;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_12_R1.SoundEffect;
import net.citizensnpcs.nms.v1_12_R1.util.NMSImpl;
import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.minecraft.server.v1_12_R1.IBlockData;
import net.citizensnpcs.nms.v1_12_R1.util.NMSBoundingBox;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.EntityCreature;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_12_R1.EntityCreeper;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftCreeper;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Creeper;

public class CreeperController extends MobEntityController
{
    public CreeperController() {
        super(EntityCreeperNPC.class);
    }
    
    public Creeper getBukkitEntity() {
        return (Creeper)super.getBukkitEntity();
    }
    
    public static class CreeperNPC extends CraftCreeper implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public CreeperNPC(final EntityCreeperNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityCreeper)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class EntityCreeperNPC extends EntityCreeper implements NPCHolder
    {
        private boolean allowPowered;
        private final CitizensNPC npc;
        
        public EntityCreeperNPC(final World world) {
            this(world, null);
        }
        
        public EntityCreeperNPC(final World world, final NPC npc) {
            super(world);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        protected void a(final double d0, final boolean flag, final IBlockData block, final BlockPosition blockposition) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.a(d0, flag, block, blockposition);
            }
        }
        
        public void a(final net.minecraft.server.v1_12_R1.Entity entity, final float strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, strength, dx, dz, evt -> super.a(entity, (float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        public void a(final float f, final float f1, final float f2) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.a(f, f1, f2);
            }
            else {
                NMSImpl.flyingMoveLogic((EntityLiving)this, f, f1, f2);
            }
        }
        
        public int bg() {
            return NMS.getFallDistance(this.npc, super.bg());
        }
        
        protected SoundEffect cf() {
            return NMSImpl.getSoundEffect(this.npc, super.cf(), NPC.Metadata.DEATH_SOUND);
        }
        
        public void collide(final net.minecraft.server.v1_12_R1.Entity entity) {
            super.collide(entity);
            if (this.npc != null) {
                Util.callCollisionEvent(this.npc, (Entity)entity.getBukkitEntity());
            }
        }
        
        protected SoundEffect d(final DamageSource damagesource) {
            return NMSImpl.getSoundEffect(this.npc, super.d(damagesource), NPC.Metadata.HURT_SOUND);
        }
        
        public boolean d(final NBTTagCompound save) {
            return this.npc == null && super.d(save);
        }
        
        public void do_() {
            if (this.npc == null || !this.npc.isProtected()) {
                super.do_();
            }
        }
        
        public void e(final float f, final float f1) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.e(f, f1);
            }
        }
        
        public void f(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.f(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        protected SoundEffect F() {
            return NMSImpl.getSoundEffect(this.npc, super.F(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(this.bukkitEntity instanceof NPCHolder)) {
                this.bukkitEntity = (CraftEntity)new CreeperNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public boolean isLeashed() {
            return NMSImpl.isLeashed(this.npc, () -> super.isLeashed(), (EntityInsentient)this);
        }
        
        protected void L() {
            if (this.npc == null) {
                super.L();
            }
        }
        
        public void M() {
            super.M();
            if (this.npc != null) {
                this.npc.update();
            }
        }
        
        public boolean m_() {
            return (this.npc == null || !this.npc.isFlyable()) && super.m_();
        }
        
        public void onLightningStrike(final EntityLightning entitylightning) {
            if (this.npc == null || this.allowPowered) {
                super.onLightningStrike(entitylightning);
            }
        }
        
        public void setAllowPowered(final boolean allowPowered) {
            this.allowPowered = allowPowered;
        }
        
        public void setSize(final float f, final float f1) {
            if (this.npc == null) {
                super.setSize(f, f1);
            }
            else {
                NMSImpl.setSize((net.minecraft.server.v1_12_R1.Entity)this, f, f1, this.justCreated);
            }
        }
    }
}
