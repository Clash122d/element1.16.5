// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.entity.nonliving;

import net.citizensnpcs.nms.v1_19_R3.util.ForwardingNPCHolder;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_19_R3.CraftServer;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftThrownPotion;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.core.Position;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_19_R3.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.nms.v1_19_R3.util.NMSImpl;
import net.minecraft.world.item.Items;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.projectile.EntityPotion;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ThrownPotion;
import net.citizensnpcs.nms.v1_19_R3.entity.MobEntityController;

public class ThrownPotionController extends MobEntityController
{
    public ThrownPotionController() {
        super(EntityThrownPotionNPC.class);
    }
    
    public ThrownPotion getBukkitEntity() {
        return (ThrownPotion)super.getBukkitEntity();
    }
    
    public static class EntityThrownPotionNPC extends EntityPotion implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityThrownPotionNPC(final EntityTypes<? extends EntityPotion> types, final World level) {
            this(types, level, null);
        }
        
        public EntityThrownPotionNPC(final EntityTypes<? extends EntityPotion> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                if (this.i() != null && this.i().c().equals(Items.us)) {
                    NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new LingeringThrownPotionNPC(this));
                }
                else {
                    NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new SplashThrownPotionNPC(this));
                }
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
            }
            else {
                super.l();
            }
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
    }
    
    public static class LingeringThrownPotionNPC extends CraftThrownPotion implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public LingeringThrownPotionNPC(final EntityThrownPotionNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityPotion)entity);
            this.npc = entity.npc;
        }
        
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class SplashThrownPotionNPC extends CraftThrownPotion implements ForwardingNPCHolder
    {
        public SplashThrownPotionNPC(final EntityThrownPotionNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityPotion)entity);
        }
    }
}
