// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.entity.nonliving;

import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_12_R1.util.NMSBoundingBox;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.World;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_12_R1.EntityAreaEffectCloud;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftAreaEffectCloud;
import org.bukkit.entity.Entity;
import org.bukkit.entity.AreaEffectCloud;
import net.citizensnpcs.nms.v1_12_R1.entity.MobEntityController;

public class AreaEffectCloudController extends MobEntityController
{
    public AreaEffectCloudController() {
        super(EntityAreaEffectCloudNPC.class);
    }
    
    public AreaEffectCloud getBukkitEntity() {
        return (AreaEffectCloud)super.getBukkitEntity();
    }
    
    public static class AreaEffectCloudNPC extends CraftAreaEffectCloud implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public AreaEffectCloudNPC(final EntityAreaEffectCloudNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityAreaEffectCloud)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class EntityAreaEffectCloudNPC extends EntityAreaEffectCloud implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityAreaEffectCloudNPC(final World world) {
            this(world, null);
        }
        
        public EntityAreaEffectCloudNPC(final World world, final NPC npc) {
            super(world);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public void B_() {
            if (this.npc != null) {
                this.npc.update();
            }
            else {
                super.B_();
            }
        }
        
        public void collide(final net.minecraft.server.v1_12_R1.Entity entity) {
            super.collide(entity);
            if (this.npc != null) {
                Util.callCollisionEvent(this.npc, (Entity)entity.getBukkitEntity());
            }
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
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(this.bukkitEntity instanceof NPCHolder)) {
                this.bukkitEntity = (CraftEntity)new AreaEffectCloudNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
}
