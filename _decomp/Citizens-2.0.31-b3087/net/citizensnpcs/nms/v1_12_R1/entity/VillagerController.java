// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.entity;

import net.minecraft.server.v1_12_R1.EntityCreature;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftVillager;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import net.minecraft.server.v1_12_R1.EntityLightning;
import net.minecraft.server.v1_12_R1.EntityInsentient;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import net.minecraft.server.v1_12_R1.DamageSource;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_12_R1.SoundEffect;
import net.minecraft.server.v1_12_R1.MerchantRecipe;
import java.util.List;
import net.minecraft.server.v1_12_R1.EnumHand;
import net.minecraft.server.v1_12_R1.EntityHuman;
import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.minecraft.server.v1_12_R1.IBlockData;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.citizensnpcs.nms.v1_12_R1.util.NMSImpl;
import net.citizensnpcs.nms.v1_12_R1.util.NMSBoundingBox;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_12_R1.World;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_12_R1.EntityVillager;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Villager;

public class VillagerController extends MobEntityController
{
    public VillagerController() {
        super(EntityVillagerNPC.class);
    }
    
    public Villager getBukkitEntity() {
        return (Villager)super.getBukkitEntity();
    }
    
    public static class EntityVillagerNPC extends EntityVillager implements NPCHolder
    {
        private boolean blockingATrade;
        private final CitizensNPC npc;
        
        public EntityVillagerNPC(final World world) {
            this(world, null);
        }
        
        public EntityVillagerNPC(final World world, final NPC npc) {
            super(world);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public void a(final boolean flag) {
            if (this.npc == null) {
                super.a(flag);
                return;
            }
            NMSImpl.checkAndUpdateHeight((EntityLiving)this, flag, x$0 -> super.a(x$0));
        }
        
        protected void a(final double d0, final boolean flag, final IBlockData block, final BlockPosition blockposition) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.a(d0, flag, block, blockposition);
            }
        }
        
        public void a(final net.minecraft.server.v1_12_R1.Entity entity, final float strength, final double dx, final double dz) {
            NMS.callKnockbackEvent(this.npc, strength, dx, dz, evt -> super.a(entity, (float)evt.getStrength(), evt.getKnockbackVector().getX(), evt.getKnockbackVector().getZ()));
        }
        
        public boolean a(final EntityHuman entityhuman, final EnumHand enumhand) {
            if (this.npc != null && this.npc.data().get(NPC.Metadata.VILLAGER_BLOCK_TRADES, true)) {
                this.blockingATrade = true;
                final List<MerchantRecipe> list = (List<MerchantRecipe>)this.getOffers(entityhuman);
                if (list != null) {
                    list.clear();
                }
            }
            return super.a(entityhuman, enumhand);
        }
        
        public void a(final float f, final float f1, final float f2) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.a(f, f1, f2);
            }
            else {
                NMSImpl.flyingMoveLogic((EntityLiving)this, f, f1, f2);
            }
        }
        
        public int bg() {
            return NMS.getFallDistance(this.npc, super.bg());
        }
        
        protected SoundEffect cf() {
            return NMSImpl.getSoundEffect(this.npc, super.cf(), NPC.Metadata.DEATH_SOUND);
        }
        
        public void collide(final net.minecraft.server.v1_12_R1.Entity entity) {
            super.collide(entity);
            if (this.npc != null) {
                Util.callCollisionEvent(this.npc, (Entity)entity.getBukkitEntity());
            }
        }
        
        protected SoundEffect d(final DamageSource damagesource) {
            return NMSImpl.getSoundEffect(this.npc, super.d(damagesource), NPC.Metadata.HURT_SOUND);
        }
        
        public boolean d(final NBTTagCompound save) {
            return this.npc == null && super.d(save);
        }
        
        public boolean do_() {
            if (this.blockingATrade) {
                this.blockingATrade = false;
                return true;
            }
            return super.do_();
        }
        
        public void e(final float f, final float f1) {
            if (this.npc == null || !this.npc.isFlyable()) {
                super.e(f, f1);
            }
        }
        
        public void f(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.f(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        protected SoundEffect F() {
            return NMSImpl.getSoundEffect(this.npc, super.F(), NPC.Metadata.AMBIENT_SOUND);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(this.bukkitEntity instanceof NPCHolder)) {
                this.bukkitEntity = (CraftEntity)new VillagerNPC(this);
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public boolean isLeashed() {
            return NMSImpl.isLeashed(this.npc, () -> super.isLeashed(), (EntityInsentient)this);
        }
        
        protected void L() {
            if (this.npc == null) {
                super.L();
            }
        }
        
        public void M() {
            super.M();
            if (this.npc != null) {
                this.npc.update();
            }
        }
        
        public boolean m_() {
            return (this.npc == null || !this.npc.isFlyable()) && super.m_();
        }
        
        public void onLightningStrike(final EntityLightning entitylightning) {
            if (this.npc == null) {
                super.onLightningStrike(entitylightning);
            }
        }
    }
    
    public static class VillagerNPC extends CraftVillager implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public VillagerNPC(final EntityVillagerNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityVillager)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
}
