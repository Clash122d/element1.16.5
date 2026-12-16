// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.entity.nonliving;

import org.bukkit.inventory.ItemStack;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftItemFrame;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_12_R1.util.NMSBoundingBox;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.World;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.entity.ItemFrame;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.minecraft.server.v1_12_R1.EnumDirection;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import net.minecraft.server.v1_12_R1.EntityItemFrame;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.nms.v1_12_R1.entity.MobEntityController;

public class ItemFrameController extends MobEntityController
{
    public ItemFrameController() {
        super(EntityItemFrameNPC.class);
    }
    
    @Override
    protected Entity createEntity(final Location at, final NPC npc) {
        final Entity e = super.createEntity(at, npc);
        final EntityItemFrame item = (EntityItemFrame)((CraftEntity)e).getHandle();
        item.setDirection(EnumDirection.EAST);
        item.blockPosition = new BlockPosition(at.getX(), at.getY(), at.getZ());
        return e;
    }
    
    public ItemFrame getBukkitEntity() {
        return (ItemFrame)super.getBukkitEntity();
    }
    
    public static class EntityItemFrameNPC extends EntityItemFrame implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityItemFrameNPC(final World world) {
            this(world, null);
        }
        
        public EntityItemFrameNPC(final World world, final NPC npc) {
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
                this.bukkitEntity = (CraftEntity)new ItemFrameNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public boolean survives() {
            return (this.npc != null && this.npc.isProtected()) || super.survives();
        }
    }
    
    public static class ItemFrameNPC extends CraftItemFrame implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public ItemFrameNPC(final EntityItemFrameNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityItemFrame)entity);
            this.npc = entity.npc;
            this.setItem((ItemStack)this.npc.getItemProvider().get());
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
}
