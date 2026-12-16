// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity;

import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_18_R2.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.entity.Player;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.EnumHand;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.entity.player.EntityHuman;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import net.minecraft.world.entity.EntityLiving;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.nms.v1_18_R2.util.MobAI;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import net.citizensnpcs.nms.v1_18_R2.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ArmorStand;

public class ArmorStandController extends MobEntityController
{
    public ArmorStandController() {
        super(EntityArmorStandNPC.class);
    }
    
    public ArmorStand getBukkitEntity() {
        return (ArmorStand)super.getBukkitEntity();
    }
    
    public static class ArmorStandNPC extends CraftArmorStand implements ForwardingNPCHolder
    {
        public ArmorStandNPC(final EntityArmorStandNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityArmorStand)entity);
        }
    }
    
    public static class EntityArmorStandNPC extends EntityArmorStand implements NPCHolder, MobAI.ForwardingMobAI
    {
        private MobAI ai;
        private final CitizensNPC npc;
        
        public EntityArmorStandNPC(final EntityTypes<? extends EntityArmorStand> types, final World level) {
            this(types, level, null);
        }
        
        public EntityArmorStandNPC(final EntityTypes<? extends EntityArmorStand> types, final World level, final NPC npc) {
            super((EntityTypes)types, level);
            this.npc = (CitizensNPC)npc;
            if (npc != null) {
                this.ai = new MobAI.BasicMobAI((EntityLiving)this);
            }
        }
        
        public MobAI getAI() {
            return this.ai;
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new ArmorStandNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public EnumInteractionResult a(final EntityHuman entityhuman, final Vec3D vec3d, final EnumHand enumhand) {
            if (this.npc == null) {
                return super.a(entityhuman, vec3d, enumhand);
            }
            final PlayerInteractEntityEvent event = new PlayerInteractEntityEvent((Player)entityhuman.getBukkitEntity(), (Entity)this.getBukkitEntity());
            Bukkit.getPluginManager().callEvent((Event)event);
            return event.isCancelled() ? EnumInteractionResult.e : EnumInteractionResult.a;
        }
        
        public boolean bi() {
            return (this.npc == null) ? super.bi() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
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
        
        public boolean e(final NBTTagCompound save) {
            return this.npc == null && super.e(save);
        }
        
        public net.minecraft.world.entity.Entity teleportTo(final WorldServer worldserver, final BlockPosition location) {
            if (this.npc == null) {
                return super.teleportTo(worldserver, location);
            }
            return NMSImpl.teleportAcrossWorld((net.minecraft.world.entity.Entity)this, worldserver, location);
        }
        
        public void k() {
            super.k();
            if (this.npc != null) {
                this.npc.update();
                this.ai.tickAI();
            }
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
    }
}
