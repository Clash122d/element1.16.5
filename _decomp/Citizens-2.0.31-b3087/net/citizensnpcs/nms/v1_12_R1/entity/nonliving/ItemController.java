// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftItem;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.minecraft.server.v1_12_R1.EntityHuman;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_12_R1.util.NMSBoundingBox;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_12_R1.EntityItem;
import org.bukkit.entity.Item;
import net.minecraft.server.v1_12_R1.World;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.npc.AbstractEntityController;

public class ItemController extends AbstractEntityController
{
    public ItemController() {
        super(EntityItemNPC.class);
    }
    
    @Override
    protected Entity createEntity(final Location at, final NPC npc) {
        final EntityItemNPC handle = new EntityItemNPC((World)((CraftWorld)at.getWorld()).getHandle(), npc, at.getX(), at.getY(), at.getZ(), CraftItemStack.asNMSCopy((ItemStack)npc.getItemProvider().get()));
        return (Entity)handle.getBukkitEntity();
    }
    
    public Item getBukkitEntity() {
        return (Item)super.getBukkitEntity();
    }
    
    public static class EntityItemNPC extends EntityItem implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityItemNPC(final World world) {
            super(world);
            this.npc = null;
        }
        
        public EntityItemNPC(final World world, final NPC npc, final double x, final double y, final double z, final net.minecraft.server.v1_12_R1.ItemStack stack) {
            super(world, x, y, z, stack);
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
        
        public void d(final EntityHuman entityhuman) {
            if (this.npc == null) {
                super.d(entityhuman);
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
                this.bukkitEntity = (CraftEntity)new ItemNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class ItemNPC extends CraftItem implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public ItemNPC(final EntityItemNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityItem)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
}
