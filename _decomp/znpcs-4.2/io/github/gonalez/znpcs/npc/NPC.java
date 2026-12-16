// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import io.github.gonalez.znpcs.npc.conversation.ConversationModel;
import org.bukkit.entity.Player;
import com.mojang.authlib.properties.PropertyMap;
import java.util.Iterator;
import com.google.common.collect.ImmutableList;
import io.github.gonalez.znpcs.ServersNPC;
import java.util.Collections;
import io.github.gonalez.znpcs.UnexpectedCallException;
import io.github.gonalez.znpcs.utility.Utils;
import java.lang.reflect.Constructor;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Method;
import io.github.gonalez.znpcs.utility.location.ZLocation;
import org.bukkit.Location;
import com.mojang.authlib.properties.Property;
import java.util.HashSet;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import io.github.gonalez.znpcs.npc.hologram.Hologram;
import io.github.gonalez.znpcs.npc.packet.PacketCache;
import io.github.gonalez.znpcs.user.ZUser;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;

public class NPC
{
    private static final ConcurrentMap<Integer, NPC> NPC_MAP;
    private static final String PROFILE_TEXTURES = "textures";
    private static final String START_PREFIX = "[ZNPC] ";
    private final Set<ZUser> viewers;
    private final PacketCache packets;
    private final NPCModel npcPojo;
    private final Hologram hologram;
    private final String npcName;
    private final NPCSkin npcSkin;
    private long lastMove;
    private int entityID;
    private Object glowColor;
    private Object tabConstructor;
    private Object updateTabConstructor;
    private Object nmsEntity;
    private Object bukkitEntity;
    private UUID uuid;
    private GameProfile gameProfile;
    private NPCPath.PathInitializer npcPath;
    
    public NPC(final NPCModel npcModel, final boolean load) {
        this.viewers = new HashSet<ZUser>();
        this.packets = new PacketCache();
        this.lastMove = -1L;
        this.npcPojo = npcModel;
        this.hologram = new Hologram(this);
        this.npcName = NamingType.DEFAULT.resolve(this);
        this.npcSkin = NPCSkin.forValues(npcModel.getSkin(), npcModel.getSignature());
        if (load) {
            this.onLoad();
        }
    }
    
    public NPC(final NPCModel npcModel) {
        this(npcModel, false);
    }
    
    public void onLoad() {
        if (NPC.NPC_MAP.containsKey(this.getNpcPojo().getId())) {
            throw new IllegalStateException("npc with id " + this.getNpcPojo().getId() + " already exists.");
        }
        this.gameProfile = new GameProfile(UUID.randomUUID(), "[ZNPC] " + this.npcName);
        this.gameProfile.getProperties().put((Object)"textures", (Object)new Property("textures", this.npcPojo.getSkin(), this.npcPojo.getSignature()));
        this.changeType(this.npcPojo.getNpcType());
        this.updateProfile(this.gameProfile.getProperties());
        this.setLocation(this.getNpcPojo().getLocation().bukkitLocation(), false);
        this.hologram.createHologram();
        if (this.npcPojo.getPathName() != null) {
            this.setPath(NPCPath.AbstractTypeWriter.find(this.npcPojo.getPathName()));
        }
        this.npcPojo.getCustomizationMap().forEach((key, value) -> this.npcPojo.getNpcType().updateCustomization(this, key, value));
        NPC.NPC_MAP.put(this.getNpcPojo().getId(), this);
    }
    
    public NPCModel getNpcPojo() {
        return this.npcPojo;
    }
    
    public UUID getUUID() {
        return this.uuid;
    }
    
    public int getEntityID() {
        return this.entityID;
    }
    
    public Object getBukkitEntity() {
        return this.bukkitEntity;
    }
    
    public Object getNmsEntity() {
        return this.nmsEntity;
    }
    
    public Object getGlowColor() {
        return this.glowColor;
    }
    
    public GameProfile getGameProfile() {
        return this.gameProfile;
    }
    
    public NPCPath.PathInitializer getNpcPath() {
        return this.npcPath;
    }
    
    public Hologram getHologram() {
        return this.hologram;
    }
    
    public Set<ZUser> getViewers() {
        return this.viewers;
    }
    
    public PacketCache getPackets() {
        return this.packets;
    }
    
    public void setGlowColor(final Object glowColor) {
        this.glowColor = glowColor;
    }
    
    public void setLocation(Location location, final boolean updateTime) {
        try {
            if (this.npcPath == null) {
                this.lookAt(null, location, true);
                if (updateTime) {
                    this.lastMove = System.nanoTime();
                }
                this.npcPojo.setLocation(new ZLocation(location = new Location(location.getWorld(), location.getBlockX() + 0.5, location.getY(), location.getBlockZ() + 0.5, location.getYaw(), location.getPitch())));
            }
            CacheRegistry.SET_LOCATION_METHOD.load().invoke(this.nmsEntity, location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
            final Object npcTeleportPacket = CacheRegistry.PACKET_PLAY_OUT_ENTITY_TELEPORT_CONSTRUCTOR.load().newInstance(this.nmsEntity);
            this.viewers.forEach(player -> Utils.sendPackets(player, npcTeleportPacket));
            this.hologram.setLocation(location, this.npcPojo.getNpcType().getHoloHeight());
        }
        catch (final ReflectiveOperationException operationException) {
            throw new UnexpectedCallException(operationException);
        }
    }
    
    public void changeSkin(final NPCSkin skinFetch) {
        this.npcPojo.setSkin(skinFetch.getTexture());
        this.npcPojo.setSignature(skinFetch.getSignature());
        this.gameProfile.getProperties().clear();
        this.gameProfile.getProperties().put((Object)"textures", (Object)new Property("textures", this.npcPojo.getSkin(), this.npcPojo.getSignature()));
        this.updateProfile(this.gameProfile.getProperties());
        this.deleteViewers();
    }
    
    public void setSecondLayerSkin() {
        try {
            final Object dataWatcherObject = CacheRegistry.GET_DATA_WATCHER_METHOD.load().invoke(this.nmsEntity, new Object[0]);
            if (Utils.versionNewer(9)) {
                CacheRegistry.SET_DATA_WATCHER_METHOD.load().invoke(dataWatcherObject, CacheRegistry.DATA_WATCHER_OBJECT_CONSTRUCTOR.load().newInstance(this.npcSkin.getLayerIndex(), CacheRegistry.DATA_WATCHER_REGISTER_FIELD.load()), 127);
            }
            else {
                CacheRegistry.WATCH_DATA_WATCHER_METHOD.load().invoke(dataWatcherObject, 10, 127);
            }
        }
        catch (final ReflectiveOperationException operationException) {
            throw new UnexpectedCallException(operationException);
        }
    }
    
    public synchronized void changeType(final NPCType npcType) {
        this.deleteViewers();
        try {
            final Object nmsWorld = CacheRegistry.GET_HANDLE_WORLD_METHOD.load().invoke(this.getLocation().getWorld(), new Object[0]);
            final boolean isPlayer = npcType == NPCType.PLAYER;
            this.nmsEntity = (isPlayer ? this.packets.getProxyInstance().getPlayerPacket(nmsWorld, this.gameProfile) : (Utils.versionNewer(14) ? npcType.getConstructor().newInstance(npcType.getNmsEntityType(), nmsWorld) : npcType.getConstructor().newInstance(nmsWorld)));
            this.bukkitEntity = CacheRegistry.GET_BUKKIT_ENTITY_METHOD.load().invoke(this.nmsEntity, new Object[0]);
            this.uuid = (UUID)CacheRegistry.GET_UNIQUE_ID_METHOD.load().invoke(this.nmsEntity, new Object[0]);
            if (isPlayer) {
                try {
                    this.tabConstructor = CacheRegistry.PACKET_PLAY_OUT_PLAYER_INFO_CONSTRUCTOR.load().newInstance(CacheRegistry.ADD_PLAYER_FIELD.load(), Collections.singletonList(this.nmsEntity));
                }
                catch (final Throwable e) {
                    this.tabConstructor = CacheRegistry.PACKET_PLAY_OUT_PLAYER_INFO_CONSTRUCTOR.load().newInstance(CacheRegistry.ADD_PLAYER_FIELD.load(), this.nmsEntity);
                    this.updateTabConstructor = CacheRegistry.PACKET_PLAY_OUT_PLAYER_INFO_CONSTRUCTOR.load().newInstance(CacheRegistry.UPDATE_LISTED_FIELD.load(), this.nmsEntity);
                }
                this.setSecondLayerSkin();
            }
            this.npcPojo.setNpcType(npcType);
            this.setLocation(this.getLocation(), false);
            this.packets.flushCache("spawnPacket", "removeTab");
            this.entityID = (int)CacheRegistry.GET_ENTITY_ID.load().invoke(this.nmsEntity, new Object[0]);
            FunctionFactory.findFunctionsForNpc(this).forEach(function -> function.resolve(this));
            this.getPackets().getProxyInstance().update(this.packets);
            this.hologram.createHologram();
        }
        catch (final ReflectiveOperationException operationException) {
            throw new UnexpectedCallException(operationException);
        }
    }
    
    public synchronized void spawn(final ZUser user) {
        try {
            if (this.viewers.contains(user)) {
                this.delete(user);
            }
            this.viewers.add(user);
            final boolean npcIsPlayer = this.npcPojo.getNpcType() == NPCType.PLAYER;
            if (FunctionFactory.isTrue(this, "glow") || npcIsPlayer) {
                final ImmutableList<Object> scoreboardPackets = this.packets.getProxyInstance().updateScoreboard(this);
                scoreboardPackets.forEach(p -> Utils.sendPackets(user, p));
            }
            if (npcIsPlayer) {
                if (FunctionFactory.isTrue(this, "mirror")) {
                    this.updateProfile(user.getGameProfile().getProperties());
                }
                Utils.sendPackets(user, this.tabConstructor, this.updateTabConstructor);
            }
            Utils.sendPackets(user, this.packets.getProxyInstance().getSpawnPacket(this.nmsEntity, npcIsPlayer));
            if (FunctionFactory.isTrue(this, "holo")) {
                this.hologram.spawn(user);
            }
            this.updateMetadata(Collections.singleton(user));
            this.sendEquipPackets(user);
            this.lookAt(user, this.getLocation(), true);
            if (npcIsPlayer) {
                final Object removeTabPacket = this.packets.getProxyInstance().getTabRemovePacket(this.nmsEntity);
                ServersNPC.SCHEDULER.scheduleSyncDelayedTask(() -> Utils.sendPackets(user, removeTabPacket, this.updateTabConstructor), 60);
            }
        }
        catch (final ReflectiveOperationException operationException) {
            this.delete(user);
            throw new UnexpectedCallException(operationException);
        }
    }
    
    public synchronized void delete(final ZUser user) {
        if (!this.viewers.contains(user)) {
            throw new IllegalStateException(user.getUUID().toString() + " is not a viewer.");
        }
        this.viewers.remove(user);
        this.handleDelete(user);
    }
    
    private void handleDelete(final ZUser user) {
        try {
            if (this.npcPojo.getNpcType() == NPCType.PLAYER) {
                this.packets.getProxyInstance().getTabRemovePacket(this.nmsEntity);
            }
            this.hologram.delete(user);
            Utils.sendPackets(user, this.packets.getProxyInstance().getDestroyPacket(this.entityID));
        }
        catch (final ReflectiveOperationException operationException) {
            throw new UnexpectedCallException(operationException);
        }
    }
    
    public void lookAt(final ZUser player, final Location location, final boolean rotation) {
        final long lastMoveNanos = System.nanoTime() - this.lastMove;
        if (this.lastMove > 1L && lastMoveNanos < 1000000000L) {
            return;
        }
        final Location direction = rotation ? location : this.npcPojo.getLocation().bukkitLocation().clone().setDirection(location.clone().subtract(this.npcPojo.getLocation().bukkitLocation().clone()).toVector());
        try {
            final Object lookPacket = CacheRegistry.PACKET_PLAY_OUT_ENTITY_LOOK_CONSTRUCTOR.load().newInstance(this.entityID, (byte)(direction.getYaw() * 256.0f / 360.0f), (byte)(direction.getPitch() * 256.0f / 360.0f), Boolean.TRUE);
            final Object headRotationPacket = CacheRegistry.PACKET_PLAY_OUT_ENTITY_HEAD_ROTATION_CONSTRUCTOR.load().newInstance(this.nmsEntity, (byte)(direction.getYaw() * 256.0f / 360.0f));
            if (player != null) {
                Utils.sendPackets(player, lookPacket, headRotationPacket);
            }
            else {
                this.viewers.forEach(players -> Utils.sendPackets(players, headRotationPacket));
            }
        }
        catch (final ReflectiveOperationException operationException) {
            throw new UnexpectedCallException(operationException);
        }
    }
    
    public void deleteViewers() {
        for (final ZUser user : this.viewers) {
            this.handleDelete(user);
        }
        this.viewers.clear();
    }
    
    protected void updateMetadata(final Iterable<ZUser> users) {
        try {
            final Object metaData = this.packets.getProxyInstance().getMetadataPacket(this.entityID, this.nmsEntity);
            for (final ZUser user : users) {
                Utils.sendPackets(user, metaData);
            }
        }
        catch (final ReflectiveOperationException operationException) {
            operationException.getCause().printStackTrace();
            operationException.printStackTrace();
        }
    }
    
    public void updateProfile(final PropertyMap propertyMap) {
        if (this.npcPojo.getNpcType() != NPCType.PLAYER) {
            return;
        }
        try {
            final Object gameProfileObj = CacheRegistry.GET_PROFILE_METHOD.load().invoke(this.nmsEntity, new Object[0]);
            Utils.setValue(gameProfileObj, "name", this.gameProfile.getName());
            Utils.setValue(gameProfileObj, "id", this.gameProfile.getId());
            Utils.setValue(gameProfileObj, "properties", propertyMap);
        }
        catch (final ReflectiveOperationException operationException) {
            throw new UnexpectedCallException(operationException);
        }
    }
    
    public void sendEquipPackets(final ZUser zUser) {
        if (this.npcPojo.getNpcEquip().isEmpty()) {
            return;
        }
        try {
            final ImmutableList<Object> equipPackets = this.packets.getProxyInstance().getEquipPackets(this);
            equipPackets.forEach(o -> Utils.sendPackets(zUser, o));
        }
        catch (final ReflectiveOperationException operationException) {
            throw new UnexpectedCallException(operationException.getCause());
        }
    }
    
    public void setPath(final NPCPath.AbstractTypeWriter typeWriter) {
        if (typeWriter == null) {
            this.npcPath = null;
            this.npcPojo.setPathName("none");
        }
        else {
            this.npcPath = typeWriter.getPath(this);
            this.npcPojo.setPathName(typeWriter.getName());
        }
    }
    
    public void tryStartConversation(final Player player) {
        final ConversationModel conversation = this.npcPojo.getConversation();
        if (conversation == null) {
            throw new IllegalStateException("can't find conversation");
        }
        conversation.startConversation(this, player);
    }
    
    public Location getLocation() {
        return (this.npcPath != null) ? this.npcPath.getLocation().bukkitLocation() : this.npcPojo.getLocation().bukkitLocation();
    }
    
    public static NPC find(final int id) {
        return NPC.NPC_MAP.get(id);
    }
    
    public static void unregister(final int id) {
        final NPC npc = find(id);
        if (npc == null) {
            throw new IllegalStateException("can't find npc with id " + id);
        }
        NPC.NPC_MAP.remove(id);
        npc.deleteViewers();
    }
    
    public static Collection<NPC> all() {
        return NPC.NPC_MAP.values();
    }
    
    static {
        NPC_MAP = new ConcurrentHashMap<Integer, NPC>();
    }
}
