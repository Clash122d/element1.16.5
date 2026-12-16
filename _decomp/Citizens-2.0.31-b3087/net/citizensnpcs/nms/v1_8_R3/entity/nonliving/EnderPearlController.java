// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.entity.nonliving;

import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_8_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.World;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_8_R3.EntityEnderPearl;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EnderPearl;
import net.citizensnpcs.nms.v1_8_R3.entity.MobEntityController;

public class EnderPearlController extends MobEntityController
{
    public EnderPearlController() {
        super(EntityEnderPearlNPC.class);
    }
    
    public EnderPearl getBukkitEntity() {
        return (EnderPearl)super.getBukkitEntity();
    }
    
    public static class EnderPearlNPC extends CraftEnderPearl implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EnderPearlNPC(final EntityEnderPearlNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityEnderPearl)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class EntityEnderPearlNPC extends EntityEnderPearl implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityEnderPearlNPC(final World world) {
            this(world, null);
        }
        
        public EntityEnderPearlNPC(final World world, final NPC npc) {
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
                this.bukkitEntity = (CraftEntity)new EnderPearlNPC(this);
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
}
