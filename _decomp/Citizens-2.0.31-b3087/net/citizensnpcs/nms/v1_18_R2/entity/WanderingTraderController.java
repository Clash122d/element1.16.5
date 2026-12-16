// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import net.citizensnpcs.nms.v1_18_R2.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftWanderingTrader;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.entity.EntityLightning;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.network.syncher.DataWatcherObject;
import net.minecraft.world.item.trading.MerchantRecipeList;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.player.EntityHuman;
import net.citizensnpcs.nms.v1_18_R2.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.util.NMS;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.entity.EntityInsentient;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.vehicle.EntityMinecartAbstract;
import net.minecraft.world.entity.vehicle.EntityBoat;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.npc.EntityVillagerTrader;
import org.bukkit.entity.Entity;
import org.bukkit.entity.WanderingTrader;

public class WanderingTraderController extends MobEntityController
{
    public WanderingTraderController() {
        super(EntityWanderingTraderNPC.class);
    }
    
    public WanderingTrader getBukkitEntity() {
        return (WanderingTrader)super.getBukkitEntity();
    }
    
    public static class EntityWanderingTraderNPC extends EntityVillagerTrader implements NPCHolder
    {
        private boolean blockingATrade;
        private boolean blockTrades;
        private final CitizensNPC npc;
        
        public EntityWanderingTraderNPC(final EntityTypes<? extends EntityVillagerTrader> types, final World level) {
            this(types, level, null);
        }
        
        public EntityWanderingTraderNPC(final EntityTypes<? extends EntityVillagerTrader> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.blockTrades = true;
            this.npc = (CitizensNPC)npc;
        }
        
        protected boolean l(final net.minecraft.world.entity.Entity entity) {
            if (this.npc != null && (entity instanceof EntityBoat || entity instanceof EntityMinecartAbstract)) {
                return !this.npc.isProtected();
            }
            return super.l(entity);
        }
        
        public boolean a(final float f, final float f1, final DamageSource damagesource) {
            return (this.npc == null || !this.npc.isFlyable()) && super.a(f, f1, damagesource);
        }
        
        public void dj() {
            if (this.npc == null) {
                super.dj();
            }
        }
        
        protected void a(final double d0, final boolean flag, final IBlockData iblockdata, final BlockPosition blockposition) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.a(d0, flag, iblockdata, blockposition);
            }
        }
        
        public void R() {
            if (this.npc != null) {
                NMSImpl.updateMinecraftAIState(this.npc, (EntityInsentient)this);
            }
            super.R();
            if (this.npc != null) {
                this.t(10);
                this.npc.update();
            }
        }
        
        protected SoundEffect r() {
            return NMSImpl.getSoundEffect(this.npc, super.r(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new WanderingTraderNPC(this));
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
        
        public boolean isBlockingTrades() {
            return this.blockTrades;
        }
        
        public boolean fq() {
            return NMSImpl.isLeashed(this.npc, () -> super.fq(), (EntityInsentient)this);
        }
        
        public boolean bi() {
            return (this.npc == null) ? super.bi() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
        }
        
        public boolean fA() {
            if (this.blockingATrade) {
                this.blockingATrade = false;
                return true;
            }
            return super.fA();
        }
        
        public void p(final double strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, (float)strength, dx, dz, evt -> super.p((double)(float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        protected AxisAlignedBB al() {
            return NMSBoundingBox.makeBB(this.npc, super.al());
        }
        
        public EnumInteractionResult b(final EntityHuman entityhuman, final EnumHand enumhand) {
            if (this.npc != null && this.blockTrades) {
                this.blockingATrade = true;
                final MerchantRecipeList list = this.fB();
                if (list != null) {
                    list.clear();
                }
            }
            return super.b(entityhuman, enumhand);
        }
        
        public boolean b_() {
            return (this.npc == null || !this.npc.isFlyable()) && super.b_();
        }
        
        public void a(final DataWatcherObject<?> datawatcherobject) {
            if (this.npc == null) {
                super.a((DataWatcherObject)datawatcherobject);
                return;
            }
            NMSImpl.checkAndUpdateHeight((EntityLiving)this, datawatcherobject, x$0 -> super.a(x$0));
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
        
        public boolean e(final NBTTagCompound save) {
            return this.npc == null && super.e(save);
        }
        
        public void setBlockTrades(final boolean blocked) {
            this.blockTrades = blocked;
        }
        
        public net.minecraft.world.entity.Entity teleportTo(final WorldServer worldserver, final BlockPosition location) {
            if (this.npc == null) {
                return super.teleportTo(worldserver, location);
            }
            return NMSImpl.teleportAcrossWorld((net.minecraft.world.entity.Entity)this, worldserver, location);
        }
        
        public void a(final WorldServer worldserver, final EntityLightning entitylightning) {
            if (this.npc == null) {
                super.a(worldserver, entitylightning);
            }
        }
        
        public void h(final Vec3D vec3d) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.h(vec3d);
            }
            else {
                NMSImpl.flyingMoveLogic((EntityLiving)this, vec3d);
            }
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
    }
    
    public static class WanderingTraderNPC extends CraftWanderingTrader implements ForwardingNPCHolder
    {
        public WanderingTraderNPC(final EntityWanderingTraderNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityVillagerTrader)entity);
        }
    }
}
