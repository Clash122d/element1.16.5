// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import net.citizensnpcs.nms.v1_16_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftWanderingTrader;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.server.v1_16_R3.EntityLightning;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.EntityMinecartAbstract;
import net.minecraft.server.v1_16_R3.EntityBoat;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_16_R3.DamageSource;
import net.minecraft.server.v1_16_R3.SoundEffect;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_16_R3.MerchantRecipe;
import java.util.List;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.DataWatcherObject;
import net.citizensnpcs.nms.v1_16_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityTypes;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityVillagerTrader;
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
        private static final MethodHandle bq;
        
        public EntityWanderingTraderNPC(final EntityTypes<? extends EntityVillagerTrader> types, final World world) {
            this(types, world, null);
        }
        
        public EntityWanderingTraderNPC(final EntityTypes<? extends EntityVillagerTrader> types, final World world, final NPC npc) {
            super((EntityTypes)types, world);
            this.blockTrades = true;
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public void a(final DataWatcherObject<?> datawatcherobject) {
            if (this.npc == null) {
                super.a((DataWatcherObject)datawatcherobject);
                return;
            }
            NMSImpl.checkAndUpdateHeight((EntityLiving)this, datawatcherobject, x$0 -> super.a(x$0));
        }
        
        protected void a(final double d0, final boolean flag, final IBlockData block, final BlockPosition blockposition) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.a(d0, flag, block, blockposition);
            }
        }
        
        public void a(final float strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, strength, dx, dz, evt -> super.a((float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        public boolean a(final Tag<FluidType> tag, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.server.v1_16_R3.Entity)this, () -> super.a(tag, d0));
        }
        
        public EnumInteractionResult b(final EntityHuman entityhuman, final EnumHand enumhand) {
            if (this.npc != null && this.blockTrades) {
                this.blockingATrade = true;
                final List<MerchantRecipe> list = (List<MerchantRecipe>)this.getOffers();
                if (list != null) {
                    list.clear();
                }
            }
            return super.b(entityhuman, enumhand);
        }
        
        public boolean b(final float f, final float f1) {
            return (this.npc == null || !this.npc.isFlyable()) && super.b(f, f1);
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
        
        public boolean eN() {
            if (this.blockingATrade) {
                this.blockingATrade = false;
                return true;
            }
            return super.eN();
        }
        
        public void g(final Vec3D vec3d) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.g(vec3d);
            }
            else {
                NMSImpl.flyingMoveLogic((EntityLiving)this, vec3d);
            }
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new WanderingTraderNPC(this));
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
        
        public boolean isBlockingTrades() {
            return this.blockTrades;
        }
        
        public boolean isClimbing() {
            return (this.npc == null || !this.npc.isFlyable()) && super.isClimbing();
        }
        
        public boolean isLeashed() {
            return NMSImpl.isLeashed(this.npc, () -> super.isLeashed(), (EntityInsentient)this);
        }
        
        public void mobTick() {
            if (this.npc != null) {
                NMSImpl.updateMinecraftAIState(this.npc, (EntityInsentient)this);
            }
            super.mobTick();
            if (this.npc != null) {
                try {
                    if (EntityWanderingTraderNPC.bq != null) {
                        EntityWanderingTraderNPC.bq.invoke(this, 10);
                    }
                }
                catch (final Throwable t) {}
                this.npc.update();
            }
        }
        
        protected boolean n(final net.minecraft.server.v1_16_R3.Entity entity) {
            if (this.npc != null && (entity instanceof EntityBoat || entity instanceof EntityMinecartAbstract)) {
                return !this.npc.isProtected();
            }
            return super.n(entity);
        }
        
        public void onLightningStrike(final WorldServer server, final EntityLightning entitylightning) {
            if (this.npc == null) {
                super.onLightningStrike(server, entitylightning);
            }
        }
        
        public void setBlockTrades(final boolean blocked) {
            this.blockTrades = blocked;
        }
        
        static {
            bq = NMS.getSetter(EntityVillagerTrader.class, "bq");
        }
    }
    
    public static class WanderingTraderNPC extends CraftWanderingTrader implements ForwardingNPCHolder
    {
        public WanderingTraderNPC(final EntityWanderingTraderNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityVillagerTrader)entity);
        }
    }
}
