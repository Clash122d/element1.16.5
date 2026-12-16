// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity.nonliving;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_18_R2.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.projectile.EntityDragonFireball;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import net.citizensnpcs.nms.v1_18_R2.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftDragonFireball;
import org.bukkit.entity.Entity;
import org.bukkit.entity.DragonFireball;
import net.citizensnpcs.nms.v1_18_R2.entity.MobEntityController;

public class DragonFireballController extends MobEntityController
{
    public DragonFireballController() {
        super(EntityDragonFireballNPC.class);
    }
    
    public DragonFireball getBukkitEntity() {
        return (DragonFireball)super.getBukkitEntity();
    }
    
    public static class DragonFireballNPC extends CraftDragonFireball implements ForwardingNPCHolder
    {
        public DragonFireballNPC(final EntityDragonFireballNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityDragonFireball)entity);
        }
    }
    
    public static class EntityDragonFireballNPC extends EntityDragonFireball implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityDragonFireballNPC(final EntityTypes<? extends EntityDragonFireball> types, final World level) {
            this(types, level, null);
        }
        
        public EntityDragonFireballNPC(final EntityTypes<? extends EntityDragonFireball> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new DragonFireballNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public boolean bi() {
            return (this.npc == null) ? super.bi() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
        }
        
        protected AxisAlignedBB al() {
            return NMSBoundingBox.makeBB(this.npc, super.al());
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
        
        public void z_() {
            if (this.npc == null) {
                super.z_();
            }
            else {
                NMSImpl.setSize((net.minecraft.world.entity.Entity)this, this.X);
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
                this.npc.update();
                if (!this.npc.isProtected()) {
                    super.k();
                }
            }
            else {
                super.k();
            }
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
    }
}
