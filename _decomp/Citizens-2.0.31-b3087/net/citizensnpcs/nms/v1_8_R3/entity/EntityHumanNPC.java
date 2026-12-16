// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_8_R3.entity;

import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.MetadataValue;
import java.util.List;
import net.citizensnpcs.api.trait.trait.Inventory;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftHumanEntity;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_8_R3.Packet;
import org.bukkit.permissions.Permissible;
import java.util.Iterator;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.EntityHuman;
import net.citizensnpcs.api.util.SpigotUtil;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.Gravity;
import net.minecraft.server.v1_8_R3.AttributeInstance;
import net.minecraft.server.v1_8_R3.NetworkManager;
import java.net.Socket;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.Settings;
import net.minecraft.server.v1_8_R3.GenericAttributes;
import java.io.IOException;
import net.minecraft.server.v1_8_R3.PacketListener;
import net.citizensnpcs.nms.v1_8_R3.network.EmptyNetHandler;
import net.citizensnpcs.nms.v1_8_R3.network.EmptyNetworkManager;
import net.minecraft.server.v1_8_R3.EnumProtocolDirection;
import net.citizensnpcs.util.EmptySocket;
import net.citizensnpcs.trait.SkinTrait;
import net.minecraft.server.v1_8_R3.NavigationAbstract;
import net.minecraft.server.v1_8_R3.DataWatcher;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import net.minecraft.server.v1_8_R3.EntityLiving;
import org.bukkit.util.Vector;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.minecraft.server.v1_8_R3.DamageSource;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_8_R3.Entity;
import net.citizensnpcs.nms.v1_8_R3.util.NMSImpl;
import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.Block;
import net.minecraft.server.v1_8_R3.WorldSettings;
import org.bukkit.World;
import java.util.HashMap;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_8_R3.PlayerInteractManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_8_R3.WorldServer;
import net.minecraft.server.v1_8_R3.MinecraftServer;
import net.citizensnpcs.nms.v1_8_R3.util.PlayerlistTrackerEntry;
import net.citizensnpcs.npc.skin.SkinPacketTracker;
import org.bukkit.Location;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.nms.v1_8_R3.util.PlayerNavigation;
import net.minecraft.server.v1_8_R3.ItemStack;
import java.util.Map;
import net.citizensnpcs.nms.v1_8_R3.util.PlayerControllerMove;
import net.citizensnpcs.nms.v1_8_R3.util.PlayerControllerJump;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_8_R3.EntityPlayer;

public class EntityHumanNPC extends EntityPlayer implements NPCHolder, SkinnableEntity
{
    private PlayerControllerJump controllerJump;
    private PlayerControllerMove controllerMove;
    private final Map<Integer, ItemStack> equipmentCache;
    private int jumpTicks;
    private PlayerNavigation navigation;
    private final CitizensNPC npc;
    private final Location packetLocationCache;
    private final SkinPacketTracker skinTracker;
    private PlayerlistTrackerEntry trackerEntry;
    private static final float EPSILON = 0.003f;
    private static final Location LOADED_LOCATION;
    
    public EntityHumanNPC(final MinecraftServer minecraftServer, final WorldServer world, final GameProfile gameProfile, final PlayerInteractManager playerInteractManager, final NPC npc) {
        super(minecraftServer, world, gameProfile, playerInteractManager);
        this.equipmentCache = new HashMap<Integer, ItemStack>();
        this.jumpTicks = 0;
        this.packetLocationCache = new Location((World)null, 0.0, 0.0, 0.0);
        this.npc = (CitizensNPC)npc;
        if (npc != null) {
            this.skinTracker = new SkinPacketTracker(this);
            playerInteractManager.setGameMode(WorldSettings.EnumGamemode.SURVIVAL);
            this.initialise(minecraftServer);
        }
        else {
            this.skinTracker = null;
        }
    }
    
    protected void a(final double d0, final boolean flag, final Block block, final BlockPosition blockposition) {
        if (this.npc == null || !this.npc.isFlyable()) {
            super.a(d0, flag, block, blockposition);
        }
    }
    
    public boolean a(final EntityPlayer entityplayer) {
        return (this.npc == null || this.trackerEntry != null) && super.a(entityplayer);
    }
    
    public boolean ae() {
        return (this.npc == null) ? super.ae() : (this.npc.data().has(NPC.Metadata.COLLIDABLE) ? this.npc.data().get(NPC.Metadata.COLLIDABLE) : (!this.npc.isProtected()));
    }
    
    protected String bo() {
        return NMSImpl.getSoundEffect(this.npc, super.bo(), NPC.Metadata.HURT_SOUND);
    }
    
    protected String bp() {
        return NMSImpl.getSoundEffect(this.npc, super.bp(), NPC.Metadata.DEATH_SOUND);
    }
    
    public void collide(final Entity entity) {
        super.collide(entity);
        if (this.npc != null) {
            Util.callCollisionEvent(this.npc, (org.bukkit.entity.Entity)entity.getBukkitEntity());
        }
    }
    
    public boolean damageEntity(final DamageSource damagesource, final float f) {
        final boolean damaged = super.damageEntity(damagesource, f);
        if (damaged && this.velocityChanged) {
            this.velocityChanged = false;
        }
        return damaged;
    }
    
    public void die(final DamageSource damagesource) {
        if (this.dead) {
            return;
        }
        super.die(damagesource);
        Bukkit.getScheduler().runTaskLater(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
            @Override
            public void run() {
                EntityHumanNPC.this.world.removeEntity((Entity)EntityHumanNPC.this);
            }
        }, 15L);
    }
    
    public void e(final float f, final float f1) {
        if (this.npc == null || !this.npc.isFlyable()) {
            super.e(f, f1);
        }
    }
    
    public void g(final double x, final double y, final double z) {
        final Vector vector = Util.callPushEvent(this.npc, x, y, z);
        if (vector != null) {
            super.g(vector.getX(), vector.getY(), vector.getZ());
        }
    }
    
    public void g(final float f, final float f1) {
        if (this.npc == null || !this.npc.isFlyable()) {
            super.g(f, f1);
        }
        else {
            NMSImpl.flyingMoveLogic((EntityLiving)this, f, f1);
        }
    }
    
    public CraftPlayer getBukkitEntity() {
        if (this.npc != null && this.bukkitEntity == null) {
            this.bukkitEntity = (CraftEntity)new PlayerNPC(this);
        }
        return super.getBukkitEntity();
    }
    
    public PlayerControllerJump getControllerJump() {
        return this.controllerJump;
    }
    
    public PlayerControllerMove getControllerMove() {
        return this.controllerMove;
    }
    
    public DataWatcher getDataWatcher() {
        if (this.trackerEntry != null && this.trackerEntry.isUpdating()) {
            this.trackerEntry.updateLastPlayer();
        }
        return super.getDataWatcher();
    }
    
    public NavigationAbstract getNavigation() {
        return this.navigation;
    }
    
    public NPC getNPC() {
        return this.npc;
    }
    
    public String getSkinName() {
        String skinName = this.npc.getOrAddTrait(SkinTrait.class).getSkinName();
        if (skinName == null) {
            skinName = this.npc.getName();
        }
        return skinName.toLowerCase();
    }
    
    public SkinPacketTracker getSkinTracker() {
        return this.skinTracker;
    }
    
    public boolean inBlock() {
        if (this.npc == null || this.noclip || this.isSleeping()) {
            return super.inBlock();
        }
        return Util.inBlock((org.bukkit.entity.Entity)this.getBukkitEntity());
    }
    
    private void initialise(final MinecraftServer minecraftServer) {
        final Socket socket = new EmptySocket();
        NetworkManager conn = null;
        try {
            conn = new EmptyNetworkManager(EnumProtocolDirection.CLIENTBOUND);
            conn.a((PacketListener)(this.playerConnection = new EmptyNetHandler(minecraftServer, conn, this)));
            socket.close();
        }
        catch (final IOException ex) {}
        catch (final NoSuchMethodError noSuchMethodError) {}
        AttributeInstance range = this.getAttributeInstance(GenericAttributes.FOLLOW_RANGE);
        if (range == null) {
            range = this.getAttributeMap().b(GenericAttributes.FOLLOW_RANGE);
        }
        range.setValue(Settings.Setting.DEFAULT_PATHFINDING_RANGE.asDouble());
        this.controllerJump = new PlayerControllerJump(this);
        this.controllerMove = new PlayerControllerMove((EntityLiving)this);
        this.navigation = new PlayerNavigation(this, this.world);
        this.invulnerableTicks = 0;
        NMS.setStepHeight((org.bukkit.entity.Entity)this.getBukkitEntity(), 1.0f);
    }
    
    public boolean isNavigating() {
        return this.npc.getNavigator().isNavigating();
    }
    
    public boolean k_() {
        return (this.npc == null || !this.npc.isFlyable()) && super.k_();
    }
    
    public void l() {
        if (this.npc == null) {
            super.l();
            return;
        }
        super.K();
        final boolean navigating = this.npc.getNavigator().isNavigating() || this.controllerMove.a();
        if (!navigating && this.getBukkitEntity() != null && (!this.npc.hasTrait(Gravity.class) || this.npc.getOrAddTrait(Gravity.class).hasGravity()) && Util.isLoaded(this.getBukkitEntity().getLocation(EntityHumanNPC.LOADED_LOCATION)) && SpigotUtil.checkYSafe(this.locY, this.getBukkitEntity().getWorld())) {
            this.moveWithFallDamage(0.0f, 0.0f);
        }
        if (Math.abs(this.motX) < 0.003000000026077032 && Math.abs(this.motY) < 0.003000000026077032 && Math.abs(this.motZ) < 0.003000000026077032) {
            final double motX = 0.0;
            this.motZ = motX;
            this.motY = motX;
            this.motX = motX;
        }
        if (navigating) {
            if (!NMSImpl.isNavigationFinished(this.navigation)) {
                NMSImpl.updateNavigation(this.navigation);
            }
            this.moveOnCurrentHeading();
        }
        this.updateAI();
        this.bL();
        if (this.npc.data().get(NPC.Metadata.PICKUP_ITEMS, false)) {
            AxisAlignedBB axisalignedbb = null;
            if (this.vehicle != null && !this.vehicle.dead) {
                axisalignedbb = this.getBoundingBox().a(this.vehicle.getBoundingBox()).grow(1.0, 0.0, 1.0);
            }
            else {
                axisalignedbb = this.getBoundingBox().grow(1.0, 0.5, 1.0);
            }
            for (final Entity entity : this.world.getEntities((Entity)this, axisalignedbb)) {
                if (!entity.dead) {
                    entity.d((EntityHuman)this);
                }
            }
        }
    }
    
    private void moveOnCurrentHeading() {
        if (this.aY) {
            if (this.onGround && this.jumpTicks == 0) {
                this.bF();
                this.jumpTicks = 10;
            }
        }
        else {
            this.jumpTicks = 0;
        }
        this.aZ *= 0.98f;
        this.ba *= 0.98f;
        this.bb *= 0.9f;
        this.moveWithFallDamage(this.aZ, this.ba);
        NMS.setHeadYaw((org.bukkit.entity.Entity)this.getBukkitEntity(), this.yaw);
        if (this.jumpTicks > 0) {
            --this.jumpTicks;
        }
    }
    
    private void moveWithFallDamage(final float mx, final float my) {
        final double y = this.locY;
        this.g(mx, my);
        if (!this.npc.isProtected()) {
            this.a(this.locY - y, this.onGround);
        }
    }
    
    public void setMoveDestination(final double x, final double y, final double z, final double speed) {
        this.controllerMove.a(x, y, z, speed);
    }
    
    public void setShouldJump() {
        this.controllerJump.a();
    }
    
    public void setSkinFlags(final byte flags) {
        this.getDataWatcher().watch(10, (Object)flags);
    }
    
    public void setSkinName(final String name) {
        this.npc.getOrAddTrait(SkinTrait.class).setSkinName(name);
    }
    
    public void setSkinName(final String name, final boolean forceUpdate) {
        this.npc.getOrAddTrait(SkinTrait.class).setSkinName(name, forceUpdate);
    }
    
    public void setSkinPersistent(final String skinName, final String signature, final String data) {
        this.npc.getOrAddTrait(SkinTrait.class).setSkinPersistent(skinName, signature, data);
    }
    
    public void setTracked(final PlayerlistTrackerEntry trackerEntry) {
        this.trackerEntry = trackerEntry;
    }
    
    public void t_() {
        super.t_();
        if (this.npc == null) {
            return;
        }
        this.noclip = this.isSpectator();
        Bukkit.getServer().getPluginManager().unsubscribeFromPermission("bukkit.broadcast.user", (Permissible)this.bukkitEntity);
        final boolean navigating = this.npc.getNavigator().isNavigating();
        this.updatePackets(navigating);
        this.npc.update();
    }
    
    public void updateAI() {
        this.controllerMove.c();
        this.controllerJump.b();
    }
    
    private void updatePackets(final boolean navigating) {
        if (!this.npc.isUpdating(NPC.NPCUpdate.PACKET)) {
            return;
        }
        this.updateEffects = true;
        boolean itemChanged = false;
        for (int slot = 0; slot < this.inventory.armor.length; ++slot) {
            final ItemStack equipment = this.getEquipment(slot);
            final ItemStack cache = this.equipmentCache.get(slot);
            if ((cache != null || equipment != null) && ((cache == null ^ equipment == null) || !ItemStack.equals(cache, equipment))) {
                itemChanged = true;
                if (cache != null) {
                    this.getAttributeMap().a(cache.B());
                }
                if (equipment != null) {
                    this.getAttributeMap().b(equipment.B());
                }
            }
            this.equipmentCache.put(slot, equipment);
        }
        if (!itemChanged) {
            return;
        }
        final Location current = this.getBukkitEntity().getLocation(this.packetLocationCache);
        final Packet<?>[] packets = (Packet<?>[])new Packet[this.inventory.armor.length];
        for (int i = 0; i < this.inventory.armor.length; ++i) {
            packets[i] = (Packet<?>)new PacketPlayOutEntityEquipment(this.getId(), i, this.getEquipment(i));
        }
        NMSImpl.sendPacketsNearby((Player)this.getBukkitEntity(), current, packets);
    }
    
    public void updatePathfindingRange(final float pathfindingRange) {
        this.navigation.setRange(pathfindingRange);
    }
    
    static {
        LOADED_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
    }
    
    public static class PlayerNPC extends CraftPlayer implements NPCHolder, SkinnableEntity
    {
        private final CraftServer cserver;
        private final CitizensNPC npc;
        
        private PlayerNPC(final EntityHumanNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityPlayer)entity);
            this.npc = entity.npc;
            this.cserver = (CraftServer)Bukkit.getServer();
            this.npc.getOrAddTrait(Inventory.class);
        }
        
        public Player getBukkitEntity() {
            return (Player)this;
        }
        
        public EntityHumanNPC getHandle() {
            return (EntityHumanNPC)this.entity;
        }
        
        public List<MetadataValue> getMetadata(final String metadataKey) {
            return this.cserver.getEntityMetadata().getMetadata((Object)this, metadataKey);
        }
        
        public NPC getNPC() {
            return this.npc;
        }
        
        public String getSkinName() {
            return ((SkinnableEntity)this.entity).getSkinName();
        }
        
        public SkinPacketTracker getSkinTracker() {
            return ((SkinnableEntity)this.entity).getSkinTracker();
        }
        
        public boolean hasMetadata(final String metadataKey) {
            return this.cserver.getEntityMetadata().hasMetadata((Object)this, metadataKey);
        }
        
        public void removeMetadata(final String metadataKey, final Plugin owningPlugin) {
            this.cserver.getEntityMetadata().removeMetadata((Object)this, metadataKey, owningPlugin);
        }
        
        public void setMetadata(final String metadataKey, final MetadataValue newMetadataValue) {
            this.cserver.getEntityMetadata().setMetadata((Object)this, metadataKey, newMetadataValue);
        }
        
        public void setSkinFlags(final byte flags) {
            ((SkinnableEntity)this.entity).setSkinFlags(flags);
        }
        
        public void setSkinName(final String name) {
            ((SkinnableEntity)this.entity).setSkinName(name);
        }
        
        public void setSkinName(final String skinName, final boolean forceUpdate) {
            ((SkinnableEntity)this.entity).setSkinName(skinName, forceUpdate);
        }
        
        public void setSkinPersistent(final String skinName, final String signature, final String data) {
            ((SkinnableEntity)this.entity).setSkinPersistent(skinName, signature, data);
        }
    }
}
