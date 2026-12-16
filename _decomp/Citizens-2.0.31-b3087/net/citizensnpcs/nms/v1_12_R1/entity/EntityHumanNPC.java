// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.entity;

import org.bukkit.GameMode;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.MetadataValue;
import java.util.List;
import net.citizensnpcs.api.trait.trait.Inventory;
import org.bukkit.craftbukkit.v1_12_R1.CraftServer;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftHumanEntity;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_12_R1.Packet;
import java.util.Iterator;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.EntityHuman;
import net.citizensnpcs.api.util.SpigotUtil;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.Gravity;
import net.minecraft.server.v1_12_R1.AttributeInstance;
import net.minecraft.server.v1_12_R1.NetworkManager;
import java.net.Socket;
import net.citizensnpcs.nms.v1_12_R1.util.EmptyAdvancementDataPlayer;
import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_12_R1.GenericAttributes;
import java.io.IOException;
import net.minecraft.server.v1_12_R1.PacketListener;
import net.citizensnpcs.nms.v1_12_R1.network.EmptyNetHandler;
import net.citizensnpcs.nms.v1_12_R1.network.EmptyNetworkManager;
import net.minecraft.server.v1_12_R1.EnumProtocolDirection;
import net.citizensnpcs.util.EmptySocket;
import net.citizensnpcs.trait.SkinTrait;
import net.minecraft.server.v1_12_R1.ChatComponentText;
import net.citizensnpcs.Settings;
import net.minecraft.server.v1_12_R1.IChatBaseComponent;
import net.minecraft.server.v1_12_R1.NavigationAbstract;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.util.Vector;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.server.v1_12_R1.DamageSource;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.SoundEffect;
import org.bukkit.permissions.Permissible;
import org.bukkit.Bukkit;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.citizensnpcs.nms.v1_12_R1.util.NMSImpl;
import net.minecraft.server.v1_12_R1.BlockPosition;
import net.minecraft.server.v1_12_R1.IBlockData;
import net.minecraft.server.v1_12_R1.EnumGamemode;
import org.bukkit.World;
import com.google.common.collect.Maps;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_12_R1.PlayerInteractManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_12_R1.WorldServer;
import net.minecraft.server.v1_12_R1.MinecraftServer;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.nms.v1_12_R1.util.PlayerlistTrackerEntry;
import net.citizensnpcs.npc.skin.SkinPacketTracker;
import org.bukkit.Location;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.nms.v1_12_R1.util.PlayerNavigation;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.EnumItemSlot;
import net.citizensnpcs.nms.v1_12_R1.util.PlayerControllerMove;
import net.citizensnpcs.nms.v1_12_R1.util.PlayerControllerJump;
import net.minecraft.server.v1_12_R1.PathType;
import java.util.Map;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_12_R1.EntityPlayer;

public class EntityHumanNPC extends EntityPlayer implements NPCHolder, SkinnableEntity
{
    private final Map<PathType, Float> bz;
    private PlayerControllerJump controllerJump;
    private PlayerControllerMove controllerMove;
    private final Map<EnumItemSlot, ItemStack> equipmentCache;
    private int jumpTicks;
    private PlayerNavigation navigation;
    private final CitizensNPC npc;
    private final Location packetLocationCache;
    private final SkinPacketTracker skinTracker;
    private PlayerlistTrackerEntry trackerEntry;
    private static MethodHandle ADVANCEMENT_DATA_PLAYER;
    private static final float EPSILON = 0.005f;
    private static final Location LOADED_LOCATION;
    
    public EntityHumanNPC(final MinecraftServer minecraftServer, final WorldServer world, final GameProfile gameProfile, final PlayerInteractManager playerInteractManager, final NPC npc) {
        super(minecraftServer, world, gameProfile, playerInteractManager);
        this.bz = Maps.newEnumMap((Class)PathType.class);
        this.equipmentCache = Maps.newEnumMap((Class)EnumItemSlot.class);
        this.jumpTicks = 0;
        this.packetLocationCache = new Location((World)null, 0.0, 0.0, 0.0);
        this.npc = (CitizensNPC)npc;
        if (npc != null) {
            this.skinTracker = new SkinPacketTracker(this);
            playerInteractManager.setGameMode(EnumGamemode.SURVIVAL);
            this.initialise(minecraftServer);
        }
        else {
            this.skinTracker = null;
        }
    }
    
    protected void a(final double d0, final boolean flag, final IBlockData block, final BlockPosition blockposition) {
        if (this.npc == null || !this.npc.isFlyable()) {
            super.a(d0, flag, block, blockposition);
        }
    }
    
    public boolean a(final EntityPlayer entityplayer) {
        return (this.npc == null || this.trackerEntry != null) && super.a(entityplayer);
    }
    
    public void a(final float f, final float f1, final float f2) {
        if (this.npc == null || !this.npc.isFlyable()) {
            super.a(f, f1, f2);
        }
        else {
            NMSImpl.flyingMoveLogic((EntityLiving)this, f, f1, f2);
        }
    }
    
    public float a(final PathType pathtype) {
        return this.bz.containsKey(pathtype) ? this.bz.get(pathtype) : pathtype.a();
    }
    
    public void a(final PathType pathtype, final float f) {
        this.bz.put(pathtype, f);
    }
    
    public void B_() {
        super.B_();
        if (this.npc == null) {
            return;
        }
        this.noclip = this.isSpectator();
        Bukkit.getServer().getPluginManager().unsubscribeFromPermission("bukkit.broadcast.user", (Permissible)this.bukkitEntity);
        final boolean navigating = this.npc.getNavigator().isNavigating() || this.controllerMove.b();
        this.updatePackets(navigating);
        this.npc.update();
    }
    
    protected SoundEffect cf() {
        return NMSImpl.getSoundEffect(this.npc, super.cf(), NPC.Metadata.DEATH_SOUND);
    }
    
    public void collide(final Entity entity) {
        super.collide(entity);
        if (this.npc != null) {
            Util.callCollisionEvent(this.npc, (org.bukkit.entity.Entity)entity.getBukkitEntity());
        }
    }
    
    protected SoundEffect d(final DamageSource damagesource) {
        return NMSImpl.getSoundEffect(this.npc, super.d(damagesource), NPC.Metadata.HURT_SOUND);
    }
    
    public boolean damageEntity(final DamageSource damagesource, final float f) {
        final boolean damaged = super.damageEntity(damagesource, f);
        if (damaged && this.velocityChanged) {
            this.velocityChanged = false;
            Bukkit.getScheduler().runTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
                @Override
                public void run() {
                    EntityHumanNPC.this.velocityChanged = true;
                }
            });
        }
        return damaged;
    }
    
    public void die() {
        super.die();
        this.getAdvancementData().a();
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
        }, 35L);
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
    
    public CraftPlayer getBukkitEntity() {
        if (this.npc != null && !(this.bukkitEntity instanceof NPCHolder)) {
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
    
    public NavigationAbstract getNavigation() {
        return this.navigation;
    }
    
    public NPC getNPC() {
        return this.npc;
    }
    
    public IChatBaseComponent getPlayerListName() {
        if (Settings.Setting.DISABLE_TABLIST.asBoolean()) {
            return (IChatBaseComponent)new ChatComponentText("");
        }
        return super.getPlayerListName();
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
            conn.setPacketListener((PacketListener)(this.playerConnection = new EmptyNetHandler(minecraftServer, conn, this)));
            socket.close();
        }
        catch (final IOException ex) {}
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
        this.setSkinFlags((byte)(-1));
        EmptyAdvancementDataPlayer.clear(this.getAdvancementData());
        try {
            EntityHumanNPC.ADVANCEMENT_DATA_PLAYER.invoke(this, new EmptyAdvancementDataPlayer(minecraftServer, CitizensAPI.getDataFolder().getParentFile(), this));
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public boolean isCollidable() {
        return (this.npc == null) ? super.isCollidable() : (this.npc.data().has(NPC.Metadata.COLLIDABLE) ? this.npc.data().get(NPC.Metadata.COLLIDABLE) : (!this.npc.isProtected()));
    }
    
    public boolean isNavigating() {
        return this.npc.getNavigator().isNavigating();
    }
    
    public boolean m_() {
        return (this.npc == null || !this.npc.isFlyable()) && super.m_();
    }
    
    private void moveOnCurrentHeading() {
        if (this.bd) {
            if (this.onGround && this.jumpTicks == 0) {
                this.cu();
                this.jumpTicks = 10;
            }
        }
        else {
            this.jumpTicks = 0;
        }
        this.be *= 0.98f;
        this.bg *= 0.98f;
        this.bh *= 0.9f;
        this.moveWithFallDamage(this.be, this.bf, this.bg);
        NMS.setHeadYaw((org.bukkit.entity.Entity)this.getBukkitEntity(), this.yaw);
        if (this.jumpTicks > 0) {
            --this.jumpTicks;
        }
    }
    
    private void moveWithFallDamage(final float mx, final float my, final float mz) {
        final double y = this.locY;
        this.a(mx, my, mz);
        if (!this.npc.isProtected()) {
            this.a(this.locY - y, this.onGround);
        }
    }
    
    public void playerTick() {
        if (this.npc == null) {
            super.playerTick();
            return;
        }
        this.Y();
        final boolean navigating = this.npc.getNavigator().isNavigating();
        if (!navigating && this.getBukkitEntity() != null && (!this.npc.hasTrait(Gravity.class) || this.npc.getOrAddTrait(Gravity.class).hasGravity()) && Util.isLoaded(this.getBukkitEntity().getLocation(EntityHumanNPC.LOADED_LOCATION)) && SpigotUtil.checkYSafe(this.locY, this.getBukkitEntity().getWorld())) {
            this.moveWithFallDamage(0.0f, 0.0f, 0.0f);
        }
        if (Math.abs(this.motX) < 0.004999999888241291 && Math.abs(this.motY) < 0.004999999888241291 && Math.abs(this.motZ) < 0.004999999888241291) {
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
        this.cB();
        if (this.npc.data().get(NPC.Metadata.PICKUP_ITEMS, false)) {
            AxisAlignedBB axisalignedbb;
            if (this.isPassenger() && !this.getVehicle().dead) {
                axisalignedbb = this.getBoundingBox().b(this.getVehicle().getBoundingBox()).grow(1.0, 0.0, 1.0);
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
    
    public void setMoveDestination(final double x, final double y, final double z, final double speed) {
        this.controllerMove.a(x, y, z, speed);
    }
    
    public void setShouldJump() {
        this.controllerJump.a();
    }
    
    public void setSkinFlags(final byte flags) {
        this.getDataWatcher().set(EntityHuman.br, (Object)flags);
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
    
    public void setTracked(final PlayerlistTrackerEntry entry) {
        this.trackerEntry = entry;
    }
    
    public void updateAI() {
        this.controllerMove.a();
        this.controllerJump.b();
    }
    
    private void updatePackets(final boolean navigating) {
        if (!this.npc.isUpdating(NPC.NPCUpdate.PACKET)) {
            return;
        }
        this.updateEffects = true;
        boolean itemChanged = false;
        for (final EnumItemSlot slot : EnumItemSlot.values()) {
            final ItemStack equipment = this.getEquipment(slot);
            final ItemStack cache = this.equipmentCache.get(slot);
            if ((cache != null || equipment != null) && ((cache == null ^ equipment == null) || !ItemStack.equals(cache, equipment))) {
                itemChanged = true;
                if (cache != null && !cache.isEmpty()) {
                    this.getAttributeMap().a(cache.a(slot));
                }
                if (equipment != null && !equipment.isEmpty()) {
                    this.getAttributeMap().b(equipment.a(slot));
                }
            }
            this.equipmentCache.put(slot, equipment);
        }
        if (!itemChanged) {
            return;
        }
        final Location current = this.getBukkitEntity().getLocation(this.packetLocationCache);
        final Packet<?>[] packets = (Packet<?>[])new Packet[EnumItemSlot.values().length];
        int i = 0;
        for (final EnumItemSlot slot2 : EnumItemSlot.values()) {
            packets[i++] = (Packet<?>)new PacketPlayOutEntityEquipment(this.getId(), slot2, this.getEquipment(slot2));
        }
        NMSImpl.sendPacketsNearby((Player)this.getBukkitEntity(), current, packets);
    }
    
    public void updatePathfindingRange(final float pathfindingRange) {
        this.navigation.setRange(pathfindingRange);
    }
    
    static {
        EntityHumanNPC.ADVANCEMENT_DATA_PLAYER = NMS.getFinalSetter(EntityPlayer.class, "bY");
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
        
        public void setGameMode(final GameMode mode) {
            super.setGameMode(mode);
            this.getHandle().noclip = (mode == GameMode.SPECTATOR);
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
