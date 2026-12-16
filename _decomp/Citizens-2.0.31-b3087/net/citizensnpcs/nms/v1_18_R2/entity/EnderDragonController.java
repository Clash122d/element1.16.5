// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity;

import java.util.List;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.entity.boss.enderdragon.phases.DragonControllerPhase;
import org.bukkit.util.Vector;
import net.citizensnpcs.nms.v1_18_R2.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.damagesource.DamageSource;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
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
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.boss.enderdragon.EntityEnderDragon;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import net.citizensnpcs.nms.v1_18_R2.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEnderDragon;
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
        
        public void w_() {
            if (this.npc != null) {
                this.npc.update();
                NMSImpl.updateMinecraftAIState(this.npc, (EntityInsentient)this);
            }
            if (this.npc != null && !this.npc.useMinecraftAI()) {
                if (this.eb()) {
                    this.c(0.0f);
                    return;
                }
                if (this.d < 0) {
                    for (int i = 0; i < this.c.length; ++i) {
                        this.c[i][0] = this.dn();
                        this.c[i][1] = this.de();
                    }
                }
                if (++this.d == this.c.length) {
                    this.d = 0;
                }
                this.c[this.d][0] = this.dn();
                this.c[this.d][1] = this.de();
                final float[][] pos = NMS.calculateDragonPositions(this.dn(), new double[][] { this.a(0, 1.0f), this.a(5, 1.0f), this.a(10, 1.0f), this.a(12, 1.0f), this.a(14, 1.0f), this.a(16, 1.0f) });
                for (int j = 0; j < this.ch.length; ++j) {
                    final Vec3D vec3 = new Vec3D(this.ch[j].dc(), this.ch[j].de(), this.ch[j].di());
                    this.ch[j].e(this.dc() + pos[j][0], this.de() + pos[j][1], this.di() + pos[j][2]);
                    final EntityComplexPart entityComplexPart = this.ch[j];
                    final EntityComplexPart entityComplexPart2 = this.ch[j];
                    final double b = vec3.b;
                    entityComplexPart2.M = b;
                    entityComplexPart.t = b;
                    final EntityComplexPart entityComplexPart3 = this.ch[j];
                    final EntityComplexPart entityComplexPart4 = this.ch[j];
                    final double c = vec3.c;
                    entityComplexPart4.N = c;
                    entityComplexPart3.u = c;
                    final EntityComplexPart entityComplexPart5 = this.ch[j];
                    final EntityComplexPart entityComplexPart6 = this.ch[j];
                    final double d = vec3.d;
                    entityComplexPart6.O = d;
                    entityComplexPart5.v = d;
                }
                if (this.cG() != null) {
                    this.o(this.cG().getBukkitYaw() - 180.0f);
                }
                Vec3D mot = this.da();
                if (mot.b != 0.0 || mot.c != 0.0 || mot.d != 0.0) {
                    mot = mot.d(0.98, 0.98, 0.98);
                    if (this.cG() == null) {
                        this.o(Util.getDragonYaw((Entity)this.getBukkitEntity(), mot.b, mot.d));
                    }
                    this.e(this.dc() + mot.b, this.de() + mot.c, this.di() + mot.d);
                    this.g(mot);
                }
                if (this.npc.hasTrait(EnderDragonTrait.class) && this.npc.getOrAddTrait(EnderDragonTrait.class).isDestroyWalls() && NMSImpl.ENDERDRAGON_CHECK_WALLS != null) {
                    for (int k = 0; k < 3; ++k) {
                        try {
                            this.bW |= NMSImpl.ENDERDRAGON_CHECK_WALLS.invoke(this, this.ch[k].cw());
                        }
                        catch (final Throwable e) {
                            e.printStackTrace();
                        }
                    }
                }
                if (this.npc.data().get(NPC.Metadata.COLLIDABLE, false)) {
                    try {
                        EntityEnderDragonNPC.KNOCKBACK.invoke(this, this.s.a((net.minecraft.world.entity.Entity)this, this.ch[6].cw().c(4.0, 2.0, 4.0).d(0.0, -2.0, 0.0), IEntitySelector.e));
                        EntityEnderDragonNPC.KNOCKBACK.invoke(this, this.s.a((net.minecraft.world.entity.Entity)this, this.ch[7].cw().c(4.0, 2.0, 4.0).d(0.0, -2.0, 0.0), IEntitySelector.e));
                        EntityEnderDragonNPC.HURT.invoke(this, this.s.a((net.minecraft.world.entity.Entity)this, this.ch[0].cw().g(1.0), IEntitySelector.e));
                        EntityEnderDragonNPC.HURT.invoke(this, this.s.a((net.minecraft.world.entity.Entity)this, this.ch[1].cw().g(1.0), IEntitySelector.e));
                    }
                    catch (final Throwable t) {
                        t.printStackTrace();
                    }
                }
            }
            else {
                super.w_();
            }
        }
        
        protected boolean l(final net.minecraft.world.entity.Entity entity) {
            if (this.npc != null && (entity instanceof EntityBoat || entity instanceof EntityMinecartAbstract)) {
                return !this.npc.isProtected();
            }
            return super.l(entity);
        }
        
        public void dj() {
            if (this.npc == null) {
                super.dj();
            }
        }
        
        protected SoundEffect r() {
            return NMSImpl.getSoundEffect(this.npc, super.r(), NPC.Metadata.AMBIENT_SOUND);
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
        
        protected SoundEffect c(final DamageSource damagesource) {
            return NMSImpl.getSoundEffect(this.npc, super.c(damagesource), NPC.Metadata.HURT_SOUND);
        }
        
        public int cj() {
            return NMS.getFallDistance(this.npc, super.cj());
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public boolean fq() {
            return NMSImpl.isLeashed(this.npc, () -> super.fq(), (EntityInsentient)this);
        }
        
        public boolean bi() {
            return (this.npc == null) ? super.bi() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
        }
        
        public void p(final double strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, (float)strength, dx, dz, evt -> super.p((double)(float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        protected AxisAlignedBB al() {
            return NMSBoundingBox.makeBB(this.npc, super.al());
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
        
        protected boolean g(final DamageSource source, final float f) {
            if (this.npc == null) {
                return super.g(source, f);
            }
            final Vec3D old = this.da();
            final boolean res = super.g(source, f);
            if (this.fx().a().i() == DragonControllerPhase.k) {
                this.g(old);
            }
            return res;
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
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
        
        static {
            HURT = NMS.getMethodHandle(EntityEnderDragon.class, "b", true, List.class);
            KNOCKBACK = NMS.getMethodHandle(EntityEnderDragon.class, "a", true, List.class);
        }
    }
}
