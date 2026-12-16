// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity.nonliving;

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
import net.minecraft.server.v1_16_R3.EntityEgg;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import net.citizensnpcs.nms.v1_16_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEgg;
import org.bukkit.entity.Egg;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.World;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.npc.AbstractEntityController;

public class EggController extends AbstractEntityController
{
    public EggController() {
        super(EntityEggNPC.class);
    }
    
    @Override
    protected Entity createEntity(final Location at, final NPC npc) {
        final WorldServer ws = ((CraftWorld)at.getWorld()).getHandle();
        final EntityEggNPC handle = new EntityEggNPC((World)ws, npc, at.getX(), at.getY(), at.getZ());
        return (Entity)handle.getBukkitEntity();
    }
    
    public Egg getBukkitEntity() {
        return (Egg)super.getBukkitEntity();
    }
    
    public static class EggNPC extends CraftEgg implements ForwardingNPCHolder
    {
        public EggNPC(final EntityEggNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityEgg)entity);
        }
    }
    
    public static class EntityEggNPC extends EntityEgg implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityEggNPC(final EntityTypes<? extends EntityEgg> types, final World world) {
            this(types, world, null);
        }
        
        public EntityEggNPC(final EntityTypes<? extends EntityEgg> types, final World world, final NPC npc) {
            super((EntityTypes)types, world);
            this.npc = (CitizensNPC)npc;
        }
        
        public EntityEggNPC(final World world, final NPC npc, final double d0, final double d1, final double d2) {
            super(world, d0, d1, d2);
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
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new EggNPC(this));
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
                if (!this.npc.isProtected()) {
                    super.tick();
                }
            }
            else {
                super.tick();
            }
        }
    }
}
