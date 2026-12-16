// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftItem;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.minecraft.world.entity.player.EntityHuman;
import net.citizensnpcs.nms.v1_18_R2.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import net.minecraft.world.entity.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.item.EntityItem;
import org.bukkit.entity.Item;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_18_R2.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import org.bukkit.craftbukkit.v1_18_R2.CraftWorld;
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
        
        public EntityItemNPC(final EntityTypes<? extends EntityItem> types, final World level) {
            super((EntityTypes)types, level);
            this.npc = null;
        }
        
        public EntityItemNPC(final World world, final NPC npc, final double x, final double y, final double z, final net.minecraft.world.item.ItemStack stack) {
            super(world, x, y, z, stack);
            this.npc = (CitizensNPC)npc;
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new ItemNPC(this));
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
        
        public void b(final EntityHuman entityhuman) {
            if (this.npc == null) {
                super.b(entityhuman);
            }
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
            }
            else {
                super.k();
            }
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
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
