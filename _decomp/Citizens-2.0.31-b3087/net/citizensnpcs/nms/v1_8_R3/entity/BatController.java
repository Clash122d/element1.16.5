// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.entity;

import net.citizensnpcs.api.event.NPCKnockbackEvent;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_8_R3.EntityInsentient;
import net.citizensnpcs.nms.v1_8_R3.util.NMSImpl;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.nms.v1_8_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.World;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_8_R3.EntityBat;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftBat;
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
        
        public void a(final net.minecraft.server.v1_8_R3.Entity entity, final float strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, strength, dx, dz, evt -> super.a(entity, (float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        public int aE() {
            return NMS.getFallDistance(this.npc, super.aE());
        }
        
        protected String bo() {
            return NMSImpl.getSoundEffect(this.npc, super.bo(), NPC.Metadata.HURT_SOUND);
        }
        
        protected String bp() {
            return NMSImpl.getSoundEffect(this.npc, super.bp(), NPC.Metadata.DEATH_SOUND);
        }
        
        public boolean cc() {
            return NMSImpl.isLeashed(this.npc, () -> super.cc(), (EntityInsentient)this);
        }
        
        public void collide(final net.minecraft.server.v1_8_R3.Entity entity) {
            super.collide(entity);
            if (this.npc != null) {
                Util.callCollisionEvent(this.npc, (Entity)entity.getBukkitEntity());
            }
        }
        
        public boolean d(final NBTTagCompound save) {
            return this.npc == null && super.d(save);
        }
        
        protected void D() {
            if (this.npc == null) {
                super.D();
            }
        }
        
        public void E() {
            if (this.npc == null) {
                super.E();
            }
            else {
                NMSImpl.updateAI((EntityLiving)this);
                this.npc.update();
            }
        }
        
        public void g(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.g(vector.getX(), vector.getY(), vector.getZ());
            }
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
        
        public void setFlying(final boolean flying) {
            this.setAsleep(flying);
        }
        
        protected String z() {
            return NMSImpl.getSoundEffect(this.npc, super.z(), NPC.Metadata.AMBIENT_SOUND);
        }
    }
}
