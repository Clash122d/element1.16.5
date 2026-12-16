// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.entity.nonliving;

import net.minecraft.server.v1_8_R3.EntityMinecartAbstract;
import net.citizensnpcs.nms.v1_8_R3.util.NMSImpl;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_8_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_8_R3.World;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_8_R3.EntityMinecartMobSpawner;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Minecart;
import net.citizensnpcs.nms.v1_8_R3.entity.MobEntityController;

public class MinecartSpawnerController extends MobEntityController
{
    public MinecartSpawnerController() {
        super(EntityMinecartSpawnerNPC.class);
    }
    
    public Minecart getBukkitEntity() {
        return (Minecart)super.getBukkitEntity();
    }
    
    public static class EntityMinecartSpawnerNPC extends EntityMinecartMobSpawner implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityMinecartSpawnerNPC(final World world) {
            this(world, null);
        }
        
        public EntityMinecartSpawnerNPC(final World world, final NPC npc) {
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
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public void t_() {
            super.t_();
            if (this.npc != null) {
                this.npc.update();
                NMSImpl.minecartItemLogic((EntityMinecartAbstract)this);
            }
        }
    }
}
