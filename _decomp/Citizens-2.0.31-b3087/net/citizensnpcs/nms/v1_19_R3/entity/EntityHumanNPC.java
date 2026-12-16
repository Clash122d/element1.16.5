// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.entity;

import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.MetadataValue;
import java.util.List;
import net.citizensnpcs.api.trait.trait.Inventory;
import org.bukkit.craftbukkit.v1_19_R3.CraftServer;
import org.bukkit.World;
import net.minecraft.server.level.PlayerInteractManager;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftHumanEntity;
import net.minecraft.world.level.material.FluidType;
import net.minecraft.tags.TagKey;
import org.bukkit.permissions.Permissible;
import org.bukkit.util.Vector;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCKnockbackEvent;
import java.net.Socket;
import net.minecraft.server.AdvancementDataPlayer;
import org.bukkit.entity.Player;
import net.citizensnpcs.nms.v1_19_R3.util.EmptyAdvancementDataPlayer;
import net.citizensnpcs.util.NMS;
import java.io.IOException;
import net.minecraft.network.PacketListener;
import net.minecraft.network.NetworkManager;
import net.citizensnpcs.nms.v1_19_R3.network.EmptyNetHandler;
import net.citizensnpcs.nms.v1_19_R3.network.EmptyNetworkManager;
import net.minecraft.network.protocol.EnumProtocolDirection;
import net.citizensnpcs.util.EmptySocket;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.IChatMutableComponent;
import net.minecraft.network.chat.contents.LiteralContents;
import net.citizensnpcs.Settings;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.stats.ServerStatisticManager;
import net.citizensnpcs.trait.SkinTrait;
import net.minecraft.sounds.SoundEffect;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import net.citizensnpcs.nms.v1_19_R3.util.NMSImpl;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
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
import net.citizensnpcs.nms.v1_19_R3.util.EmptyServerStatsCounter;
import net.citizensnpcs.npc.skin.SkinPacketTracker;
import net.citizensnpcs.npc.CitizensNPC;
import net.citizensnpcs.nms.v1_19_R3.util.MobAI;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import net.citizensnpcs.npc.ai.NPCHolder;
import net.minecraft.server.level.EntityPlayer;

public class EntityHumanNPC extends EntityPlayer implements NPCHolder, SkinnableEntity, MobAI.ForwardingMobAI
{
    private MobAI ai;
    private int jumpTicks;
    private final CitizensNPC npc;
    private boolean setBukkitEntity;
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
            this.ai = new MobAI.BasicMobAI((EntityLiving)this);
            this.skinTracker = new SkinPacketTracker(this);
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
    
    public boolean a(final float f, final float f1, final DamageSource damagesource) {
        return (this.npc == null || !this.npc.isFlyable()) && super.a(f, f1, damagesource);
    }
    
    protected void a(final double d0, final boolean flag, final IBlockData iblockdata, final BlockPosition blockposition) {
        if (this.npc == null || !this.npc.isFlyable()) {
            super.a(d0, flag, iblockdata, blockposition);
        }
    }
    
    public void a(final DamageSource damagesource) {
        if (this.aZ) {
            return;
        }
        super.a(damagesource);
        Bukkit.getScheduler().runTaskLater(CitizensAPI.getPlugin(), () -> {
            this.x().a((EntityPlayer)this, Entity.RemovalReason.a);
            ((WorldServer)this.H).k().a((Entity)this);
        }, 15L);
    }
    
    public void m() {
        if (this.npc == null) {
            super.m();
            return;
        }
        super.ao();
        final boolean navigating = this.npc.getNavigator().isNavigating() || this.ai.getMoveControl().b();
        if (!navigating && this.getBukkitEntity() != null && (!this.npc.hasTrait(Gravity.class) || this.npc.getOrAddTrait(Gravity.class).hasGravity()) && Util.isLoaded(this.getBukkitEntity().getLocation(EntityHumanNPC.LOADED_LOCATION)) && SpigotUtil.checkYSafe(this.dn(), this.getBukkitEntity().getWorld())) {
            this.moveWithFallDamage(Vec3D.b);
        }
        final Vec3D mot = this.dj();
        if (Math.abs(mot.c) < 0.003000000026077032 && Math.abs(mot.d) < 0.003000000026077032 && Math.abs(mot.e) < 0.003000000026077032) {
            this.f(Vec3D.b);
        }
        if (navigating) {
            if (!this.ai.getNavigation().l()) {
                this.ai.getNavigation().c();
            }
            this.moveOnCurrentHeading();
        }
        this.tickAI();
        this.z();
        this.ae = this.F_();
        if (this.F_()) {
            this.N = false;
        }
        this.eZ();
        if (this.npc.data().get(NPC.Metadata.PICKUP_ITEMS, false)) {
            AxisAlignedBB axisalignedbb;
            if (this.bL() && !this.cV().dB()) {
                axisalignedbb = this.cD().b(this.cV().cD()).c(1.0, 0.0, 1.0);
            }
            else {
                axisalignedbb = this.cD().c(1.0, 0.5, 1.0);
            }
            for (final Entity entity : this.H.a_((Entity)this, axisalignedbb)) {
                entity.b_((EntityHuman)this);
            }
        }
    }
    
    public MobAI getAI() {
        return this.ai;
    }
    
    public CraftPlayer getBukkitEntity() {
        if (this.npc != null && !this.setBukkitEntity) {
            NMSImpl.setBukkitEntity((Entity)this, (CraftEntity)new PlayerNPC(this));
            this.setBukkitEntity = true;
        }
        return super.getBukkitEntity();
    }
    
    protected SoundEffect x_() {
        return NMSImpl.getSoundEffect(this.npc, super.x_(), NPC.Metadata.DEATH_SOUND);
    }
    
    protected SoundEffect d(final DamageSource damagesource) {
        return NMSImpl.getSoundEffect(this.npc, super.d(damagesource), NPC.Metadata.HURT_SOUND);
    }
    
    public NPC getNPC() {
        return this.npc;
    }
    
    public GameProfile getProfile() {
        return super.fI();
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
            return (IChatBaseComponent)IChatMutableComponent.a((ComponentContents)new LiteralContents(""));
        }
        return super.J();
    }
    
    public boolean a(final DamageSource damagesource, final float f) {
        final boolean damaged = super.a(damagesource, f);
        if (damaged && this.S) {
            this.S = false;
            Bukkit.getScheduler().runTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
                @Override
                public void run() {
                    EntityHumanNPC.this.S = true;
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
        this.ak = 0;
        NMS.setStepHeight((org.bukkit.entity.Entity)this.getBukkitEntity(), 1.0f);
        this.setSkinFlags((byte)(-1));
        EmptyAdvancementDataPlayer.clear(this.M());
        NMSImpl.setAdvancement((Player)this.getBukkitEntity(), new EmptyAdvancementDataPlayer(minecraftServer.ay(), minecraftServer.ac(), minecraftServer.az(), CitizensAPI.getDataFolder().getParentFile(), this));
    }
    
    public boolean br() {
        if (this.npc == null || this.ae || this.fu()) {
            return super.br();
        }
        return Util.inBlock((org.bukkit.entity.Entity)this.getBukkitEntity());
    }
    
    public boolean bn() {
        return (this.npc == null) ? super.bn() : this.npc.data().get(NPC.Metadata.COLLIDABLE, !this.npc.isProtected());
    }
    
    public void q(final double strength, final double dx, final double dz) {
        final NPCKnockbackEvent event = new NPCKnockbackEvent(this.npc, strength, dx, dz);
        Bukkit.getPluginManager().callEvent((Event)event);
        final Vector kb = event.getKnockbackVector();
        if (!event.isCancelled()) {
            super.q(event.getStrength(), kb.getX(), kb.getZ());
        }
    }
    
    private void moveOnCurrentHeading() {
        if (this.bi) {
            if (this.N && this.jumpTicks == 0) {
                this.eS();
                this.jumpTicks = 10;
            }
        }
        else {
            this.jumpTicks = 0;
        }
        this.bj *= 0.98f;
        this.bl *= 0.98f;
        this.moveWithFallDamage(new Vec3D((double)this.bj, (double)this.bk, (double)this.bl));
        NMS.setHeadYaw((org.bukkit.entity.Entity)this.getBukkitEntity(), this.dw());
        if (this.jumpTicks > 0) {
            --this.jumpTicks;
        }
    }
    
    private void moveWithFallDamage(final Vec3D vec) {
        final double y = this.dn();
        this.h(vec);
        if (!this.npc.isProtected()) {
            this.a(this.dn() - y, this.N);
        }
    }
    
    public boolean z_() {
        return (this.npc == null || !this.npc.isFlyable()) && super.z_();
    }
    
    public void j(final double x, final double y, final double z) {
        final Vector vector = Util.callPushEvent(this.npc, x, y, z);
        if (vector != null) {
            super.j(vector.getX(), vector.getY(), vector.getZ());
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
        this.aj().b(EntityHuman.bJ, (Object)flags);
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
    
    public void l() {
        super.l();
        if (this.npc == null) {
            return;
        }
        Bukkit.getServer().getPluginManager().unsubscribeFromPermission("bukkit.broadcast.user", (Permissible)this.getBukkitEntity());
        this.updatePackets(this.npc.getNavigator().isNavigating());
        this.npc.update();
    }
    
    public void tickAI() {
        this.ai.getMoveControl().a();
        this.ai.getJumpControl().b();
    }
    
    public void h(final Vec3D vec3d) {
        if (this.npc == null || !this.npc.isFlyable()) {
            super.h(vec3d);
        }
        else {
            NMSImpl.flyingMoveLogic((EntityLiving)this, vec3d);
        }
    }
    
    public boolean a(final TagKey<FluidType> tagkey, final double d0) {
        final Vec3D old = this.dj().b(0.0, 0.0, 0.0);
        final boolean res = super.a((TagKey)tagkey, d0);
        if (!this.npc.isPushableByFluids()) {
            this.f(old);
        }
        return res;
    }
    
    private void updatePackets(final boolean navigating) {
        if (!this.npc.isUpdating(NPC.NPCUpdate.PACKET)) {
            return;
        }
        this.bS = true;
    }
    
    static {
        GAMEMODE_SETTING = NMS.getFirstMethodHandle(PlayerInteractManager.class, true, EnumGamemode.class, EnumGamemode.class);
        LOADED_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
    }
    
    public static class PlayerNPC extends CraftPlayer implements NPCHolder, SkinnableEntity
    {
        private final CitizensNPC npc;
        
        private PlayerNPC(final EntityHumanNPC entity) {
            super((CraftServer)Bukkit.getServer(), (EntityPlayer)entity);
            (this.npc = entity.npc).getOrAddTrait(Inventory.class);
        }
        
        public boolean canSee(final org.bukkit.entity.Entity entity) {
            return (entity == null || !entity.getType().name().contains("ITEM_FRAME")) && super.canSee(entity);
        }
        
        public Player getBukkitEntity() {
            return (Player)this;
        }
        
        public EntityHumanNPC getHandle() {
            return (EntityHumanNPC)this.entity;
        }
        
        public List<MetadataValue> getMetadata(final String metadataKey) {
            return ((CraftServer)Bukkit.getServer()).getEntityMetadata().getMetadata((Object)this, metadataKey);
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
            return ((CraftServer)Bukkit.getServer()).getEntityMetadata().hasMetadata((Object)this, metadataKey);
        }
        
        public void removeMetadata(final String metadataKey, final Plugin owningPlugin) {
            ((CraftServer)Bukkit.getServer()).getEntityMetadata().removeMetadata((Object)this, metadataKey, owningPlugin);
        }
        
        public void setMetadata(final String metadataKey, final MetadataValue newMetadataValue) {
            ((CraftServer)Bukkit.getServer()).getEntityMetadata().setMetadata((Object)this, metadataKey, newMetadataValue);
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
