// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_19_R3.CraftServer;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftFallingBlock;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EnumMoveType;
import net.minecraft.core.Position;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_19_R3.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.entity.FallingBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.server.level.WorldServer;
import net.citizensnpcs.nms.v1_19_R3.util.NMSImpl;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.item.EntityFallingBlock;
import net.minecraft.world.entity.EntityTypes;
import org.bukkit.craftbukkit.v1_19_R3.util.CraftMagicNumbers;
import org.bukkit.inventory.ItemStack;
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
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
        final EntityFallingBlockNPC handle = new EntityFallingBlockNPC((EntityTypes<? extends EntityFallingBlock>)EntityTypes.L, (World)ws, npc);
        handle.e(at.getX(), at.getY(), at.getZ());
        handle.f(Vec3D.b);
        NMSImpl.setFallingBlockState(handle, id.o());
        return (Entity)handle.getBukkitEntity();
    }
    
    public FallingBlock getBukkitEntity() {
        return (FallingBlock)super.getBukkitEntity();
    }
    
    public static class EntityFallingBlockNPC extends EntityFallingBlock implements NPCHolder
    {
        private final CitizensNPC npc;
        private static final double EPSILON = 0.001;
        
        public EntityFallingBlockNPC(final EntityTypes<? extends EntityFallingBlock> types, final World level) {
            this(types, level, null);
        }
        
        public EntityFallingBlockNPC(final EntityTypes<? extends EntityFallingBlock> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new FallingBlockNPC(this));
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
        
        public void c_() {
            if (this.npc == null) {
                super.c_();
            }
            else {
                NMSImpl.setSize((net.minecraft.world.entity.Entity)this, this.al);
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
            if (this.npc != null) {
                this.npc.update();
                Vec3D mot = this.dj();
                if (Math.abs(mot.c) > 0.001 || Math.abs(mot.d) > 0.001 || Math.abs(mot.e) > 0.001) {
                    mot = mot.d(0.98, 0.98, 0.98);
                    this.f(mot);
                    this.a(EnumMoveType.a, mot);
                }
            }
            else {
                super.l();
            }
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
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
