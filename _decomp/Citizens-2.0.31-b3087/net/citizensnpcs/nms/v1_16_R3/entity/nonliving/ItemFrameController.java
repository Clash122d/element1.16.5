// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity.nonliving;

import org.bukkit.inventory.ItemStack;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftItemFrame;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import net.citizensnpcs.nms.v1_16_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.entity.ItemFrame;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.EnumDirection;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.EntityItemFrame;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.nms.v1_16_R3.entity.MobEntityController;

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
        
        public EntityItemFrameNPC(final EntityTypes<? extends EntityItemFrame> types, final World world) {
            this(types, world, null);
        }
        
        public EntityItemFrameNPC(final EntityTypes<? extends EntityItemFrame> types, final World world, final NPC npc) {
            super((EntityTypes)types, world);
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
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new ItemFrameNPC(this));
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
        
        public boolean survives() {
            return (this.npc != null && this.npc.isProtected()) || super.survives();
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
