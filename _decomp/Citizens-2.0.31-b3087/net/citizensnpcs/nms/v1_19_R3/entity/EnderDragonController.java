// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.entity;

import java.util.List;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.core.Position;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.entity.boss.enderdragon.phases.DragonControllerPhase;
import org.bukkit.util.Vector;
import net.citizensnpcs.nms.v1_19_R3.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.damagesource.DamageSource;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.entity.vehicle.EntityMinecartAbstract;
import net.minecraft.world.entity.vehicle.EntityBoat;
import net.minecraft.world.entity.boss.EntityComplexPart;
import net.minecraft.world.entity.IEntitySelector;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.versioned.EnderDragonTrait;
import net.citizensnpcs.util.Util;
import net.minecraft.world.phys.Vec3D;
import net.citizensnpcs.util.NMS;
import net.minecraft.world.entity.EntityInsentient;
import net.citizensnpcs.nms.v1_19_R3.util.NMSImpl;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.boss.enderdragon.EntityEnderDragon;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_19_R3.CraftServer;
import net.citizensnpcs.nms.v1_19_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEnderDragon;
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
        
        public EntityEnderDragonNPC(final EntityTypes<? extends EntityEnderDragon> types, final World level) {
            this(types, level, null);
        }
        
        public EntityEnderDragonNPC(final EntityTypes<? extends EntityEnderDragon> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
        }
        
        public void b_() {
            if (this.npc != null) {
                NMSImpl.updateMinecraftAIState(this.npc, (EntityInsentient)this);
                this.npc.update();
            }
            if (this.npc != null && !this.npc.useMinecraftAI()) {
                if (this.ep()) {
                    this.c(0.0f);
                    return;
                }
                if (this.d < 0) {
                    for (int i = 0; i < this.c.length; ++i) {
                        this.c[i][0] = this.dw();
                        this.c[i][1] = this.dn();
                    }
                }
                if (++this.d == this.c.length) {
                    this.d = 0;
                }
                this.c[this.d][0] = this.dw();
                this.c[this.d][1] = this.dn();
                final float[][] pos = NMS.calculateDragonPositions(this.dw(), new double[][] { this.a(0, 1.0f), this.a(5, 1.0f), this.a(10, 1.0f), this.a(12, 1.0f), this.a(14, 1.0f), this.a(16, 1.0f) });
                for (int j = 0; j < this.ce.length; ++j) {
                    final Vec3D vec3 = new Vec3D(this.ce[j].dl(), this.ce[j].dn(), this.ce[j].dr());
                    this.ce[j].e(this.dl() + pos[j][0], this.dn() + pos[j][1], this.dr() + pos[j][2]);
                    final EntityComplexPart entityComplexPart = this.ce[j];
                    final EntityComplexPart entityComplexPart2 = this.ce[j];
                    final double c = vec3.c;
                    entityComplexPart2.ab = c;
                    entityComplexPart.I = c;
                    final EntityComplexPart entityComplexPart3 = this.ce[j];
                    final EntityComplexPart entityComplexPart4 = this.ce[j];
                    final double d = vec3.d;
                    entityComplexPart4.ac = d;
                    entityComplexPart3.J = d;
                    final EntityComplexPart entityComplexPart5 = this.ce[j];
                    final EntityComplexPart entityComplexPart6 = this.ce[j];
                    final double e2 = vec3.e;
                    entityComplexPart6.ad = e2;
                    entityComplexPart5.K = e2;
                }
                if (this.cN() != null) {
                    this.f(this.cN().getBukkitYaw() - 180.0f);
                }
                Vec3D mot = this.dj();
                if (mot.c != 0.0 || mot.d != 0.0 || mot.e != 0.0) {
                    mot = mot.d(0.98, 0.91, 0.98);
                    if (this.cN() == null) {
                        this.f(Util.getDragonYaw((Entity)this.getBukkitEntity(), mot.c, mot.e));
                    }
                    this.e(this.dl() + mot.c, this.dn() + mot.d, this.dr() + mot.e);
                    this.f(mot);
                }
                if (this.npc.hasTrait(EnderDragonTrait.class) && this.npc.getOrAddTrait(EnderDragonTrait.class).isDestroyWalls() && NMSImpl.ENDERDRAGON_CHECK_WALLS != null) {
                    for (int k = 0; k < 3; ++k) {
                        try {
                            this.bT |= NMSImpl.ENDERDRAGON_CHECK_WALLS.invoke(this, this.ce[k].cD());
                        }
                        catch (final Throwable e) {
                            e.printStackTrace();
                        }
                    }
                }
                if (this.npc.data().get(NPC.Metadata.COLLIDABLE, false)) {
                    try {
                        EntityEnderDragonNPC.KNOCKBACK.invoke(this, this.H.a((net.minecraft.world.entity.Entity)this, this.ce[6].cD().c(4.0, 2.0, 4.0).d(0.0, -2.0, 0.0), IEntitySelector.e));
                        EntityEnderDragonNPC.KNOCKBACK.invoke(this, this.H.a((net.minecraft.world.entity.Entity)this, this.ce[7].cD().c(4.0, 2.0, 4.0).d(0.0, -2.0, 0.0), IEntitySelector.e));
                        EntityEnderDragonNPC.HURT.invoke(this, this.H.a((net.minecraft.world.entity.Entity)this, this.ce[0].cD().g(1.0), IEntitySelector.e));
                        EntityEnderDragonNPC.HURT.invoke(this, this.H.a((net.minecraft.world.entity.Entity)this, this.ce[1].cD().g(1.0), IEntitySelector.e));
                    }
                    catch (final Throwable t) {
                        t.printStackTrace();
                    }
                }
            }
            else {
                super.b_();
            }
        }
        
        protected boolean l(final net.minecraft.world.entity.Entity entity) {
            if (this.npc != null && (entity instanceof EntityBoat || entity instanceof EntityMinecartAbstract)) {
                return !this.npc.isProtected();
            }
            return super.l(entity);
        }
        
        public void ds() {
            if (this.npc == null) {
                super.ds();
            }
        }
        
        protected SoundEffect s() {
            return NMSImpl.getSoundEffect(this.npc, super.s(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new EnderDragonNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        protected SoundEffect x_() {
            return NMSImpl.getSoundEffect(this.npc, super.x_(), NPC.Metadata.DEATH_SOUND);
        }
        
        protected SoundEffect d(final DamageSource damagesource) {
            return NMSImpl.getSoundEffect(this.npc, super.d(damagesource), NPC.Metadata.HURT_SOUND);
        }
        
        public int cp() {
            return NMS.getFallDistance(this.npc, super.cp());
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public boolean fI() {
            return NMSImpl.isLeashed(this.npc, () -> super.fI(), (EntityInsentient)this);
        }
        
        public boolean bn() {
            return (this.npc == null) ? super.bn() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
        }
        
        public void q(final double strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, (float)strength, dx, dz, evt -> super.q((double)(float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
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
        
        protected boolean g(final DamageSource source, final float f) {
            if (this.npc == null) {
                return super.g(source, f);
            }
            final Vec3D old = this.dj();
            final boolean res = super.g(source, f);
            if (this.fP().a().i() == DragonControllerPhase.k) {
                this.f(old);
            }
            return res;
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
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
        
        static {
            HURT = NMS.getMethodHandle(EntityEnderDragon.class, "c", true, List.class);
            KNOCKBACK = NMS.getMethodHandle(EntityEnderDragon.class, "b", true, List.class);
        }
    }
}
