// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftSmallFireball;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_8_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_8_R3.World;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_8_R3.EntitySmallFireball;
import org.bukkit.entity.Entity;
import org.bukkit.entity.SmallFireball;
import net.citizensnpcs.nms.v1_8_R3.entity.MobEntityController;

public class SmallFireballController extends MobEntityController
{
    public SmallFireballController() {
        super(EntitySmallFireballNPC.class);
    }
    
    public SmallFireball getBukkitEntity() {
        return (SmallFireball)super.getBukkitEntity();
    }
    
    public static class EntitySmallFireballNPC extends EntitySmallFireball implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntitySmallFireballNPC(final World world) {
            this(world, null);
        }
        
        public EntitySmallFireballNPC(final World world, final NPC npc) {
            super(world);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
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
        
        public void g(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.g(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(this.bukkitEntity instanceof NPCHolder)) {
                this.bukkitEntity = (CraftEntity)new SmallFireballNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public void t_() {
            if (this.npc != null) {
                this.npc.update();
                if (!this.npc.isProtected()) {
                    super.t_();
                }
            }
            else {
                super.t_();
            }
        }
    }
    
    public static class SmallFireballNPC extends CraftSmallFireball implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public SmallFireballNPC(final EntitySmallFireballNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntitySmallFireball)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
}
