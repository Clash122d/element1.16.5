// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.entity;

import java.util.List;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.versioned.EnderDragonTrait;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_8_R3.Vec3D;
import net.minecraft.server.v1_8_R3.DamageSource;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_8_R3.EntityInsentient;
import net.citizensnpcs.nms.v1_8_R3.util.NMSImpl;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.nms.v1_8_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.World;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_8_R3.EntityEnderDragon;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEnderDragon;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EnderDragon;

public class EnderDragonController extends MobEntityController
{
    public EnderDragonController() {
        super(EntityEnderDragonNPC.class);
    }
    
    public EnderDragon getBukkitEntity() {
        return (EnderDragon)super.getBukkitEntity();
    }
    
    public static class EnderDragonNPC extends CraftEnderDragon implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EnderDragonNPC(final EntityEnderDragonNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityEnderDragon)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class EntityEnderDragonNPC extends EntityEnderDragon implements NPCHolder
    {
        private final CitizensNPC npc;
        private static final MethodHandle HURT;
        private static final MethodHandle KNOCKBACK;
        
        public EntityEnderDragonNPC(final World world) {
            this(world, null);
        }
        
        public EntityEnderDragonNPC(final World world, final NPC npc) {
            super(world);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public void a(final net.minecraft.server.v1_8_R3.Entity entity, final float strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, strength, dx, dz, evt -> super.a(entity, (float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        public int aE() {
            return NMS.getFallDistance(this.npc, super.aE());
        }
        
        protected String bo() {
            return NMSImpl.getSoundEffect(this.npc, super.bo(), NPC.Metadata.HURT_SOUND);
        }
        
        protected String bp() {
            return NMSImpl.getSoundEffect(this.npc, super.bp(), NPC.Metadata.DEATH_SOUND);
        }
        
        public boolean cc() {
            return NMSImpl.isLeashed(this.npc, () -> super.cc(), (EntityInsentient)this);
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
        
        protected void D() {
            if (this.npc == null) {
                super.D();
            }
        }
        
        protected boolean dealDamage(final DamageSource source, final float f) {
            if (this.npc == null) {
                return super.dealDamage(source, f);
            }
            final Vec3D old = new Vec3D(this.motX, this.motY, this.motZ);
            final boolean res = super.dealDamage(source, f);
            this.motX = old.a;
            this.motY = old.b;
            this.motZ = old.c;
            return res;
        }
        
        public void g(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.g(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(this.bukkitEntity instanceof NPCHolder)) {
                this.bukkitEntity = (CraftEntity)new EnderDragonNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public void m() {
            if (this.npc != null) {
                this.npc.update();
                if (this.bl < 0) {
                    for (int i = 0; i < this.bk.length; ++i) {
                        this.bk[i][0] = this.yaw;
                        this.bk[i][1] = this.locY;
                    }
                }
                if (++this.bl == this.bk.length) {
                    this.bl = 0;
                }
                this.bk[this.bl][0] = this.yaw;
                this.bk[this.bl][1] = this.locY;
                final float[][] pos = NMS.calculateDragonPositions(this.yaw, new double[][] { this.b(0, 1.0f), this.b(5, 1.0f), this.b(10, 1.0f), this.b(12, 1.0f), this.b(14, 1.0f), this.b(16, 1.0f) });
                for (int j = 0; j < this.children.length; ++j) {
                    final Vec3D vec3 = new Vec3D(this.children[j].locX, this.children[j].locY, this.children[j].locZ);
                    this.children[j].setPosition(this.locX + pos[j][0], this.locY + pos[j][1], this.locZ + pos[j][2]);
                    this.children[j].lastX = vec3.a;
                    this.children[j].lastY = vec3.b;
                    this.children[j].lastZ = vec3.c;
                }
                if (this.getBukkitEntity().getPassenger() != null) {
                    this.yaw = this.getBukkitEntity().getPassenger().getLocation().getYaw() - 180.0f;
                }
                if (this.motX != 0.0 || this.motY != 0.0 || this.motZ != 0.0) {
                    this.motX *= 0.98;
                    this.motY *= 0.98;
                    this.motZ *= 0.98;
                    if (this.getBukkitEntity().getPassenger() == null) {
                        this.yaw = Util.getDragonYaw((Entity)this.getBukkitEntity(), this.motX, this.motZ);
                    }
                    this.setPosition(this.locX + this.motX, this.locY + this.motY, this.locZ + this.motZ);
                }
                if (this.npc.hasTrait(EnderDragonTrait.class) && this.npc.getOrAddTrait(EnderDragonTrait.class).isDestroyWalls() && NMSImpl.ENDERDRAGON_CHECK_WALLS != null) {
                    for (int k = 0; k < 3; ++k) {
                        try {
                            this.bx |= NMSImpl.ENDERDRAGON_CHECK_WALLS.invoke(this, this.children[k].getBoundingBox());
                        }
                        catch (final Throwable e) {
                            e.printStackTrace();
                        }
                    }
                }
                if (this.npc.data().get(NPC.Metadata.COLLIDABLE, false)) {
                    try {
                        EntityEnderDragonNPC.KNOCKBACK.invoke(this, this.world.getEntities((net.minecraft.server.v1_8_R3.Entity)this, this.children[6].getBoundingBox().grow(4.0, 2.0, 4.0).c(0.0, -2.0, 0.0)));
                        EntityEnderDragonNPC.KNOCKBACK.invoke(this, this.world.getEntities((net.minecraft.server.v1_8_R3.Entity)this, this.children[7].getBoundingBox().grow(4.0, 2.0, 4.0).c(0.0, -2.0, 0.0)));
                        EntityEnderDragonNPC.HURT.invoke(this, this.world.getEntities((net.minecraft.server.v1_8_R3.Entity)this, this.children[0].getBoundingBox().grow(1.0, 1.0, 1.0)));
                        EntityEnderDragonNPC.HURT.invoke(this, this.world.getEntities((net.minecraft.server.v1_8_R3.Entity)this, this.children[1].getBoundingBox().grow(1.0, 1.0, 1.0)));
                    }
                    catch (final Throwable t) {
                        t.printStackTrace();
                    }
                }
            }
            else {
                super.m();
            }
        }
        
        protected String z() {
            return NMSImpl.getSoundEffect(this.npc, super.z(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        static {
            HURT = NMS.getMethodHandle(EntityEnderDragon.class, "b", true, List.class);
            KNOCKBACK = NMS.getMethodHandle(EntityEnderDragon.class, "a", true, List.class);
        }
    }
}
