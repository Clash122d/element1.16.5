// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.entity;

import net.minecraft.server.v1_8_R3.EntityCreature;
import net.minecraft.server.v1_8_R3.EntityAgeable;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftHorse;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_8_R3.EntityInsentient;
import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.Block;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.citizensnpcs.nms.v1_8_R3.util.NMSImpl;
import net.citizensnpcs.nms.v1_8_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.World;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_8_R3.EntityHorse;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Horse;
import net.citizensnpcs.trait.HorseModifiers;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;

public class HorseController extends MobEntityController
{
    public HorseController() {
        super(EntityHorseNPC.class);
    }
    
    @Override
    public void create(final Location at, final NPC npc) {
        npc.getOrAddTrait(HorseModifiers.class);
        super.create(at, npc);
    }
    
    public Horse getBukkitEntity() {
        return (Horse)super.getBukkitEntity();
    }
    
    public static class EntityHorseNPC extends EntityHorse implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityHorseNPC(final World world) {
            this(world, null);
        }
        
        public EntityHorseNPC(final World world, final NPC npc) {
            super(world);
            this.npc = (CitizensNPC)npc;
            if (npc != null) {
                ((Horse)this.getBukkitEntity()).setDomestication(((Horse)this.getBukkitEntity()).getMaxDomestication());
            }
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public void a(final boolean flag) {
            if (this.npc == null) {
                super.a(flag);
                return;
            }
            NMSImpl.checkAndUpdateHeight((EntityLiving)this, flag, x$0 -> super.a(x$0));
        }
        
        protected void a(final double d0, final boolean flag, final Block block, final BlockPosition blockposition) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.a(d0, flag, block, blockposition);
            }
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
        
        public boolean cp() {
            if (this.npc == null) {
                return super.cp();
            }
            final boolean protectedDefault = this.npc.isProtected();
            return super.cp() && !protectedDefault;
        }
        
        public boolean d(final NBTTagCompound save) {
            return this.npc == null && super.d(save);
        }
        
        protected void D() {
            if (this.npc == null) {
                super.D();
            }
        }
        
        public void e(final float f, final float f1) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.e(f, f1);
            }
        }
        
        public void E() {
            if (this.npc == null) {
                super.E();
            }
            else {
                NMS.setStepHeight((Entity)this.getBukkitEntity(), 1.0f);
                this.npc.update();
            }
        }
        
        public void g(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.g(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public void g(final float f, final float f1) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.g(f, f1);
            }
            else {
                NMSImpl.flyingMoveLogic((EntityLiving)this, f, f1);
            }
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(this.bukkitEntity instanceof NPCHolder)) {
                this.bukkitEntity = (CraftEntity)new HorseNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public boolean k_() {
            return (this.npc == null || !this.npc.isFlyable()) && super.k_();
        }
        
        protected String z() {
            return NMSImpl.getSoundEffect(this.npc, super.z(), NPC.Metadata.AMBIENT_SOUND);
        }
    }
    
    public static class HorseNPC extends CraftHorse implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public HorseNPC(final EntityHorseNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityHorse)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
}
