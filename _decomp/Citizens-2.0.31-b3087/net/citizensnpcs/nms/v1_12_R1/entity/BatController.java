// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.entity;

import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.server.v1_12_R1.EntityInsentient;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.minecraft.server.v1_12_R1.DamageSource;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_12_R1.util.NMSImpl;
import net.minecraft.server.v1_12_R1.SoundEffect;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.nms.v1_12_R1.util.NMSBoundingBox;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.World;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_12_R1.EntityBat;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftBat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Bat;

public class BatController extends MobEntityController
{
    public BatController() {
        super(EntityBatNPC.class);
    }
    
    public Bat getBukkitEntity() {
        return (Bat)super.getBukkitEntity();
    }
    
    public static class BatNPC extends CraftBat implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public BatNPC(final EntityBatNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityBat)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class EntityBatNPC extends EntityBat implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityBatNPC(final World world) {
            this(world, null);
        }
        
        public EntityBatNPC(final World world, final NPC npc) {
            super(world);
            this.npc = (CitizensNPC)npc;
            if (npc != null) {
                this.setFlying(false);
            }
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public void a(final net.minecraft.server.v1_12_R1.Entity entity, final float strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, strength, dx, dz, evt -> super.a(entity, (float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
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
        
        public void f(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.f(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public SoundEffect F() {
            return NMSImpl.getSoundEffect(this.npc, super.F(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(this.bukkitEntity instanceof NPCHolder)) {
                this.bukkitEntity = (CraftEntity)new BatNPC(this);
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
            if (this.npc == null) {
                super.M();
            }
            else {
                NMSImpl.updateAI((EntityLiving)this);
                this.npc.update();
            }
        }
        
        public void setFlying(final boolean flying) {
            this.setAsleep(flying);
        }
    }
}
