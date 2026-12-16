// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.entity.nonliving;

import net.minecraft.server.v1_8_R3.Block;
import org.bukkit.craftbukkit.v1_8_R3.event.CraftEventFactory;
import net.minecraft.server.v1_8_R3.Blocks;
import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.MathHelper;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.EnumParticle;
import net.minecraft.server.v1_8_R3.Material;
import net.citizensnpcs.nms.v1_8_R3.util.NMSImpl;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_8_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.World;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_8_R3.EntityBoat;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftBoat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Boat;
import net.citizensnpcs.nms.v1_8_R3.entity.MobEntityController;

public class BoatController extends MobEntityController
{
    public BoatController() {
        super(EntityBoatNPC.class);
    }
    
    public Boat getBukkitEntity() {
        return (Boat)super.getBukkitEntity();
    }
    
    public static class BoatNPC extends CraftBoat implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public BoatNPC(final EntityBoatNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityBoat)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class EntityBoatNPC extends EntityBoat implements NPCHolder
    {
        private double b;
        private final CitizensNPC npc;
        
        public EntityBoatNPC(final World world) {
            this(world, null);
        }
        
        public EntityBoatNPC(final World world, final NPC npc) {
            super(world);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public void collide(final net.minecraft.server.v1_8_R3.Entity entity) {
            super.collide(entity);
            if (this.npc != null) {
                Util.callCollisionEvent(this.npc, (Entity)entity.getBukkitEntity());
            }
        }
        
        public boolean d(final NBTTagCompound save) {
            return this.npc == null && super.d(save);
        }
        
        public void g(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.g(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(this.bukkitEntity instanceof NPCHolder)) {
                this.bukkitEntity = (CraftEntity)new BoatNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public void setSize(final float f, final float f1) {
            if (this.npc == null) {
                super.setSize(f, f1);
            }
            else {
                NMSImpl.setSize((net.minecraft.server.v1_8_R3.Entity)this, f, f1, this.justCreated);
            }
        }
        
        public void t_() {
            if (this.npc != null) {
                this.npc.update();
                this.updateBoat();
            }
            else {
                super.t_();
            }
        }
        
        private void updateBoat() {
            this.lastX = this.locX;
            this.lastY = this.locY;
            this.lastZ = this.locZ;
            final byte b0 = 5;
            double d0 = 0.0;
            for (int i = 0; i < b0; ++i) {
                final double d2 = this.getBoundingBox().b + (this.getBoundingBox().e - this.getBoundingBox().b) * (i + 0) / b0 - 0.125;
                final double d3 = this.getBoundingBox().b + (this.getBoundingBox().e - this.getBoundingBox().b) * (i + 1) / b0 - 0.125;
                final AxisAlignedBB axisalignedbb = new AxisAlignedBB(this.getBoundingBox().a, d2, this.getBoundingBox().c, this.getBoundingBox().d, d3, this.getBoundingBox().f);
                if (this.world.b(axisalignedbb, Material.WATER)) {
                    d0 += 1.0 / b0;
                }
            }
            final double d4 = Math.sqrt(this.motX * this.motX + this.motZ * this.motZ);
            if (d4 > 0.2975) {
                final double d5 = Math.cos(this.yaw * 3.141592653589793 / 180.0);
                final double d6 = Math.sin(this.yaw * 3.141592653589793 / 180.0);
                for (int j = 0; j < 1.0 + d4 * 60.0; ++j) {
                    final double d7 = this.random.nextFloat() * 2.0f - 1.0f;
                    final double d8 = (this.random.nextInt(2) * 2 - 1) * 0.7;
                    if (this.random.nextBoolean()) {
                        final double d9 = this.locX - d5 * d7 * 0.8 + d6 * d8;
                        final double d10 = this.locZ - d6 * d7 * 0.8 - d5 * d8;
                        this.world.addParticle(EnumParticle.WATER_SPLASH, d9, this.locY - 0.125, d10, this.motX, this.motY, this.motZ, new int[0]);
                    }
                    else {
                        final double d9 = this.locX + d5 + d6 * d7 * 0.7;
                        final double d10 = this.locZ + d6 - d5 * d7 * 0.7;
                        this.world.addParticle(EnumParticle.WATER_SPLASH, d9, this.locY - 0.125, d10, this.motX, this.motY, this.motZ, new int[0]);
                    }
                }
            }
            if (d0 < 1.0) {
                final double d11 = d0 * 2.0 - 1.0;
                this.motY += 0.04 * d11;
            }
            else {
                if (this.motY < 0.0) {
                    this.motY /= 2.0;
                }
                this.motY += 0.007;
            }
            if (this.passenger instanceof EntityLiving) {
                final EntityLiving entityliving = (EntityLiving)this.passenger;
                final float f = this.passenger.yaw + -entityliving.aZ * 90.0f;
                this.motX += -Math.sin(f * 3.1415927f / 180.0f) * this.b * entityliving.ba * 0.05000000074505806;
                this.motZ += Math.cos(f * 3.1415927f / 180.0f) * this.b * entityliving.ba * 0.05000000074505806;
            }
            else if (this.unoccupiedDeceleration >= 0.0) {
                this.motX *= this.unoccupiedDeceleration;
                this.motZ *= this.unoccupiedDeceleration;
                if (this.motX <= 1.0E-5) {
                    this.motX = 0.0;
                }
                if (this.motZ <= 1.0E-5) {
                    this.motZ = 0.0;
                }
            }
            double d5 = Math.sqrt(this.motX * this.motX + this.motZ * this.motZ);
            if (d5 > 0.35) {
                final double d12 = 0.35 / d5;
                this.motX *= d12;
                this.motZ *= d12;
                d5 = 0.35;
            }
            if (d5 > d4 && this.b < 0.35) {
                this.b += (0.35 - this.b) / 35.0;
                if (this.b > 0.35) {
                    this.b = 0.35;
                }
            }
            else {
                this.b -= (this.b - 0.07) / 35.0;
                if (this.b < 0.07) {
                    this.b = 0.07;
                }
            }
            for (int k = 0; k < 4; ++k) {
                final int l = MathHelper.floor(this.locX + (k % 2 - 0.5) * 0.8);
                final int j = MathHelper.floor(this.locZ + (k / 2 - 0.5) * 0.8);
                for (int i2 = 0; i2 < 2; ++i2) {
                    final int j2 = MathHelper.floor(this.locY) + i2;
                    final BlockPosition blockposition = new BlockPosition(l, j2, j);
                    final Block block = this.world.getType(blockposition).getBlock();
                    if (block == Blocks.SNOW_LAYER) {
                        if (!CraftEventFactory.callEntityChangeBlockEvent((net.minecraft.server.v1_8_R3.Entity)this, l, j2, j, Blocks.AIR, 0).isCancelled()) {
                            this.world.setAir(blockposition);
                            this.positionChanged = false;
                        }
                    }
                    else if (block == Blocks.WATERLILY && !CraftEventFactory.callEntityChangeBlockEvent((net.minecraft.server.v1_8_R3.Entity)this, l, j2, j, Blocks.AIR, 0).isCancelled()) {
                        this.world.setAir(blockposition, true);
                        this.positionChanged = false;
                    }
                }
            }
            if (this.onGround && !this.landBoats) {
                this.motX *= 0.5;
                this.motY *= 0.5;
                this.motZ *= 0.5;
            }
            this.move(this.motX, this.motY, this.motZ);
            if (!this.positionChanged || d4 <= 0.2975) {
                this.motX *= 0.99;
                this.motY *= 0.95;
                this.motZ *= 0.99;
            }
            this.pitch = 0.0f;
            double d6 = this.yaw;
            final double d13 = this.lastX - this.locX;
            final double d14 = this.lastZ - this.locZ;
            if (d13 * d13 + d14 * d14 > 0.001) {
                d6 = (float)(MathHelper.b(d14, d13) * 180.0 / 3.141592653589793);
            }
            double d15 = MathHelper.g(d6 - this.yaw);
            if (d15 > 20.0) {
                d15 = 20.0;
            }
            if (d15 < -20.0) {
                d15 = -20.0;
            }
            this.yaw += (float)d15;
        }
    }
}
