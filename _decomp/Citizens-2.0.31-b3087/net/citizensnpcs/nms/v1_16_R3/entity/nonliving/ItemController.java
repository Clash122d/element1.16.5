// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftItem;
import net.minecraft.server.v1_16_R3.EntityHuman;
import org.bukkit.util.Vector;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import net.citizensnpcs.nms.v1_16_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityItem;
import org.bukkit.entity.Item;
import net.minecraft.server.v1_16_R3.World;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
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
        
        public EntityItemNPC(final EntityTypes<? extends EntityItem> types, final World world) {
            super((EntityTypes)types, world);
            this.npc = null;
        }
        
        public EntityItemNPC(final World world, final NPC npc, final double x, final double y, final double z, final net.minecraft.server.v1_16_R3.ItemStack stack) {
            super(world, x, y, z, stack);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public boolean a(final Tag<FluidType> tag, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.server.v1_16_R3.Entity)this, () -> super.a(tag, d0));
        }
        
        public void collide(final net.minecraft.server.v1_16_R3.Entity entity) {
            super.collide(entity);
            if (this.npc != null) {
                Util.callCollisionEvent(this.npc, (Entity)entity.getBukkitEntity());
            }
        }
        
        public boolean d(final NBTTagCompound save) {
            return this.npc == null && super.d(save);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new ItemNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public void i(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.i(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public void pickup(final EntityHuman entityhuman) {
            if (this.npc == null) {
                super.pickup(entityhuman);
            }
        }
        
        public void tick() {
            if (this.npc != null) {
                this.npc.update();
            }
            else {
                super.tick();
            }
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
