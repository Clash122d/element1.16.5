// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.entity;

import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.MetadataValue;
import java.util.List;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.trait.trait.Inventory;
import org.bukkit.craftbukkit.v1_18_R2.CraftServer;
import org.bukkit.World;
import net.minecraft.server.level.PlayerInteractManager;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftHumanEntity;
import org.bukkit.permissions.Permissible;
import org.bukkit.util.Vector;
import java.net.Socket;
import net.minecraft.server.AdvancementDataPlayer;
import org.bukkit.entity.Player;
import net.citizensnpcs.nms.v1_18_R2.util.EmptyAdvancementDataPlayer;
import net.citizensnpcs.util.NMS;
import java.io.IOException;
import net.minecraft.network.PacketListener;
import net.minecraft.network.NetworkManager;
import net.citizensnpcs.nms.v1_18_R2.network.EmptyNetHandler;
import net.citizensnpcs.nms.v1_18_R2.network.EmptyNetworkManager;
import net.minecraft.network.protocol.EnumProtocolDirection;
import net.citizensnpcs.util.EmptySocket;
import net.minecraft.network.chat.ChatComponentText;
import net.citizensnpcs.Settings;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.stats.ServerStatisticManager;
import net.citizensnpcs.trait.SkinTrait;
import net.minecraft.sounds.SoundEffect;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import net.citizensnpcs.nms.v1_18_R2.util.NMSImpl;
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftPlayer;
import net.minecraft.network.protocol.Packet;
import java.util.Iterator;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.phys.Vec3D;
import net.citizensnpcs.api.util.SpigotUtil;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.Gravity;
import net.minecraft.world.entity.Entity;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.minecraft.core.BlockPosition;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.level.EnumGamemode;
import net.minecraft.world.entity.EntityLiving;
import net.citizensnpcs.api.npc.NPC;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.level.WorldServer;
import net.minecraft.server.MinecraftServer;
import org.bukkit.Location;
import java.lang.invoke.MethodHandle;
import net.citizensnpcs.nms.v1_18_R2.util.EmptyServerStatsCounter;
import net.citizensnpcs.npc.skin.SkinPacketTracker;
import net.citizensnpcs.nms.v1_18_R2.util.PlayerlistTracker;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.nms.v1_18_R2.util.MobAI;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.level.EntityPlayer;

public class EntityHumanNPC extends EntityPlayer implements NPCHolder, SkinnableEntity, MobAI.ForwardingMobAI
{
    private MobAI ai;
    private int jumpTicks;
    private final CitizensNPC npc;
    private PlayerlistTracker playerlistTracker;
    private final SkinPacketTracker skinTracker;
    private EmptyServerStatsCounter statsCache;
    private static final float EPSILON = 0.003f;
    private static final MethodHandle GAMEMODE_SETTING;
    private static final Location LOADED_LOCATION;
    
    public EntityHumanNPC(final MinecraftServer minecraftServer, final WorldServer world, final GameProfile gameProfile, final NPC npc) {
        super(minecraftServer, world, gameProfile);
        this.jumpTicks = 0;
        this.npc = (CitizensNPC)npc;
        if (npc != null) {
            this.skinTracker = new SkinPacketTracker(this);
            this.ai = new MobAI.BasicMobAI((EntityLiving)this);
            try {
                EntityHumanNPC.GAMEMODE_SETTING.invoke(this.d, EnumGamemode.a, (Void)null);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            this.initialise(minecraftServer);
        }
        else {
            this.skinTracker = null;
        }
    }
    
    public boolean a(final EntityPlayer entityplayer) {
        return (this.npc == null || this.playerlistTracker != null) && super.a(entityplayer);
    }
    
    public boolean a(final float f, final float f1, final DamageSource damagesource) {
        return (this.npc == null || !this.npc.isFlyable()) && super.a(f, f1, damagesource);
    }
    
    protected void a(final double d0, final boolean flag, final IBlockData iblockdata, final BlockPosition blockposition) {
        if (this.npc == null || !this.npc.isFlyable()) {
            super.a(d0, flag, iblockdata, blockposition);
        }
    }
    
    public void a(final DamageSource damagesource) {
        if (this.be) {
            return;
        }
        super.a(damagesource);
        Bukkit.getScheduler().runTaskLater(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
            @Override
            public void run() {
                EntityHumanNPC.this.x().a((EntityPlayer)EntityHumanNPC.this, Entity.RemovalReason.a);
                ((WorldServer)EntityHumanNPC.this.s).k().a((Entity)EntityHumanNPC.this);
            }
        }, 15L);
    }
    
    public void l() {
        if (this.npc == null) {
            super.l();
            return;
        }
        super.an();
        final boolean navigating = this.npc.getNavigator().isNavigating() || this.ai.getMoveControl().b();
        if (!navigating && this.getBukkitEntity() != null && (!this.npc.hasTrait(Gravity.class) || this.npc.getOrAddTrait(Gravity.class).hasGravity()) && Util.isLoaded(this.getBukkitEntity().getLocation(EntityHumanNPC.LOADED_LOCATION)) && SpigotUtil.checkYSafe(this.de(), this.getBukkitEntity().getWorld())) {
            this.moveWithFallDamage(Vec3D.a);
        }
        final Vec3D mot = this.da();
        if (Math.abs(mot.b) < 0.003000000026077032 && Math.abs(mot.c) < 0.003000000026077032 && Math.abs(mot.d) < 0.003000000026077032) {
            this.g(Vec3D.a);
        }
        if (navigating) {
            if (!this.ai.getNavigation().l()) {
                this.ai.getNavigation().c();
            }
            this.moveOnCurrentHeading();
        }
        this.ai.getJumpControl().b();
        this.ai.getMoveControl().a();
        this.x();
        this.Q = this.B_();
        if (this.B_()) {
            this.y = false;
        }
        this.eG();
        if (this.npc.data().get(NPC.Metadata.PICKUP_ITEMS, false)) {
            AxisAlignedBB axisalignedbb;
            if (this.bF() && !this.cN().dp()) {
                axisalignedbb = this.cw().b(this.cN().cw()).c(1.0, 0.0, 1.0);
            }
            else {
                axisalignedbb = this.cw().c(1.0, 0.5, 1.0);
            }
            for (final Entity entity : this.s.a_((Entity)this, axisalignedbb)) {
                entity.b((EntityHuman)this);
            }
        }
    }
    
    public Packet<?> S() {
        if (this.playerlistTracker != null) {
            this.playerlistTracker.updateLastPlayer();
        }
        return (Packet<?>)super.S();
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
    
    protected SoundEffect x_() {
        return NMSImpl.getSoundEffect(this.npc, super.x_(), NPC.Metadata.DEATH_SOUND);
    }
    
    protected SoundEffect c(final DamageSource damagesource) {
        return NMSImpl.getSoundEffect(this.npc, super.c(damagesource), NPC.Metadata.HURT_SOUND);
    }
    
    public NPC getNPC() {
        return this.npc;
    }
    
    public GameProfile getProfile() {
        return super.fq();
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
    
    public ServerStatisticManager D() {
        return (this.statsCache == null) ? (this.statsCache = new EmptyServerStatsCounter()) : this.statsCache;
    }
    
    public IChatBaseComponent J() {
        if (Settings.Setting.DISABLE_TABLIST.asBoolean()) {
            return (IChatBaseComponent)new ChatComponentText("");
        }
        return super.J();
    }
    
    public boolean a(final DamageSource damagesource, final float f) {
        final boolean damaged = super.a(damagesource, f);
        if (damaged && this.D) {
            this.D = false;
            Bukkit.getScheduler().runTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
                @Override
                public void run() {
                    EntityHumanNPC.this.D = true;
                }
            });
        }
        return damaged;
    }
    
    private void initialise(final MinecraftServer minecraftServer) {
        final Socket socket = new EmptySocket();
        EmptyNetworkManager conn = null;
        try {
            conn = new EmptyNetworkManager(EnumProtocolDirection.b);
            conn.a((PacketListener)(this.b = new EmptyNetHandler(minecraftServer, conn, this)));
            socket.close();
        }
        catch (final IOException ex) {}
        this.W = 0;
        NMS.setStepHeight((org.bukkit.entity.Entity)this.getBukkitEntity(), 1.0f);
        this.setSkinFlags((byte)(-1));
        EmptyAdvancementDataPlayer.clear(this.M());
        NMSImpl.setAdvancement((Player)this.getBukkitEntity(), new EmptyAdvancementDataPlayer(minecraftServer.aw(), minecraftServer.ac(), minecraftServer.ax(), CitizensAPI.getDataFolder().getParentFile(), this));
    }
    
    public boolean bm() {
        if (this.npc == null || this.Q || this.fc()) {
            return super.bm();
        }
        return Util.inBlock((org.bukkit.entity.Entity)this.getBukkitEntity());
    }
    
    public boolean bi() {
        return (this.npc == null) ? super.bi() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
    }
    
    private void moveOnCurrentHeading() {
        if (this.bn) {
            if (this.y && this.jumpTicks == 0) {
                this.eA();
                this.jumpTicks = 10;
            }
        }
        else {
            this.jumpTicks = 0;
        }
        this.bo *= 0.98f;
        this.bq *= 0.98f;
        this.moveWithFallDamage(new Vec3D((double)this.bo, (double)this.bp, (double)this.bq));
        NMS.setHeadYaw((org.bukkit.entity.Entity)this.getBukkitEntity(), this.dn());
        if (this.jumpTicks > 0) {
            --this.jumpTicks;
        }
    }
    
    private void moveWithFallDamage(final Vec3D vec) {
        final double y = this.de();
        this.h(vec);
        if (!this.npc.isProtected()) {
            this.a(this.de() - y, this.y);
        }
    }
    
    public boolean b_() {
        return (this.npc == null || !this.npc.isFlyable()) && super.b_();
    }
    
    public void i(final double x, final double y, final double z) {
        final Vector vector = Util.callPushEvent(this.npc, x, y, z);
        if (vector != null) {
            super.i(vector.getX(), vector.getY(), vector.getZ());
        }
    }
    
    public void g(final Entity entity) {
        super.g(entity);
        if (this.npc != null) {
            Util.callCollisionEvent(this.npc, (org.bukkit.entity.Entity)entity.getBukkitEntity());
        }
    }
    
    public void a(final Entity.RemovalReason reason) {
        super.a(reason);
        this.M().b();
    }
    
    public void setSkinFlags(final byte flags) {
        this.ai().b(EntityHuman.bP, (Object)flags);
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
    
    public void k() {
        super.k();
        if (this.npc == null) {
            return;
        }
        Bukkit.getServer().getPluginManager().unsubscribeFromPermission("bukkit.broadcast.user", (Permissible)this.getBukkitEntity());
        this.updatePackets(this.npc.getNavigator().isNavigating());
        this.npc.update();
    }
    
    public void h(final Vec3D vec3d) {
        if (this.npc == null || !this.npc.isFlyable()) {
            super.h(vec3d);
        }
        else {
            NMSImpl.flyingMoveLogic((EntityLiving)this, vec3d);
        }
    }
    
    private void updatePackets(final boolean navigating) {
        if (!this.npc.isUpdating(NPC.NPCUpdate.PACKET)) {
            return;
        }
        this.bW = true;
    }
    
    static {
        GAMEMODE_SETTING = NMS.getFirstMethodHandle(PlayerInteractManager.class, true, EnumGamemode.class, EnumGamemode.class);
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
        
        public boolean canSee(final org.bukkit.entity.Entity entity) {
            return (entity == null || entity.getType() != EntityType.ITEM_FRAME) && super.canSee(entity);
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
