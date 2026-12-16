// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftFish;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_12_R1.util.NMSBoundingBox;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.EntityHuman;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_12_R1.World;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_12_R1.EntityFishingHook;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FishHook;
import net.citizensnpcs.nms.v1_12_R1.entity.MobEntityController;

public class FishingHookController extends MobEntityController
{
    public FishingHookController() {
        super(EntityFishingHookNPC.class);
    }
    
    public FishHook getBukkitEntity() {
        return (FishHook)super.getBukkitEntity();
    }
    
    public static class EntityFishingHookNPC extends EntityFishingHook implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityFishingHookNPC(final World world) {
            this(world, null);
        }
        
        public EntityFishingHookNPC(final World world, final NPC npc) {
            super(world, (EntityHuman)null);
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
                this.bukkitEntity = (CraftEntity)new FishingHookNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class FishingHookNPC extends CraftFish implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public FishingHookNPC(final EntityFishingHookNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityFishingHook)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
}
