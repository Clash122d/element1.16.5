// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity.nonliving;

import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import net.citizensnpcs.nms.v1_16_R3.util.ForwardingNPCHolder;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftFishHook;
import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_16_R3.IMaterial;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.Items;
import org.bukkit.util.Vector;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.FluidType;
import net.minecraft.server.v1_16_R3.Tag;
import net.citizensnpcs.nms.v1_16_R3.util.NMSBoundingBox;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.PlayerInteractManager;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.EntityTypes;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityFishingHook;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FishHook;
import net.citizensnpcs.nms.v1_16_R3.entity.MobEntityController;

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
        private static MethodHandle G;
        
        public EntityFishingHookNPC(final EntityTypes<? extends EntityFishingHook> types, final World world) {
            this(types, world, null);
        }
        
        public EntityFishingHookNPC(final EntityTypes<? extends EntityFishingHook> types, final World world, final NPC npc) {
            super((EntityHuman)new EntityPlayer(world.getServer().getServer(), (WorldServer)world, new GameProfile(UUID.randomUUID(), "dummyfishhook"), new PlayerInteractManager((WorldServer)world)) {}, world, 0, 0);
            this.npc = (CitizensNPC)npc;
        }
        
        public void a(final AxisAlignedBB bb) {
            super.a(NMSBoundingBox.makeBB(this.npc, bb));
        }
        
        public boolean a(final Tag<FluidType> tag, final double d0) {
            return NMSImpl.fluidPush(this.npc, (net.minecraft.server.v1_16_R3.Entity)this, () -> super.a(tag, d0));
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
        
        public CraftEntity getBukkitEntity() {
            if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
                NMSImpl.setBukkitEntity((net.minecraft.server.v1_16_R3.Entity)this, (CraftEntity)new FishingHookNPC(this));
            }
            return super.getBukkitEntity();
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public double h(final net.minecraft.server.v1_16_R3.Entity entity) {
            if (entity == this.getShooter()) {
                return 0.0;
            }
            return super.h(entity);
        }
        
        public void i(final double x, final double y, final double z) {
            final Vector vector = Util.callPushEvent(this.npc, x, y, z);
            if (vector != null) {
                super.i(vector.getX(), vector.getY(), vector.getZ());
            }
        }
        
        public void tick() {
            if (this.npc != null) {
                ((EntityHuman)this.getShooter()).setHealth(20.0f);
                this.getShooter().dead = false;
                ((EntityHuman)this.getShooter()).inventory.items.set(((EntityHuman)this.getShooter()).inventory.itemInHandIndex, (Object)new ItemStack((IMaterial)Items.FISHING_ROD, 1));
                try {
                    EntityFishingHookNPC.G.invoke(this, 0);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
                this.npc.update();
            }
            else {
                super.tick();
            }
        }
        
        static {
            EntityFishingHookNPC.G = NMS.getSetter(EntityFishingHook.class, "g");
        }
    }
    
    public static class FishingHookNPC extends CraftFishHook implements ForwardingNPCHolder
    {
        public FishingHookNPC(final EntityFishingHookNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityFishingHook)entity);
        }
    }
}
