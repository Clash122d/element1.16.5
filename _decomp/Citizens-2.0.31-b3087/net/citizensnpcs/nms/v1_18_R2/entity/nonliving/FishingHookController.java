// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import net.citizensnpcs.nms.v1_18_R2.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftFishHook;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPosition;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_18_R2.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.server.level.EntityPlayer;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.MinecraftServer;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.world.entity.projectile.EntityFishingHook;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FishHook;
import net.citizensnpcs.nms.v1_18_R2.entity.MobEntityController;

public class FishingHookController extends MobEntityController
{
    public FishingHookController() {
        super(EntityFishingHookNPC.class);
    }
    
    public FishHook getBukkitEntity() {
        return (FishHook)super.getBukkitEntity();
    }
    
    public static class EntityFishingHookNPC extends EntityFishingHook implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityFishingHookNPC(final EntityTypes<? extends EntityFishingHook> types, final World level) {
            this(types, level, null);
        }
        
        public EntityFishingHookNPC(final EntityTypes<? extends EntityFishingHook> types, final World level, final NPC npc) {
            super((EntityHuman)new EntityPlayer(MinecraftServer.getServer(), (WorldServer)level, new GameProfile(UUID.randomUUID(), "dummyfishhook")) {}, level, 0, 0);
            this.npc = (CitizensNPC)npc;
        }
        
        public double f(final net.minecraft.world.entity.Entity entity) {
            if (entity == this.i()) {
                return 0.0;
            }
            return super.f(entity);
        }
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.world.entity.Entity)this, (CraftEntity)new FishingHookNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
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
            if (this.npc != null) {
                ((EntityPlayer)this.i()).c(20.0f);
                this.i().dr();
                ((EntityPlayer)this.i()).fr().h.set(((EntityPlayer)this.i()).fr().k, (Object)new ItemStack((IMaterial)Items.or, 1));
                NMSImpl.setLife(this, 0);
                this.npc.update();
            }
            else {
                super.k();
            }
        }
        
        public boolean a(final TagKey<FluidType> tagkey, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.world.entity.Entity)this, () -> super.a(tagkey, d0));
        }
    }
    
    public static class FishingHookNPC extends CraftFishHook implements ForwardingNPCHolder
    {
        public FishingHookNPC(final EntityFishingHookNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityFishingHook)entity);
        }
    }
}
