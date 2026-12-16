// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_19_R3.CraftServer;
import net.citizensnpcs.nms.v1_19_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftFishHook;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import net.minecraft.core.Position;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.util.Vector;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_19_R3.util.NMSBoundingBox;
import net.minecraft.world.phys.AxisAlignedBB;
import net.citizensnpcs.nms.v1_19_R3.util.NMSImpl;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import net.minecraft.world.entity.player.EntityHuman;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.entity.FishHook;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.projectile.EntityFishingHook;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.IMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.EntityPlayer;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import net.citizensnpcs.nms.v1_19_R3.entity.MobEntityController;

public class FishingHookController extends MobEntityController
{
    public FishingHookController() {
        super(EntityFishingHookNPC.class);
    }
    
    @Override
    protected Entity createEntity(final Location at, final NPC npc) {
        final WorldServer level = ((CraftWorld)at.getWorld()).getHandle();
        final EntityPlayer sp = new EntityPlayer(level.n(), level, new GameProfile(UUID.randomUUID(), "dummyfishhook")) {};
        sp.e(at.getX(), at.getY(), at.getZ());
        sp.f(at.getYaw());
        sp.e(at.getPitch());
        sp.c(20.0f);
        sp.fJ().i.set(sp.fJ().l, (Object)new ItemStack((IMaterial)Items.qd, 1));
        final EntityFishingHookNPC handle = new EntityFishingHookNPC((EntityTypes<? extends EntityFishingHook>)EntityTypes.bu, (World)level, npc, sp);
        return (Entity)handle.getBukkitEntity();
    }
    
    public FishHook getBukkitEntity() {
        return (FishHook)super.getBukkitEntity();
    }
    
    public static class EntityFishingHookNPC extends EntityFishingHook implements NPCHolder
    {
        private final CitizensNPC npc;
        
        public EntityFishingHookNPC(final EntityTypes<? extends EntityFishingHook> types, final World level) {
            this(types, level, null, null);
        }
        
        public EntityFishingHookNPC(final EntityTypes<? extends EntityFishingHook> types, final World level, final NPC npc, final EntityPlayer sp) {
            super((EntityHuman)sp, level, 0, 0);
            this.npc = (CitizensNPC)npc;
        }
        
        public double f(final net.minecraft.world.entity.Entity entity) {
            if (entity == this.j()) {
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
                this.j().dD();
                NMSImpl.setLife(this, 0);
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
    
    public static class FishingHookNPC extends CraftFishHook implements ForwardingNPCHolder
    {
        public FishingHookNPC(final EntityFishingHookNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityFishingHook)entity);
        }
    }
}
