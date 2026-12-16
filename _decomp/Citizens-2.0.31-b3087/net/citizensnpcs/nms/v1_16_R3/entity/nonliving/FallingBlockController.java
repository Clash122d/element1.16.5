// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftFallingBlock;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.EnumMoveType;
import org.bukkit.util.Vector;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import net.citizensnpcs.nms.v1_16_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityFallingBlock;
import org.bukkit.entity.FallingBlock;
import net.minecraft.server.v1_16_R3.Block;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.World;
import org.bukkit.craftbukkit.v1_16_R3.util.CraftMagicNumbers;
import org.bukkit.inventory.ItemStack;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.npc.AbstractEntityController;

public class FallingBlockController extends AbstractEntityController
{
    public FallingBlockController() {
        super(EntityFallingBlockNPC.class);
    }
    
    @Override
    protected Entity createEntity(final Location at, final NPC npc) {
        final WorldServer ws = ((CraftWorld)at.getWorld()).getHandle();
        final Block id = CraftMagicNumbers.getBlock(npc.getItemProvider().get().getType());
        final EntityFallingBlockNPC handle = new EntityFallingBlockNPC((World)ws, npc, at.getX(), at.getY(), at.getZ(), id.getBlockData());
        return (Entity)handle.getBukkitEntity();
    }
    
    public FallingBlock getBukkitEntity() {
        return (FallingBlock)super.getBukkitEntity();
    }
    
    public static class EntityFallingBlockNPC extends EntityFallingBlock implements NPCHolder
    {
        private final CitizensNPC npc;
        private static final double EPSILON = 0.001;
        
        public EntityFallingBlockNPC(final EntityTypes<? extends EntityFallingBlock> types, final World world) {
            this(types, world, null);
        }
        
        public EntityFallingBlockNPC(final EntityTypes<? extends EntityFallingBlock> types, final World world, final NPC npc) {
            super((EntityTypes)types, world);
            this.npc = (CitizensNPC)npc;
        }
        
        public EntityFallingBlockNPC(final World world, final NPC npc, final double d0, final double d1, final double d2, final IBlockData data) {
            super(world, d0, d1, d2, data);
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
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new FallingBlockNPC(this));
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
        
        public void tick() {
            if (this.npc != null) {
                this.npc.update();
                Vec3D mot = this.getMot();
                if (Math.abs(mot.getX()) > 0.001 || Math.abs(mot.getY()) > 0.001 || Math.abs(mot.getZ()) > 0.001) {
                    mot = mot.d(0.98, 0.98, 0.98);
                    this.setMot(mot);
                    this.move(EnumMoveType.SELF, mot);
                }
            }
            else {
                super.tick();
            }
        }
        
        public void updateSize() {
            if (this.npc == null) {
                super.updateSize();
            }
            else {
                NMSImpl.setSize((net.minecraft.server.v1_16_R3.Entity)this, this.justCreated);
            }
        }
    }
    
    public static class FallingBlockNPC extends CraftFallingBlock implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public FallingBlockNPC(final EntityFallingBlockNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityFallingBlock)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
}
