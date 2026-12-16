// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.entity;

import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.MetadataValue;
import java.util.List;
import net.citizensnpcs.api.trait.trait.Inventory;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import org.bukkit.World;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftHumanEntity;
import java.util.Iterator;
import net.minecraft.server.v1_16_R3.AxisAlignedBB;
import org.bukkit.permissions.Permissible;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.citizensnpcs.api.util.SpigotUtil;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.Gravity;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.NetworkManager;
import java.net.Socket;
import net.minecraft.server.v1_16_R3.AdvancementDataPlayer;
import org.bukkit.entity.Player;
import net.citizensnpcs.nms.v1_16_R3.util.EmptyAdvancementDataPlayer;
import net.citizensnpcs.util.NMS;
import java.io.IOException;
import net.minecraft.server.v1_16_R3.PacketListener;
import net.citizensnpcs.nms.v1_16_R3.network.EmptyNetHandler;
import net.citizensnpcs.nms.v1_16_R3.network.EmptyNetworkManager;
import net.minecraft.server.v1_16_R3.EnumProtocolDirection;
import net.citizensnpcs.util.EmptySocket;
import org.bukkit.util.Vector;
import net.minecraft.server.v1_16_R3.SoundEffect;
import net.citizensnpcs.trait.SkinTrait;
import net.minecraft.server.v1_16_R3.ChatComponentText;
import net.citizensnpcs.Settings;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.citizensnpcs.nms.v1_16_R3.util.NMSImpl;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.minecraft.server.v1_16_R3.DamageSource;
import net.citizensnpcs.util.Util;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.EnumGamemode;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.citizensnpcs.api.npc.NPC;
import net.minecraft.server.v1_16_R3.PlayerInteractManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import org.bukkit.Location;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.npc.skin.SkinPacketTracker;
import net.citizensnpcs.nms.v1_16_R3.util.PlayerlistTracker;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.nms.v1_16_R3.util.MobAI;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.v1_16_R3.EntityPlayer;

public class EntityHumanNPC extends EntityPlayer implements NPCHolder, SkinnableEntity, MobAI.ForwardingMobAI
{
    private MobAI ai;
    private int jumpTicks;
    private final CitizensNPC npc;
    private PlayerlistTracker playerlistTracker;
    private final SkinPacketTracker skinTracker;
    private static final MethodHandle DETECT_EQUIPMENT_UPDATES;
    private static final float EPSILON = 0.003f;
    private static final Location LOADED_LOCATION;
    
    public EntityHumanNPC(final MinecraftServer minecraftServer, final WorldServer world, final GameProfile gameProfile, final PlayerInteractManager playerInteractManager, final NPC npc) {
        super(minecraftServer, world, gameProfile, playerInteractManager);
        this.jumpTicks = 0;
        this.npc = (CitizensNPC)npc;
        if (npc != null) {
            this.ai = new MobAI.BasicMobAI((EntityLiving)this);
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
        return (this.npc == null || this.playerlistTracker != null) && super.a(entityplayer);
    }
    
    public boolean b(final float f, final float f1) {
        return (this.npc == null || !this.npc.isFlyable()) && super.b(f, f1);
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
                ((WorldServer)EntityHumanNPC.this.world).removeEntity((Entity)EntityHumanNPC.this);
            }
        }, 15L);
    }
    
    public void g(final Vec3D vec3d) {
        if (this.npc == null || !this.npc.isFlyable()) {
            super.g(vec3d);
        }
        else {
            NMSImpl.flyingMoveLogic((EntityLiving)this, vec3d);
        }
    }
    
    public MobAI getAI() {
        return this.ai;
    }
    
    public CraftPlayer getBukkitEntity() {
        if (this.npc != null && !(super.getBukkitEntity() instanceof NPCHolder)) {
            NMSImpl.setBukkitEntity((Entity)this, (CraftEntity)new PlayerNPC(this));
        }
        return super.getBukkitEntity();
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
        this.invulnerableTicks = 0;
        NMS.setStepHeight((org.bukkit.entity.Entity)this.getBukkitEntity(), 1.0f);
        this.setSkinFlags((byte)(-1));
        EmptyAdvancementDataPlayer.clear(this.getAdvancementData());
        NMSImpl.setAdvancement((Player)this.getBukkitEntity(), new EmptyAdvancementDataPlayer(minecraftServer.getDataFixer(), minecraftServer.getPlayerList(), minecraftServer.getAdvancementData(), CitizensAPI.getDataFolder().getParentFile(), this));
    }
    
    public boolean isClimbing() {
        return (this.npc == null || !this.npc.isFlyable()) && super.isClimbing();
    }
    
    public boolean isCollidable() {
        return (this.npc == null) ? super.isCollidable() : (this.npc.data().has(NPC.Metadata.COLLIDABLE) ? this.npc.data().get(NPC.Metadata.COLLIDABLE) : (!this.npc.isProtected()));
    }
    
    private void moveOnCurrentHeading() {
        if (this.jumping) {
            if (this.onGround && this.jumpTicks == 0) {
                this.jump();
                this.jumpTicks = 10;
            }
        }
        else {
            this.jumpTicks = 0;
        }
        this.aR *= 0.98f;
        this.aT *= 0.98f;
        this.moveWithFallDamage(new Vec3D((double)this.aR, (double)this.aS, (double)this.aT));
        NMS.setHeadYaw((org.bukkit.entity.Entity)this.getBukkitEntity(), this.yaw);
        if (this.jumpTicks > 0) {
            --this.jumpTicks;
        }
    }
    
    private void moveWithFallDamage(final Vec3D vec) {
        final double y = this.locY();
        this.g(vec);
        if (!this.npc.isProtected()) {
            this.a(this.locY() - y, this.onGround);
        }
    }
    
    public Packet<?> P() {
        return (Packet<?>)super.P();
    }
    
    public void playerTick() {
        if (this.npc == null) {
            super.playerTick();
            return;
        }
        this.entityBaseTick();
        final boolean navigating = this.npc.getNavigator().isNavigating() || this.ai.getMoveControl().b();
        if (!navigating && this.getBukkitEntity() != null && (!this.npc.hasTrait(Gravity.class) || this.npc.getOrAddTrait(Gravity.class).hasGravity()) && Util.isLoaded(this.getBukkitEntity().getLocation(EntityHumanNPC.LOADED_LOCATION)) && SpigotUtil.checkYSafe(this.locY(), this.getBukkitEntity().getWorld())) {
            this.moveWithFallDamage(new Vec3D(0.0, 0.0, 0.0));
        }
        final Vec3D mot = this.getMot();
        if (Math.abs(mot.getX()) < 0.003000000026077032 && Math.abs(mot.getY()) < 0.003000000026077032 && Math.abs(mot.getZ()) < 0.003000000026077032) {
            this.setMot(new Vec3D(0.0, 0.0, 0.0));
        }
        if (navigating) {
            if (!NMSImpl.isNavigationFinished(this.ai.getNavigation())) {
                NMSImpl.updateNavigation(this.ai.getNavigation());
            }
            this.moveOnCurrentHeading();
        }
        this.ai.getMoveControl().a();
        this.ai.getJumpControl().b();
        this.collideNearby();
    }
    
    public void setSkinFlags(final byte flags) {
        this.getDataWatcher().set(EntityHuman.bi, (Object)flags);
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
    
    public void setTracked(final PlayerlistTracker tracker) {
        this.playerlistTracker = tracker;
    }
    
    public void tick() {
        super.tick();
        if (this.npc == null) {
            return;
        }
        this.noclip = this.isSpectator();
        Bukkit.getServer().getPluginManager().unsubscribeFromPermission("bukkit.broadcast.user", (Permissible)this.getBukkitEntity());
        if (EntityHumanNPC.DETECT_EQUIPMENT_UPDATES != null) {
            try {
                EntityHumanNPC.DETECT_EQUIPMENT_UPDATES.invoke(this);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        final boolean navigating = this.npc.getNavigator().isNavigating();
        this.updatePackets(navigating);
        this.npc.update();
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
                    entity.pickup((EntityHuman)this);
                }
            }
        }
    }
    
    private void updatePackets(final boolean navigating) {
        if (!this.npc.isUpdating(NPC.NPCUpdate.PACKET)) {
            return;
        }
        this.updateEffects = true;
    }
    
    static {
        DETECT_EQUIPMENT_UPDATES = NMS.getMethodHandle(EntityLiving.class, "p", true, (Class<?>[])new Class[0]);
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
