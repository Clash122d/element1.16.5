// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity;

import java.util.List;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.server.v1_16_R3.EntityMinecartAbstract;
import net.minecraft.server.v1_16_R3.EntityBoat;
import net.minecraft.server.v1_16_R3.EntityComplexPart;
import net.minecraft.server.v1_16_R3.IEntitySelector;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.versioned.EnderDragonTrait;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_16_R3.SoundEffect;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.DragonControllerPhase;
import net.minecraft.server.v1_16_R3.DamageSource;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.nms.v1_16_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityTypes;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityEnderDragon;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import net.citizensnpcs.nms.v1_16_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEnderDragon;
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
    
    public static class EnderDragonNPC extends CraftEnderDragon implements ForwardingNPCHolder
    {
        public EnderDragonNPC(final EntityEnderDragonNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityEnderDragon)entity);
        }
    }
    
    public static class EntityEnderDragonNPC extends EntityEnderDragon implements NPCHolder
    {
        private final CitizensNPC npc;
        private static final MethodHandle HURT;
        private static final MethodHandle KNOCKBACK;
        
        public EntityEnderDragonNPC(final EntityTypes<? extends EntityEnderDragon> types, final World world) {
            this(types, world, null);
        }
        
        public EntityEnderDragonNPC(final EntityTypes<? extends EntityEnderDragon> types, final World world, final NPC npc) {
            super((EntityTypes)types, world);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public void a(final float strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, strength, dx, dz, evt -> super.a((float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        public boolean a(final Tag<FluidType> tag, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.server.v1_16_R3.Entity)this, () -> super.a(tag, d0));
        }
        
        public int bP() {
            return NMS.getFallDistance(this.npc, super.bP());
        }
        
        public void checkDespawn() {
            if (this.npc == null) {
                super.checkDespawn();
            }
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
        
        protected boolean dealDamage(final DamageSource source, final float f) {
            if (this.npc == null) {
                return super.dealDamage(source, f);
            }
            final Vec3D old = this.getMot();
            final boolean res = super.dealDamage(source, f);
            if (this.getDragonControllerManager().a().getControllerPhase() == DragonControllerPhase.HOVER) {
                this.setMot(old);
            }
            return res;
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new EnderDragonNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        protected SoundEffect getSoundAmbient() {
            return NMSImpl.getSoundEffect(this.npc, super.getSoundAmbient(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        protected SoundEffect getSoundDeath() {
            return NMSImpl.getSoundEffect(this.npc, super.getSoundDeath(), NPC.Metadata.DEATH_SOUND);
        }
        
        protected SoundEffect getSoundHurt(final DamageSource damagesource) {
            return NMSImpl.getSoundEffect(this.npc, super.getSoundHurt(damagesource), NPC.Metadata.HURT_SOUND);
        }
        
        public void i(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.i(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public boolean isLeashed() {
            return NMSImpl.isLeashed(this.npc, () -> super.isLeashed(), (EntityInsentient)this);
        }
        
        public void movementTick() {
            if (this.npc != null) {
                this.npc.update();
                NMSImpl.updateMinecraftAIState(this.npc, (EntityInsentient)this);
            }
            if (this.npc != null && !this.npc.useMinecraftAI()) {
                if (this.dl()) {
                    this.setHealth(0.0f);
                    return;
                }
                if (this.d < 0) {
                    for (int i = 0; i < this.c.length; ++i) {
                        this.c[i][0] = this.yaw;
                        this.c[i][1] = this.locY();
                    }
                }
                if (++this.d == this.c.length) {
                    this.d = 0;
                }
                this.c[this.d][0] = this.yaw;
                this.c[this.d][1] = this.locY();
                final float[][] pos = NMS.calculateDragonPositions(this.yaw, new double[][] { this.a(0, 1.0f), this.a(5, 1.0f), this.a(10, 1.0f), this.a(12, 1.0f), this.a(14, 1.0f), this.a(16, 1.0f) });
                for (int j = 0; j < this.children.length; ++j) {
                    final Vec3D vec3 = new Vec3D(this.children[j].locX(), this.children[j].locY(), this.children[j].locZ());
                    this.children[j].setPosition(this.locX() + pos[j][0], this.locY() + pos[j][1], this.locZ() + pos[j][2]);
                    final EntityComplexPart entityComplexPart = this.children[j];
                    final EntityComplexPart entityComplexPart2 = this.children[j];
                    final double x = vec3.x;
                    entityComplexPart2.D = x;
                    entityComplexPart.lastX = x;
                    final EntityComplexPart entityComplexPart3 = this.children[j];
                    final EntityComplexPart entityComplexPart4 = this.children[j];
                    final double y = vec3.y;
                    entityComplexPart4.E = y;
                    entityComplexPart3.lastY = y;
                    final EntityComplexPart entityComplexPart5 = this.children[j];
                    final EntityComplexPart entityComplexPart6 = this.children[j];
                    final double z = vec3.z;
                    entityComplexPart6.F = z;
                    entityComplexPart5.lastZ = z;
                }
                if (this.getRidingPassenger() != null) {
                    this.yaw = this.getRidingPassenger().getBukkitYaw() - 180.0f;
                }
                Vec3D mot = this.getMot();
                if (mot.getX() != 0.0 || mot.getY() != 0.0 || mot.getZ() != 0.0) {
                    mot = mot.d(0.98, 0.98, 0.98);
                    if (this.getRidingPassenger() == null) {
                        this.yaw = Util.getDragonYaw((Entity)this.getBukkitEntity(), mot.x, mot.z);
                    }
                    this.setPosition(this.locX() + mot.getX(), this.locY() + mot.getY(), this.locZ() + mot.getZ());
                    this.setMot(mot);
                }
                if (this.npc.hasTrait(EnderDragonTrait.class) && this.npc.getOrAddTrait(EnderDragonTrait.class).isDestroyWalls() && NMSImpl.ENDERDRAGON_CHECK_WALLS != null) {
                    for (int k = 0; k < 3; ++k) {
                        try {
                            this.br |= NMSImpl.ENDERDRAGON_CHECK_WALLS.invoke(this, this.children[k].getBoundingBox());
                        }
                        catch (final Throwable e) {
                            e.printStackTrace();
                        }
                    }
                }
                if (this.npc.data().get(NPC.Metadata.COLLIDABLE, false)) {
                    try {
                        EntityEnderDragonNPC.KNOCKBACK.invoke(this, this.world.getEntities((net.minecraft.server.v1_16_R3.Entity)this, this.children[6].getBoundingBox().grow(4.0, 2.0, 4.0).d(0.0, -2.0, 0.0), IEntitySelector.e));
                        EntityEnderDragonNPC.KNOCKBACK.invoke(this, this.world.getEntities((net.minecraft.server.v1_16_R3.Entity)this, this.children[7].getBoundingBox().grow(4.0, 2.0, 4.0).d(0.0, -2.0, 0.0), IEntitySelector.e));
                        EntityEnderDragonNPC.HURT.invoke(this, this.world.getEntities((net.minecraft.server.v1_16_R3.Entity)this, this.children[0].getBoundingBox().g(1.0), IEntitySelector.e));
                        EntityEnderDragonNPC.HURT.invoke(this, this.world.getEntities((net.minecraft.server.v1_16_R3.Entity)this, this.children[1].getBoundingBox().g(1.0), IEntitySelector.e));
                    }
                    catch (final Throwable t) {
                        t.printStackTrace();
                    }
                }
            }
            else {
                super.movementTick();
            }
        }
        
        protected boolean n(final net.minecraft.server.v1_16_R3.Entity entity) {
            if (this.npc != null && (entity instanceof EntityBoat || entity instanceof EntityMinecartAbstract)) {
                return !this.npc.isProtected();
            }
            return super.n(entity);
        }
        
        static {
            HURT = NMS.getMethodHandle(EntityEnderDragon.class, "b", true, List.class);
            KNOCKBACK = NMS.getMethodHandle(EntityEnderDragon.class, "a", true, List.class);
        }
    }
}
