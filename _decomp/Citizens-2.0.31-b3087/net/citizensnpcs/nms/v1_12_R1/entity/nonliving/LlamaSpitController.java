// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftLlamaSpit;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_12_R1.util.NMSBoundingBox;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.EntityLlama;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_12_R1.EntityLlamaSpit;
import org.bukkit.entity.LlamaSpit;
import net.minecraft.server.v1_12_R1.WorldServer;
import net.minecraft.server.v1_12_R1.World;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.npc.AbstractEntityController;

public class LlamaSpitController extends AbstractEntityController
{
    public LlamaSpitController() {
        super(EntityLlamaSpitNPC.class);
    }
    
    @Override
    protected Entity createEntity(final Location at, final NPC npc) {
        final WorldServer ws = ((CraftWorld)at.getWorld()).getHandle();
        final EntityLlamaSpitNPC handle = new EntityLlamaSpitNPC((World)ws, npc);
        handle.setPositionRotation(at.getX(), at.getY(), at.getZ(), at.getPitch(), at.getYaw());
        return (Entity)handle.getBukkitEntity();
    }
    
    public LlamaSpit getBukkitEntity() {
        return (LlamaSpit)super.getBukkitEntity();
    }
    
    public static class EntityLlamaSpitNPC extends EntityLlamaSpit implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityLlamaSpitNPC(final World world) {
            this(world, null);
        }
        
        public EntityLlamaSpitNPC(final World world, final NPC npc) {
            super(world);
            this.npc = (CitizensNPC)npc;
        }
        
        public EntityLlamaSpitNPC(final World world, final NPC npc, final EntityLlama entity) {
            super(world, entity);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public void B_() {
            if (this.npc != null) {
                this.npc.update();
                if (!this.npc.isProtected()) {
                    super.B_();
                }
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
                this.bukkitEntity = (CraftEntity)new LlamaSpitNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class LlamaSpitNPC extends CraftLlamaSpit implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public LlamaSpitNPC(final EntityLlamaSpitNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityLlamaSpit)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
}
