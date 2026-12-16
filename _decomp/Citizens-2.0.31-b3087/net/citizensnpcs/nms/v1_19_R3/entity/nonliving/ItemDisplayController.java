// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_19_R3.CraftServer;
import net.citizensnpcs.nms.v1_19_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftItemDisplay;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.core.Position;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_19_R3.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.nms.v1_19_R3.util.NMSImpl;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.craftbukkit.v1_19_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.Display;
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.nms.v1_19_R3.entity.MobEntityController;

public class ItemDisplayController extends MobEntityController
{
    public ItemDisplayController() {
        super(EntityItemDisplayNPC.class);
    }
    
    @Override
    protected Entity createEntity(final Location at, final NPC npc) {
        final EntityItemDisplayNPC handle = new EntityItemDisplayNPC((EntityTypes<? extends Display.ItemDisplay>)EntityTypes.ae, (World)((CraftWorld)at.getWorld()).getHandle(), npc);
        if (npc != null) {
            handle.a(CraftItemStack.asNMSCopy((ItemStack)npc.getItemProvider().get()));
        }
        return (Entity)handle.getBukkitEntity();
    }
    
    public ItemDisplay getBukkitEntity() {
        return (ItemDisplay)super.getBukkitEntity();
    }
    
    public static class EntityItemDisplayNPC extends Display.ItemDisplay implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityItemDisplayNPC(final EntityTypes<? extends Display.ItemDisplay> types, final World level) {
            this(types, level, null);
        }
        
        public EntityItemDisplayNPC(final EntityTypes<? extends Display.ItemDisplay> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new ItemDisplayNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public boolean bn() {
            return (this.npc == null) ? super.bn() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
        }
        
        protected AxisAlignedBB am() {
            return NMSBoundingBox.makeBB(this.npc, super.am());
        }
        
        public void j(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.j(vector.getX(), vector.getY(), vector.getZ());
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
        
        public net.minecraft.world.entity.Entity teleportTo(final WorldServer worldserver, final Position location) {
            if (this.npc == null) {
                return super.teleportTo(worldserver, location);
            }
            return NMSImpl.teleportAcrossWorld((net.minecraft.world.entity.Entity)this, worldserver, location);
        }
        
        public void l() {
            super.l();
            if (this.npc != null) {
                this.npc.update();
            }
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
    }
    
    public static class ItemDisplayNPC extends CraftItemDisplay implements ForwardingNPCHolder
    {
        public ItemDisplayNPC(final EntityItemDisplayNPC entity) {
            super((CraftServer)Bukkit.getServer(), (Display.ItemDisplay)entity);
        }
    }
}
