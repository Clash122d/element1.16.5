// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import com.comphenix.protocol.events.ConnectionSide;
import java.util.Locale;
import com.google.common.collect.ComparisonChain;
import com.google.common.base.Preconditions;
import org.bukkit.Bukkit;
import java.util.Collections;
import com.comphenix.protocol.scheduler.UniversalRunnable;
import java.util.Collection;
import com.comphenix.protocol.injector.packet.PacketRegistry;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import org.apache.commons.lang.WordUtils;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.google.common.collect.Iterables;
import java.util.ArrayList;
import java.util.function.BiConsumer;
import java.util.List;
import com.comphenix.protocol.utility.MinecraftVersion;
import java.io.Serializable;

public class PacketType implements Serializable, Cloneable, Comparable<PacketType>
{
    private static final long serialVersionUID = 1L;
    public static final int UNKNOWN_PACKET = -1;
    private static PacketTypeLookup LOOKUP;
    private static final MinecraftVersion PROTOCOL_VERSION;
    private final Protocol protocol;
    private final Sender sender;
    private final int currentId;
    private final MinecraftVersion version;
    private final List<String> classNames;
    String[] names;
    private String name;
    private boolean deprecated;
    private boolean forceAsync;
    private boolean dynamic;
    private transient int hashCode;
    static BiConsumer<PacketType, String> onDynamicCreate;
    static BiConsumer<PacketType, Integer> onIdMismatch;
    
    private static PacketTypeLookup getLookup() {
        if (PacketType.LOOKUP == null) {
            PacketType.LOOKUP = new PacketTypeLookup().addPacketTypes(Handshake.Client.getInstance()).addPacketTypes(Handshake.Server.getInstance()).addPacketTypes(Play.Client.getInstance()).addPacketTypes(Play.Server.getInstance()).addPacketTypes(Status.Client.getInstance()).addPacketTypes(Status.Server.getInstance()).addPacketTypes(Login.Client.getInstance()).addPacketTypes(Login.Server.getInstance()).addPacketTypes(Configuration.Client.getInstance()).addPacketTypes(Configuration.Server.getInstance());
        }
        return PacketType.LOOKUP;
    }
    
    public static Iterable<PacketType> values() {
        final List<Iterable<? extends PacketType>> sources = new ArrayList<Iterable<? extends PacketType>>();
        sources.add(Handshake.Client.getInstance());
        sources.add(Handshake.Server.getInstance());
        sources.add(Play.Client.getInstance());
        sources.add(Play.Server.getInstance());
        sources.add(Status.Client.getInstance());
        sources.add(Status.Server.getInstance());
        sources.add(Login.Client.getInstance());
        sources.add(Login.Server.getInstance());
        return Iterables.concat((Iterable)sources);
    }
    
    @Deprecated
    public static PacketType findLegacy(final int packetId) {
        final PacketType type = getLookup().getFromLegacy(packetId);
        if (type != null) {
            return type;
        }
        throw new IllegalArgumentException("Cannot find legacy packet " + packetId);
    }
    
    @Deprecated
    public static PacketType findLegacy(final int packetId, final Sender preference) {
        if (preference == null) {
            return findLegacy(packetId);
        }
        final PacketType type = getLookup().getFromLegacy(packetId, preference);
        if (type != null) {
            return type;
        }
        throw new IllegalArgumentException("Cannot find legacy packet " + packetId);
    }
    
    @Deprecated
    public static boolean hasLegacy(final int packetId) {
        return getLookup().getFromLegacy(packetId) != null;
    }
    
    public static PacketType findCurrent(final Protocol protocol, final Sender sender, final int packetId) {
        final PacketType type = getLookup().getFromCurrent(protocol, sender, packetId);
        if (type != null) {
            return type;
        }
        throw new IllegalArgumentException("Cannot find packet " + packetId + "(Protocol: " + protocol + ", Sender: " + sender + ")");
    }
    
    public static PacketType findCurrent(final Protocol protocol, final Sender sender, String name) {
        name = formatClassName(protocol, sender, name);
        final PacketType type = getLookup().getFromCurrent(protocol, sender, name);
        if (type != null) {
            return type;
        }
        throw new IllegalArgumentException("Cannot find packet " + name + "(Protocol: " + protocol + ", Sender: " + sender + ")");
    }
    
    private static String formatSimpleClassName(final Protocol protocol, final Sender sender, final String name) {
        return "Packet" + protocol.getPacketName() + sender.getPacketName() + name;
    }
    
    private static String formatSimpleMojangClassName(final Protocol protocol, final Sender sender, final String name) {
        return sender.getMojangName() + name + "Packet";
    }
    
    private static String formatMojangClassName(final Protocol protocol, final Sender sender, final String name) {
        return "net.minecraft.network.protocol." + protocol.getMojangName() + "." + sender.getMojangName() + name + "Packet";
    }
    
    private static String formatClassName(final Protocol protocol, final Sender sender, final String name) {
        if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
            return "net.minecraft.network.protocol." + protocol.getMojangName() + ".Packet" + protocol.getPacketName() + sender.getPacketName() + name;
        }
        final String base = MinecraftReflection.getMinecraftPackage() + ".Packet";
        if (name.startsWith(base)) {
            return name;
        }
        if (name.contains("$")) {
            final String[] split = name.split("\\$");
            final String parent = split[0];
            final String child = split[1];
            return base + protocol.getPacketName() + sender.getPacketName() + WordUtils.capitalize(parent) + "$Packet" + protocol.getPacketName() + sender.getPacketName() + WordUtils.capitalize(child);
        }
        return base + protocol.getPacketName() + sender.getPacketName() + WordUtils.capitalize(name);
    }
    
    private static boolean isMcpPacketName(final String packetName) {
        return packetName.startsWith("C00") || packetName.startsWith("CPacket") || packetName.startsWith("SPacket");
    }
    
    private static String formatMcpClassName(final Protocol protocol, final Sender sender, final String name) {
        return "net.minecraft.network." + protocol.getMcpPacketName() + "." + sender.getMcpPacketName() + "." + name;
    }
    
    public static boolean hasCurrent(final Protocol protocol, final Sender sender, final int packetId) {
        return getLookup().getFromCurrent(protocol, sender, packetId) != null;
    }
    
    public static PacketType fromID(final Protocol protocol, final Sender sender, final int packetId, final Class<?> packetClass) {
        PacketType type = getLookup().getFromCurrent(protocol, sender, packetId);
        if (type == null) {
            type = new PacketType(protocol, sender, packetId, PacketType.PROTOCOL_VERSION, new String[] { packetClass.getName() });
            type.dynamic = true;
            scheduleRegister(type, "Dynamic-" + UUID.randomUUID().toString());
        }
        return type;
    }
    
    public static PacketType fromCurrent(final Protocol protocol, final Sender sender, final int packetId, final Class<?> packetClass) {
        final PacketTypeLookup.ClassLookup lookup = getLookup().getClassLookup();
        final Map<String, PacketType> map = lookup.getMap(protocol, sender);
        final String className = packetClass.getName();
        PacketType type = find(map, packetClass);
        if (type == null) {
            type = new PacketType(protocol, sender, packetId, PacketType.PROTOCOL_VERSION, new String[] { className });
            type.dynamic = true;
            scheduleRegister(type, "Dynamic-" + UUID.randomUUID().toString());
            PacketType.onDynamicCreate.accept(type, className);
        }
        else if (packetId != type.getCurrentId()) {
            PacketType.onIdMismatch.accept(type, packetId);
        }
        return type;
    }
    
    private static PacketType find(final Map<String, PacketType> map, final Class<?> packetClass) {
        final String className = packetClass.getName();
        final PacketType ret = map.get(className);
        if (ret != null) {
            return ret;
        }
        for (final PacketType check : map.values()) {
            final List<String> aliases = check.getClassNames();
            if (aliases.size() > 1) {
                for (final String alias : aliases) {
                    if (alias.equals(className) || alias.equals(packetClass.getSimpleName())) {
                        return check;
                    }
                }
            }
        }
        return null;
    }
    
    @Deprecated
    public static PacketType fromClass(final Class<?> packetClass) {
        final PacketType type = PacketRegistry.getPacketType(packetClass);
        if (type != null) {
            return type;
        }
        throw new IllegalArgumentException("Class " + packetClass + " is not a registered packet.");
    }
    
    public static Collection<PacketType> fromName(final String name) {
        return getLookup().getFromName(name);
    }
    
    @Deprecated
    public static boolean hasClass(final Class<?> packetClass) {
        return PacketRegistry.getPacketType(packetClass) != null;
    }
    
    public static void scheduleRegister(final PacketType type, final String name) {
        final UniversalRunnable runnable = new UniversalRunnable() {
            @Override
            public void run() {
                final PacketTypeEnum objEnum = PacketType.getObjectEnum(type);
                if (objEnum.registerMember(type, name)) {
                    getLookup().addPacketTypes(Collections.singletonList(type));
                }
            }
        };
        if (Bukkit.getServer() != null) {
            if (!Bukkit.isPrimaryThread()) {
                runnable.runTaskLater(ProtocolLibrary.getPlugin(), 0L);
                return;
            }
        }
        try {
            runnable.run();
        }
        catch (final Exception ex) {}
    }
    
    public static PacketTypeEnum getObjectEnum(final PacketType type) {
        switch (type.getProtocol().ordinal()) {
            case 0: {
                return type.isClient() ? Handshake.Client.getInstance() : Handshake.Server.getInstance();
            }
            case 1: {
                return type.isClient() ? Play.Client.getInstance() : Play.Server.getInstance();
            }
            case 2: {
                return type.isClient() ? Status.Client.getInstance() : Status.Server.getInstance();
            }
            case 3: {
                return type.isClient() ? Login.Client.getInstance() : Login.Server.getInstance();
            }
            default: {
                throw new IllegalStateException("Unexpected protocol: " + type.getProtocol());
            }
        }
    }
    
    public PacketType(final Protocol protocol, final Sender sender, final int currentId, final String... names) {
        this(protocol, sender, currentId, PacketType.PROTOCOL_VERSION, names);
    }
    
    public PacketType(final Protocol protocol, final Sender sender, final int currentId, final MinecraftVersion version, final String... names) {
        this.protocol = (Protocol)Preconditions.checkNotNull((Object)protocol, (Object)"protocol cannot be NULL");
        this.sender = (Sender)Preconditions.checkNotNull((Object)sender, (Object)"sender cannot be NULL");
        this.currentId = currentId;
        this.version = version;
        this.classNames = new ArrayList<String>();
        for (final String classname : names) {
            if (isMcpPacketName(classname)) {
                this.classNames.add(formatMcpClassName(protocol, sender, classname));
            }
            else {
                this.classNames.add(formatClassName(protocol, sender, classname));
                this.classNames.add(formatMojangClassName(protocol, sender, classname));
                this.classNames.add(formatSimpleClassName(protocol, sender, classname));
                this.classNames.add(formatSimpleMojangClassName(protocol, sender, classname));
                this.classNames.add(classname);
            }
        }
        this.names = names;
    }
    
    public boolean isSupported() {
        return PacketRegistry.isSupported(this);
    }
    
    public Protocol getProtocol() {
        return this.protocol;
    }
    
    public Sender getSender() {
        return this.sender;
    }
    
    public boolean isClient() {
        return this.sender == Sender.CLIENT;
    }
    
    public boolean isServer() {
        return this.sender == Sender.SERVER;
    }
    
    @Deprecated
    public int getCurrentId() {
        return this.currentId;
    }
    
    public List<String> getClassNames() {
        return this.classNames;
    }
    
    public Class<?> getPacketClass() {
        return PacketRegistry.tryGetPacketClass(this).orElse(null);
    }
    
    void setName(final String name) {
        this.name = name;
    }
    
    public String name() {
        return this.name;
    }
    
    void setDeprecated() {
        this.deprecated = true;
    }
    
    public boolean isDeprecated() {
        return this.deprecated;
    }
    
    void forceAsync() {
        this.forceAsync = true;
    }
    
    public boolean isAsyncForced() {
        return this.forceAsync;
    }
    
    public MinecraftVersion getCurrentVersion() {
        return this.version;
    }
    
    public boolean isDynamic() {
        return this.dynamic;
    }
    
    @Override
    public int hashCode() {
        int hash = this.hashCode;
        if (hash == 0) {
            hash = this.protocol.hashCode();
            hash = 31 * hash + this.sender.hashCode();
            hash = 31 * hash + Integer.hashCode(this.currentId);
            this.hashCode = hash;
        }
        return hash;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PacketType) {
            final PacketType other = (PacketType)obj;
            return this.protocol == other.protocol && this.sender == other.sender && this.currentId == other.currentId;
        }
        return false;
    }
    
    @Override
    public int compareTo(final PacketType other) {
        return ComparisonChain.start().compare((Comparable)this.protocol, (Comparable)other.getProtocol()).compare((Comparable)this.sender, (Comparable)other.getSender()).compare(this.currentId, other.getCurrentId()).result();
    }
    
    @Override
    public String toString() {
        final Class<?> clazz = this.getPacketClass();
        if (clazz == null) {
            return this.name() + "[" + this.protocol + ", " + this.sender + ", " + this.currentId + ", classNames: " + this.classNames + " (unregistered)]";
        }
        return this.name() + "[class=" + clazz.getSimpleName() + ", id=" + this.currentId + "]";
    }
    
    public PacketType clone() {
        try {
            return (PacketType)super.clone();
        }
        catch (final CloneNotSupportedException ex) {
            throw new Error("This shouldn't happen", ex);
        }
    }
    
    static {
        PROTOCOL_VERSION = MinecraftVersion.LATEST;
        PacketType.onDynamicCreate = ((type, className) -> {});
        PacketType.onIdMismatch = ((type, newId) -> {});
    }
    
    public static class Handshake
    {
        static final Protocol PROTOCOL;
        
        public static Protocol getProtocol() {
            return Handshake.PROTOCOL;
        }
        
        static {
            PROTOCOL = Protocol.HANDSHAKING;
        }
        
        public static class Client extends PacketTypeEnum
        {
            private static final Sender SENDER;
            @ForceAsync
            public static final PacketType SET_PROTOCOL;
            private static final Client INSTANCE;
            
            private Client() {
            }
            
            public static Client getInstance() {
                return Client.INSTANCE;
            }
            
            public static Sender getSender() {
                return Client.SENDER;
            }
            
            static {
                SENDER = Sender.CLIENT;
                SET_PROTOCOL = new PacketType(Handshake.PROTOCOL, Client.SENDER, 0, new String[] { "ClientIntentionPacket", "SetProtocol", "C00Handshake" });
                INSTANCE = new Client();
            }
        }
        
        public static class Server extends PacketTypeEnum
        {
            private static final Sender SENDER;
            private static final Server INSTANCE;
            
            private Server() {
            }
            
            public static Server getInstance() {
                return Server.INSTANCE;
            }
            
            public static Sender getSender() {
                return Server.SENDER;
            }
            
            static {
                SENDER = Sender.CLIENT;
                INSTANCE = new Server();
            }
        }
    }
    
    public static class Play
    {
        static final Protocol PROTOCOL;
        
        public static Protocol getProtocol() {
            return Play.PROTOCOL;
        }
        
        static {
            PROTOCOL = Protocol.PLAY;
        }
        
        public static class Server extends PacketTypeEnum
        {
            private static final Sender SENDER;
            public static final PacketType BUNDLE;
            public static final PacketType SPAWN_ENTITY;
            public static final PacketType SPAWN_ENTITY_EXPERIENCE_ORB;
            public static final PacketType ANIMATION;
            public static final PacketType STATISTIC;
            public static final PacketType BLOCK_CHANGED_ACK;
            public static final PacketType BLOCK_BREAK_ANIMATION;
            public static final PacketType TILE_ENTITY_DATA;
            public static final PacketType BLOCK_ACTION;
            public static final PacketType BLOCK_CHANGE;
            public static final PacketType BOSS;
            public static final PacketType SERVER_DIFFICULTY;
            public static final PacketType CHUNK_BATCH_FINISHED;
            public static final PacketType CHUNK_BATCH_START;
            public static final PacketType CHUNKS_BIOMES;
            public static final PacketType CLEAR_TITLES;
            public static final PacketType TAB_COMPLETE;
            public static final PacketType COMMANDS;
            public static final PacketType CLOSE_WINDOW;
            public static final PacketType WINDOW_ITEMS;
            public static final PacketType WINDOW_DATA;
            public static final PacketType SET_SLOT;
            public static final PacketType COOKIE_REQUEST;
            public static final PacketType SET_COOLDOWN;
            public static final PacketType CUSTOM_CHAT_COMPLETIONS;
            public static final PacketType CUSTOM_PAYLOAD;
            public static final PacketType DAMAGE_EVENT;
            public static final PacketType DEBUG_SAMPLE;
            public static final PacketType DELETE_CHAT_MESSAGE;
            public static final PacketType KICK_DISCONNECT;
            public static final PacketType DISGUISED_CHAT;
            public static final PacketType ENTITY_STATUS;
            public static final PacketType EXPLOSION;
            public static final PacketType UNLOAD_CHUNK;
            public static final PacketType GAME_STATE_CHANGE;
            public static final PacketType OPEN_WINDOW_HORSE;
            public static final PacketType HURT_ANIMATION;
            public static final PacketType INITIALIZE_BORDER;
            public static final PacketType KEEP_ALIVE;
            public static final PacketType MAP_CHUNK;
            public static final PacketType WORLD_EVENT;
            public static final PacketType WORLD_PARTICLES;
            public static final PacketType LIGHT_UPDATE;
            public static final PacketType LOGIN;
            public static final PacketType MAP;
            public static final PacketType OPEN_WINDOW_MERCHANT;
            public static final PacketType REL_ENTITY_MOVE;
            public static final PacketType REL_ENTITY_MOVE_LOOK;
            public static final PacketType ENTITY_LOOK;
            public static final PacketType VEHICLE_MOVE;
            public static final PacketType OPEN_BOOK;
            public static final PacketType OPEN_WINDOW;
            public static final PacketType OPEN_SIGN_EDITOR;
            public static final PacketType PING;
            public static final PacketType PONG_RESPONSE;
            public static final PacketType AUTO_RECIPE;
            public static final PacketType ABILITIES;
            public static final PacketType CHAT;
            public static final PacketType PLAYER_COMBAT_END;
            public static final PacketType PLAYER_COMBAT_ENTER;
            public static final PacketType PLAYER_COMBAT_KILL;
            public static final PacketType PLAYER_INFO_REMOVE;
            public static final PacketType PLAYER_INFO;
            public static final PacketType LOOK_AT;
            public static final PacketType POSITION;
            public static final PacketType RECIPES;
            public static final PacketType ENTITY_DESTROY;
            public static final PacketType REMOVE_ENTITY_EFFECT;
            public static final PacketType RESET_SCORE;
            public static final PacketType REMOVE_RESOURCE_PACK;
            public static final PacketType ADD_RESOURCE_PACK;
            public static final PacketType RESPAWN;
            public static final PacketType ENTITY_HEAD_ROTATION;
            public static final PacketType MULTI_BLOCK_CHANGE;
            public static final PacketType SELECT_ADVANCEMENT_TAB;
            public static final PacketType SERVER_DATA;
            public static final PacketType SET_ACTION_BAR_TEXT;
            public static final PacketType SET_BORDER_CENTER;
            public static final PacketType SET_BORDER_LERP_SIZE;
            public static final PacketType SET_BORDER_SIZE;
            public static final PacketType SET_BORDER_WARNING_DELAY;
            public static final PacketType SET_BORDER_WARNING_DISTANCE;
            public static final PacketType CAMERA;
            public static final PacketType HELD_ITEM_SLOT;
            public static final PacketType VIEW_CENTRE;
            public static final PacketType VIEW_DISTANCE;
            public static final PacketType SPAWN_POSITION;
            public static final PacketType SCOREBOARD_DISPLAY_OBJECTIVE;
            public static final PacketType ENTITY_METADATA;
            public static final PacketType ATTACH_ENTITY;
            public static final PacketType ENTITY_VELOCITY;
            public static final PacketType ENTITY_EQUIPMENT;
            public static final PacketType EXPERIENCE;
            public static final PacketType UPDATE_HEALTH;
            public static final PacketType SCOREBOARD_OBJECTIVE;
            public static final PacketType MOUNT;
            public static final PacketType SCOREBOARD_TEAM;
            public static final PacketType SCOREBOARD_SCORE;
            public static final PacketType UPDATE_SIMULATION_DISTANCE;
            public static final PacketType SET_SUBTITLE_TEXT;
            public static final PacketType UPDATE_TIME;
            public static final PacketType SET_TITLE_TEXT;
            public static final PacketType SET_TITLES_ANIMATION;
            public static final PacketType ENTITY_SOUND;
            public static final PacketType NAMED_SOUND_EFFECT;
            public static final PacketType START_CONFIGURATION;
            public static final PacketType STOP_SOUND;
            public static final PacketType STORE_COOKIE;
            public static final PacketType SYSTEM_CHAT;
            public static final PacketType PLAYER_LIST_HEADER_FOOTER;
            public static final PacketType NBT_QUERY;
            public static final PacketType COLLECT;
            public static final PacketType ENTITY_TELEPORT;
            public static final PacketType TICKING_STATE;
            public static final PacketType TICKING_STEP_STATE;
            public static final PacketType TRANSFER;
            public static final PacketType ADVANCEMENTS;
            public static final PacketType UPDATE_ATTRIBUTES;
            public static final PacketType ENTITY_EFFECT;
            public static final PacketType RECIPE_UPDATE;
            public static final PacketType TAGS;
            public static final PacketType PROJECTILE_POWER;
            public static final PacketType REPORT_DETAILS;
            public static final PacketType SERVER_LINKS;
            @Deprecated
            public static final PacketType MAP_CHUNK_BULK;
            @Deprecated
            public static final PacketType SET_COMPRESSION;
            @Deprecated
            public static final PacketType UPDATE_ENTITY_NBT;
            @Deprecated
            public static final PacketType CRAFT_PROGRESS_BAR;
            @Deprecated
            public static final PacketType ENTITY_MOVE_LOOK;
            @Deprecated
            public static final PacketType STATISTICS;
            @Deprecated
            public static final PacketType OPEN_SIGN_ENTITY;
            @Deprecated
            public static final PacketType UPDATE_SIGN;
            @Deprecated
            public static final PacketType BED;
            @Deprecated
            public static final PacketType USE_BED;
            @Deprecated
            public static final PacketType SPAWN_ENTITY_WEATHER;
            @Deprecated
            public static final PacketType TITLE;
            @Deprecated
            public static final PacketType WORLD_BORDER;
            @Deprecated
            public static final PacketType COMBAT_EVENT;
            @Deprecated
            public static final PacketType TRANSACTION;
            @Deprecated
            public static final PacketType ENTITY;
            @Deprecated
            public static final PacketType SPAWN_ENTITY_LIVING;
            @Deprecated
            public static final PacketType SPAWN_ENTITY_PAINTING;
            @Deprecated
            public static final PacketType ADD_VIBRATION_SIGNAL;
            @Deprecated
            public static final PacketType BLOCK_BREAK;
            @Deprecated
            public static final PacketType CHAT_PREVIEW;
            @Deprecated
            public static final PacketType PLAYER_CHAT_HEADER;
            @Deprecated
            public static final PacketType SET_DISPLAY_CHAT_PREVIEW;
            @Deprecated
            public static final PacketType CUSTOM_SOUND_EFFECT;
            @Deprecated
            public static final PacketType UPDATE_ENABLED_FEATURES;
            @Deprecated
            public static final PacketType NAMED_ENTITY_SPAWN;
            @Deprecated
            public static final PacketType RESOURCE_PACK_SEND;
            private static final Server INSTANCE;
            
            private Server() {
            }
            
            public static Sender getSender() {
                return Server.SENDER;
            }
            
            public static Server getInstance() {
                return Server.INSTANCE;
            }
            
            static {
                SENDER = Sender.SERVER;
                BUNDLE = new PacketType(Play.PROTOCOL, Server.SENDER, 0, new String[] { "BundleDelimiter", "Delimiter", "BundleDelimiterPacket" });
                SPAWN_ENTITY = new PacketType(Play.PROTOCOL, Server.SENDER, 1, new String[] { "AddEntity", "SpawnEntity", "SPacketSpawnObject" });
                SPAWN_ENTITY_EXPERIENCE_ORB = new PacketType(Play.PROTOCOL, Server.SENDER, 2, new String[] { "AddExperienceOrb", "SpawnEntityExperienceOrb", "SPacketSpawnExperienceOrb" });
                ANIMATION = new PacketType(Play.PROTOCOL, Server.SENDER, 3, new String[] { "Animate", "Animation", "SPacketAnimation" });
                STATISTIC = new PacketType(Play.PROTOCOL, Server.SENDER, 4, new String[] { "AwardStats", "Statistic", "SPacketStatistics" });
                BLOCK_CHANGED_ACK = new PacketType(Play.PROTOCOL, Server.SENDER, 5, new String[] { "BlockChangedAck" });
                BLOCK_BREAK_ANIMATION = new PacketType(Play.PROTOCOL, Server.SENDER, 6, new String[] { "BlockDestruction", "BlockBreakAnimation", "SPacketBlockBreakAnim" });
                TILE_ENTITY_DATA = new PacketType(Play.PROTOCOL, Server.SENDER, 7, new String[] { "BlockEntityData", "TileEntityData", "SPacketUpdateTileEntity" });
                BLOCK_ACTION = new PacketType(Play.PROTOCOL, Server.SENDER, 8, new String[] { "BlockEvent", "BlockAction", "SPacketBlockAction" });
                BLOCK_CHANGE = new PacketType(Play.PROTOCOL, Server.SENDER, 9, new String[] { "BlockUpdate", "BlockChange", "SPacketBlockChange" });
                BOSS = new PacketType(Play.PROTOCOL, Server.SENDER, 10, new String[] { "BossEvent", "Boss", "SPacketUpdateBossInfo" });
                SERVER_DIFFICULTY = new PacketType(Play.PROTOCOL, Server.SENDER, 11, new String[] { "ChangeDifficulty", "ServerDifficulty", "SPacketServerDifficulty" });
                CHUNK_BATCH_FINISHED = new PacketType(Play.PROTOCOL, Server.SENDER, 12, new String[] { "ChunkBatchFinished" });
                CHUNK_BATCH_START = new PacketType(Play.PROTOCOL, Server.SENDER, 13, new String[] { "ChunkBatchStart" });
                CHUNKS_BIOMES = new PacketType(Play.PROTOCOL, Server.SENDER, 14, new String[] { "ChunksBiomes", "ClientboundChunksBiomesPacket" });
                CLEAR_TITLES = new PacketType(Play.PROTOCOL, Server.SENDER, 15, new String[] { "ClearTitles" });
                TAB_COMPLETE = new PacketType(Play.PROTOCOL, Server.SENDER, 16, new String[] { "CommandSuggestions", "TabComplete", "SPacketTabComplete" });
                COMMANDS = new PacketType(Play.PROTOCOL, Server.SENDER, 17, new String[] { "Commands" });
                CLOSE_WINDOW = new PacketType(Play.PROTOCOL, Server.SENDER, 18, new String[] { "ContainerClose", "CloseWindow", "SPacketCloseWindow" });
                WINDOW_ITEMS = new PacketType(Play.PROTOCOL, Server.SENDER, 19, new String[] { "ContainerSetContent", "WindowItems", "SPacketWindowItems" });
                WINDOW_DATA = new PacketType(Play.PROTOCOL, Server.SENDER, 20, new String[] { "ContainerSetData", "WindowData", "SPacketWindowProperty" });
                SET_SLOT = new PacketType(Play.PROTOCOL, Server.SENDER, 21, new String[] { "ContainerSetSlot", "SetSlot", "SPacketSetSlot" });
                COOKIE_REQUEST = new PacketType(Play.PROTOCOL, Server.SENDER, 22, new String[] { "CookieRequest" });
                SET_COOLDOWN = new PacketType(Play.PROTOCOL, Server.SENDER, 23, new String[] { "Cooldown", "SetCooldown", "SPacketCooldown" });
                CUSTOM_CHAT_COMPLETIONS = new PacketType(Play.PROTOCOL, Server.SENDER, 24, new String[] { "CustomChatCompletions" });
                CUSTOM_PAYLOAD = new PacketType(Play.PROTOCOL, Server.SENDER, 25, new String[] { "CustomPayload", "SPacketCustomPayload" });
                DAMAGE_EVENT = new PacketType(Play.PROTOCOL, Server.SENDER, 26, new String[] { "DamageEvent", "ClientboundDamageEventPacket" });
                DEBUG_SAMPLE = new PacketType(Play.PROTOCOL, Server.SENDER, 27, new String[] { "DebugSample" });
                DELETE_CHAT_MESSAGE = new PacketType(Play.PROTOCOL, Server.SENDER, 28, new String[] { "DeleteChat" });
                KICK_DISCONNECT = new PacketType(Play.PROTOCOL, Server.SENDER, 29, new String[] { "Disconnect", "KickDisconnect", "SPacketDisconnect" });
                DISGUISED_CHAT = new PacketType(Play.PROTOCOL, Server.SENDER, 30, new String[] { "DisguisedChat" });
                ENTITY_STATUS = new PacketType(Play.PROTOCOL, Server.SENDER, 31, new String[] { "EntityEvent", "EntityStatus", "SPacketEntityStatus" });
                EXPLOSION = new PacketType(Play.PROTOCOL, Server.SENDER, 32, new String[] { "Explode", "Explosion", "SPacketExplosion" });
                UNLOAD_CHUNK = new PacketType(Play.PROTOCOL, Server.SENDER, 33, new String[] { "ForgetLevelChunk", "UnloadChunk", "SPacketUnloadChunk" });
                GAME_STATE_CHANGE = new PacketType(Play.PROTOCOL, Server.SENDER, 34, new String[] { "GameEvent", "GameStateChange", "SPacketChangeGameState" });
                OPEN_WINDOW_HORSE = new PacketType(Play.PROTOCOL, Server.SENDER, 35, new String[] { "HorseScreenOpen", "OpenWindowHorse" });
                HURT_ANIMATION = new PacketType(Play.PROTOCOL, Server.SENDER, 36, new String[] { "HurtAnimation", "ClientboundHurtAnimationPacket" });
                INITIALIZE_BORDER = new PacketType(Play.PROTOCOL, Server.SENDER, 37, new String[] { "InitializeBorder" });
                KEEP_ALIVE = new PacketType(Play.PROTOCOL, Server.SENDER, 38, new String[] { "KeepAlive", "SPacketKeepAlive" });
                MAP_CHUNK = new PacketType(Play.PROTOCOL, Server.SENDER, 39, new String[] { "LevelChunkWithLight", "MapChunk", "SPacketChunkData" });
                WORLD_EVENT = new PacketType(Play.PROTOCOL, Server.SENDER, 40, new String[] { "LevelEvent", "WorldEvent", "SPacketEffect" });
                WORLD_PARTICLES = new PacketType(Play.PROTOCOL, Server.SENDER, 41, new String[] { "LevelParticles", "WorldParticles", "SPacketParticles" });
                LIGHT_UPDATE = new PacketType(Play.PROTOCOL, Server.SENDER, 42, new String[] { "LightUpdate" });
                LOGIN = new PacketType(Play.PROTOCOL, Server.SENDER, 43, new String[] { "Login", "SPacketJoinGame" });
                MAP = new PacketType(Play.PROTOCOL, Server.SENDER, 44, new String[] { "MapItemData", "Map", "SPacketMaps" });
                OPEN_WINDOW_MERCHANT = new PacketType(Play.PROTOCOL, Server.SENDER, 45, new String[] { "MerchantOffers", "OpenWindowMerchant" });
                REL_ENTITY_MOVE = new PacketType(Play.PROTOCOL, Server.SENDER, 46, new String[] { "net.minecraft.network.protocol.game.ClientboundMoveEntityPacket$Pos", "Entity$RelEntityMove", "Entity$PacketPlayOutRelEntityMove" });
                REL_ENTITY_MOVE_LOOK = new PacketType(Play.PROTOCOL, Server.SENDER, 47, new String[] { "net.minecraft.network.protocol.game.ClientboundMoveEntityPacket$PosRot", "Entity$RelEntityMoveLook", "Entity$PacketPlayOutRelEntityMoveLook" });
                ENTITY_LOOK = new PacketType(Play.PROTOCOL, Server.SENDER, 48, new String[] { "net.minecraft.network.protocol.game.ClientboundMoveEntityPacket$Rot", "Entity$EntityLook", "Entity$PacketPlayOutEntityLook" });
                VEHICLE_MOVE = new PacketType(Play.PROTOCOL, Server.SENDER, 49, new String[] { "MoveVehicle", "VehicleMove", "SPacketMoveVehicle" });
                OPEN_BOOK = new PacketType(Play.PROTOCOL, Server.SENDER, 50, new String[] { "OpenBook" });
                OPEN_WINDOW = new PacketType(Play.PROTOCOL, Server.SENDER, 51, new String[] { "OpenScreen", "OpenWindow", "SPacketOpenWindow" });
                OPEN_SIGN_EDITOR = new PacketType(Play.PROTOCOL, Server.SENDER, 52, new String[] { "OpenSignEditor", "SPacketSignEditorOpen" });
                PING = new PacketType(Play.PROTOCOL, Server.SENDER, 53, new String[] { "Ping" });
                PONG_RESPONSE = new PacketType(Play.PROTOCOL, Server.SENDER, 54, new String[] { "PongResponse" });
                AUTO_RECIPE = new PacketType(Play.PROTOCOL, Server.SENDER, 55, new String[] { "PlaceGhostRecipe", "AutoRecipe", "SPacketPlaceGhostRecipe" });
                ABILITIES = new PacketType(Play.PROTOCOL, Server.SENDER, 56, new String[] { "PlayerAbilities", "Abilities", "SPacketPlayerAbilities" });
                CHAT = new PacketType(Play.PROTOCOL, Server.SENDER, 57, new String[] { "PlayerChat", "Chat", "SPacketChat" });
                PLAYER_COMBAT_END = new PacketType(Play.PROTOCOL, Server.SENDER, 58, new String[] { "PlayerCombatEnd" });
                PLAYER_COMBAT_ENTER = new PacketType(Play.PROTOCOL, Server.SENDER, 59, new String[] { "PlayerCombatEnter" });
                PLAYER_COMBAT_KILL = new PacketType(Play.PROTOCOL, Server.SENDER, 60, new String[] { "PlayerCombatKill" });
                PLAYER_INFO_REMOVE = new PacketType(Play.PROTOCOL, Server.SENDER, 61, new String[] { "PlayerInfoRemove" });
                PLAYER_INFO = new PacketType(Play.PROTOCOL, Server.SENDER, 62, new String[] { "PlayerInfoUpdate", "PlayerInfo" });
                LOOK_AT = new PacketType(Play.PROTOCOL, Server.SENDER, 63, new String[] { "PlayerLookAt", "LookAt", "SPacketPlayerPosLook" });
                POSITION = new PacketType(Play.PROTOCOL, Server.SENDER, 64, new String[] { "PlayerPosition", "Position" });
                RECIPES = new PacketType(Play.PROTOCOL, Server.SENDER, 65, new String[] { "Recipe", "Recipes", "SPacketRecipeBook" });
                ENTITY_DESTROY = new PacketType(Play.PROTOCOL, Server.SENDER, 66, new String[] { "RemoveEntities", "EntityDestroy", "SPacketDestroyEntities" });
                REMOVE_ENTITY_EFFECT = new PacketType(Play.PROTOCOL, Server.SENDER, 67, new String[] { "RemoveMobEffect", "RemoveEntityEffect", "SPacketRemoveEntityEffect" });
                RESET_SCORE = new PacketType(Play.PROTOCOL, Server.SENDER, 68, new String[] { "ResetScore", "ResetScorePacket" });
                REMOVE_RESOURCE_PACK = new PacketType(Play.PROTOCOL, Server.SENDER, 69, new String[] { "ResourcePackPop", "ResourcePackPopPacket" });
                ADD_RESOURCE_PACK = new PacketType(Play.PROTOCOL, Server.SENDER, 70, new String[] { "ResourcePackPush", "ResourcePackPushPacket" });
                RESPAWN = new PacketType(Play.PROTOCOL, Server.SENDER, 71, new String[] { "Respawn", "SPacketRespawn" });
                ENTITY_HEAD_ROTATION = new PacketType(Play.PROTOCOL, Server.SENDER, 72, new String[] { "RotateHead", "EntityHeadRotation", "SPacketEntityHeadLook" });
                MULTI_BLOCK_CHANGE = new PacketType(Play.PROTOCOL, Server.SENDER, 73, new String[] { "SectionBlocksUpdate", "MultiBlockChange", "SPacketMultiBlockChange" });
                SELECT_ADVANCEMENT_TAB = new PacketType(Play.PROTOCOL, Server.SENDER, 74, new String[] { "SelectAdvancementsTab", "SelectAdvancementTab", "SPacketSelectAdvancementsTab" });
                SERVER_DATA = new PacketType(Play.PROTOCOL, Server.SENDER, 75, new String[] { "ServerData" });
                SET_ACTION_BAR_TEXT = new PacketType(Play.PROTOCOL, Server.SENDER, 76, new String[] { "SetActionBarText" });
                SET_BORDER_CENTER = new PacketType(Play.PROTOCOL, Server.SENDER, 77, new String[] { "SetBorderCenter" });
                SET_BORDER_LERP_SIZE = new PacketType(Play.PROTOCOL, Server.SENDER, 78, new String[] { "SetBorderLerpSize" });
                SET_BORDER_SIZE = new PacketType(Play.PROTOCOL, Server.SENDER, 79, new String[] { "SetBorderSize" });
                SET_BORDER_WARNING_DELAY = new PacketType(Play.PROTOCOL, Server.SENDER, 80, new String[] { "SetBorderWarningDelay" });
                SET_BORDER_WARNING_DISTANCE = new PacketType(Play.PROTOCOL, Server.SENDER, 81, new String[] { "SetBorderWarningDistance" });
                CAMERA = new PacketType(Play.PROTOCOL, Server.SENDER, 82, new String[] { "SetCamera", "Camera", "SPacketCamera" });
                HELD_ITEM_SLOT = new PacketType(Play.PROTOCOL, Server.SENDER, 83, new String[] { "SetCarriedItem", "HeldItemSlot", "SPacketHeldItemChange" });
                VIEW_CENTRE = new PacketType(Play.PROTOCOL, Server.SENDER, 84, new String[] { "SetChunkCacheCenter", "ViewCentre" });
                VIEW_DISTANCE = new PacketType(Play.PROTOCOL, Server.SENDER, 85, new String[] { "SetChunkCacheRadius", "ViewDistance" });
                SPAWN_POSITION = new PacketType(Play.PROTOCOL, Server.SENDER, 86, new String[] { "SetDefaultSpawnPosition", "SpawnPosition", "SPacketSpawnPosition" });
                SCOREBOARD_DISPLAY_OBJECTIVE = new PacketType(Play.PROTOCOL, Server.SENDER, 87, new String[] { "SetDisplayObjective", "ScoreboardDisplayObjective", "SPacketDisplayObjective" });
                ENTITY_METADATA = new PacketType(Play.PROTOCOL, Server.SENDER, 88, new String[] { "SetEntityData", "EntityMetadata", "SPacketEntityMetadata" });
                ATTACH_ENTITY = new PacketType(Play.PROTOCOL, Server.SENDER, 89, new String[] { "SetEntityLink", "AttachEntity", "SPacketEntityAttach" });
                ENTITY_VELOCITY = new PacketType(Play.PROTOCOL, Server.SENDER, 90, new String[] { "SetEntityMotion", "EntityVelocity", "SPacketEntityVelocity" });
                ENTITY_EQUIPMENT = new PacketType(Play.PROTOCOL, Server.SENDER, 91, new String[] { "SetEquipment", "EntityEquipment", "SPacketEntityEquipment" });
                EXPERIENCE = new PacketType(Play.PROTOCOL, Server.SENDER, 92, new String[] { "SetExperience", "Experience", "SPacketSetExperience" });
                UPDATE_HEALTH = new PacketType(Play.PROTOCOL, Server.SENDER, 93, new String[] { "SetHealth", "UpdateHealth", "SPacketUpdateHealth" });
                SCOREBOARD_OBJECTIVE = new PacketType(Play.PROTOCOL, Server.SENDER, 94, new String[] { "SetObjective", "ScoreboardObjective", "SPacketScoreboardObjective" });
                MOUNT = new PacketType(Play.PROTOCOL, Server.SENDER, 95, new String[] { "SetPassengers", "Mount", "SPacketSetPassengers" });
                SCOREBOARD_TEAM = new PacketType(Play.PROTOCOL, Server.SENDER, 96, new String[] { "SetPlayerTeam", "ScoreboardTeam", "SPacketTeams" });
                SCOREBOARD_SCORE = new PacketType(Play.PROTOCOL, Server.SENDER, 97, new String[] { "SetScore", "ScoreboardScore", "SPacketUpdateScore" });
                UPDATE_SIMULATION_DISTANCE = new PacketType(Play.PROTOCOL, Server.SENDER, 98, new String[] { "SetSimulationDistance" });
                SET_SUBTITLE_TEXT = new PacketType(Play.PROTOCOL, Server.SENDER, 99, new String[] { "SetSubtitleText" });
                UPDATE_TIME = new PacketType(Play.PROTOCOL, Server.SENDER, 100, new String[] { "SetTime", "UpdateTime", "SPacketTimeUpdate" });
                SET_TITLE_TEXT = new PacketType(Play.PROTOCOL, Server.SENDER, 101, new String[] { "SetTitleText" });
                SET_TITLES_ANIMATION = new PacketType(Play.PROTOCOL, Server.SENDER, 102, new String[] { "SetTitlesAnimation" });
                ENTITY_SOUND = new PacketType(Play.PROTOCOL, Server.SENDER, 103, new String[] { "SoundEntity", "EntitySound", "SPacketSoundEffect" });
                NAMED_SOUND_EFFECT = new PacketType(Play.PROTOCOL, Server.SENDER, 104, new String[] { "Sound", "NamedSoundEffect" });
                START_CONFIGURATION = new PacketType(Play.PROTOCOL, Server.SENDER, 105, new String[] { "StartConfiguration" });
                STOP_SOUND = new PacketType(Play.PROTOCOL, Server.SENDER, 106, new String[] { "StopSound" });
                STORE_COOKIE = new PacketType(Play.PROTOCOL, Server.SENDER, 107, new String[] { "StoreCookie" });
                SYSTEM_CHAT = new PacketType(Play.PROTOCOL, Server.SENDER, 108, new String[] { "SystemChat" });
                PLAYER_LIST_HEADER_FOOTER = new PacketType(Play.PROTOCOL, Server.SENDER, 109, new String[] { "TabList", "PlayerListHeaderFooter", "SPacketPlayerListHeaderFooter" });
                NBT_QUERY = new PacketType(Play.PROTOCOL, Server.SENDER, 110, new String[] { "TagQuery", "NBTQuery" });
                COLLECT = new PacketType(Play.PROTOCOL, Server.SENDER, 111, new String[] { "TakeItemEntity", "Collect", "SPacketCollectItem" });
                ENTITY_TELEPORT = new PacketType(Play.PROTOCOL, Server.SENDER, 112, new String[] { "TeleportEntity", "EntityTeleport", "SPacketEntityTeleport" });
                TICKING_STATE = new PacketType(Play.PROTOCOL, Server.SENDER, 113, new String[] { "TickingState", "TickingStatePacket" });
                TICKING_STEP_STATE = new PacketType(Play.PROTOCOL, Server.SENDER, 114, new String[] { "TickingStep", "TickingStepPacket" });
                TRANSFER = new PacketType(Play.PROTOCOL, Server.SENDER, 115, new String[] { "Transfer" });
                ADVANCEMENTS = new PacketType(Play.PROTOCOL, Server.SENDER, 116, new String[] { "UpdateAdvancements", "Advancements", "SPacketAdvancementInfo" });
                UPDATE_ATTRIBUTES = new PacketType(Play.PROTOCOL, Server.SENDER, 117, new String[] { "UpdateAttributes", "SPacketEntityProperties" });
                ENTITY_EFFECT = new PacketType(Play.PROTOCOL, Server.SENDER, 118, new String[] { "UpdateMobEffect", "EntityEffect", "SPacketEntityEffect" });
                RECIPE_UPDATE = new PacketType(Play.PROTOCOL, Server.SENDER, 119, new String[] { "UpdateRecipes", "RecipeUpdate" });
                TAGS = new PacketType(Play.PROTOCOL, Server.SENDER, 120, new String[] { "UpdateTags", "Tags" });
                PROJECTILE_POWER = new PacketType(Play.PROTOCOL, Server.SENDER, 121, new String[] { "ProjectilePower" });
                REPORT_DETAILS = new PacketType(Play.PROTOCOL, Server.SENDER, 122, new String[] { "CustomReportDetails" });
                SERVER_LINKS = new PacketType(Play.PROTOCOL, Server.SENDER, 123, new String[] { "ServerLinks" });
                MAP_CHUNK_BULK = new PacketType(Play.PROTOCOL, Server.SENDER, 255, new String[] { "MapChunkBulk" });
                SET_COMPRESSION = new PacketType(Play.PROTOCOL, Server.SENDER, 254, new String[] { "SetCompression" });
                UPDATE_ENTITY_NBT = new PacketType(Play.PROTOCOL, Server.SENDER, 253, new String[] { "UpdateEntityNBT" });
                CRAFT_PROGRESS_BAR = Server.WINDOW_DATA.clone();
                ENTITY_MOVE_LOOK = Server.REL_ENTITY_MOVE_LOOK.clone();
                STATISTICS = Server.STATISTIC.clone();
                OPEN_SIGN_ENTITY = Server.OPEN_SIGN_EDITOR.clone();
                UPDATE_SIGN = (MinecraftReflection.signUpdateExists() ? new PacketType(Play.PROTOCOL, Server.SENDER, 252, new String[] { "UpdateSign" }) : Server.TILE_ENTITY_DATA.clone());
                BED = new PacketType(Play.PROTOCOL, Server.SENDER, 251, new String[] { "Bed", "SPacketUseBed" });
                USE_BED = Server.BED.clone();
                SPAWN_ENTITY_WEATHER = new PacketType(Play.PROTOCOL, Server.SENDER, 250, new String[] { "SpawnEntityWeather", "SPacketSpawnGlobalEntity" });
                TITLE = new PacketType(Play.PROTOCOL, Server.SENDER, 249, new String[] { "Title" });
                WORLD_BORDER = new PacketType(Play.PROTOCOL, Server.SENDER, 248, new String[] { "WorldBorder" });
                COMBAT_EVENT = new PacketType(Play.PROTOCOL, Server.SENDER, 247, new String[] { "CombatEvent" });
                TRANSACTION = new PacketType(Play.PROTOCOL, Server.SENDER, 246, new String[] { "Transaction", "SPacketConfirmTransaction" });
                ENTITY = new PacketType(Play.PROTOCOL, Server.SENDER, 245, new String[] { "Entity", "SPacketEntity" });
                SPAWN_ENTITY_LIVING = new PacketType(Play.PROTOCOL, Server.SENDER, 244, new String[] { "SpawnEntityLiving", "SPacketSpawnMob" });
                SPAWN_ENTITY_PAINTING = new PacketType(Play.PROTOCOL, Server.SENDER, 243, new String[] { "SpawnEntityPainting", "SPacketSpawnPainting" });
                ADD_VIBRATION_SIGNAL = new PacketType(Play.PROTOCOL, Server.SENDER, 242, new String[] { "AddVibrationSignal" });
                BLOCK_BREAK = new PacketType(Play.PROTOCOL, Server.SENDER, 241, new String[] { "BlockBreak" });
                CHAT_PREVIEW = new PacketType(Play.PROTOCOL, Server.SENDER, 240, new String[] { "ChatPreview" });
                PLAYER_CHAT_HEADER = new PacketType(Play.PROTOCOL, Server.SENDER, 239, new String[] { "PlayerChatHeader" });
                SET_DISPLAY_CHAT_PREVIEW = new PacketType(Play.PROTOCOL, Server.SENDER, 238, new String[] { "SetDisplayChatPreview" });
                CUSTOM_SOUND_EFFECT = new PacketType(Play.PROTOCOL, Server.SENDER, 237, new String[] { "CustomSoundEffect", "SPacketCustomSound" });
                UPDATE_ENABLED_FEATURES = new PacketType(Play.PROTOCOL, Server.SENDER, 236, new String[] { "UpdateEnabledFeatures" });
                NAMED_ENTITY_SPAWN = new PacketType(Play.PROTOCOL, Server.SENDER, 235, new String[] { "NamedEntitySpawn", "SPacketSpawnPlayer" });
                RESOURCE_PACK_SEND = new PacketType(Play.PROTOCOL, Server.SENDER, 234, new String[] { "ResourcePackSend", "SPacketResourcePackSend" });
                INSTANCE = new Server();
            }
        }
        
        public static class Client extends PacketTypeEnum
        {
            private static final Sender SENDER;
            public static final PacketType TELEPORT_ACCEPT;
            public static final PacketType TILE_NBT_QUERY;
            public static final PacketType DIFFICULTY_CHANGE;
            public static final PacketType CHAT_ACK;
            public static final PacketType CHAT_COMMAND;
            public static final PacketType CHAT_COMMAND_SIGNED;
            public static final PacketType CHAT;
            public static final PacketType CHAT_SESSION_UPDATE;
            public static final PacketType CHUNK_BATCH_RECEIVED;
            public static final PacketType CLIENT_COMMAND;
            public static final PacketType SETTINGS;
            public static final PacketType TAB_COMPLETE;
            public static final PacketType CONFIGURATION_ACK;
            public static final PacketType ENCHANT_ITEM;
            public static final PacketType WINDOW_CLICK;
            public static final PacketType CLOSE_WINDOW;
            public static final PacketType CONTAINER_SLOT_STATE_CHANGED;
            public static final PacketType COOKIE_RESPONSE;
            public static final PacketType CUSTOM_PAYLOAD;
            public static final PacketType DEBUG_SAMPLE_SUBSCRIPTION;
            public static final PacketType B_EDIT;
            public static final PacketType ENTITY_NBT_QUERY;
            public static final PacketType USE_ENTITY;
            public static final PacketType JIGSAW_GENERATE;
            public static final PacketType KEEP_ALIVE;
            public static final PacketType DIFFICULTY_LOCK;
            public static final PacketType POSITION;
            public static final PacketType POSITION_LOOK;
            public static final PacketType LOOK;
            public static final PacketType GROUND;
            public static final PacketType VEHICLE_MOVE;
            public static final PacketType BOAT_MOVE;
            public static final PacketType PICK_ITEM;
            public static final PacketType PING_REQUEST;
            public static final PacketType AUTO_RECIPE;
            public static final PacketType ABILITIES;
            public static final PacketType BLOCK_DIG;
            public static final PacketType ENTITY_ACTION;
            public static final PacketType STEER_VEHICLE;
            public static final PacketType PONG;
            public static final PacketType RECIPE_SETTINGS;
            public static final PacketType RECIPE_DISPLAYED;
            public static final PacketType ITEM_NAME;
            public static final PacketType RESOURCE_PACK_STATUS;
            public static final PacketType ADVANCEMENTS;
            public static final PacketType TR_SEL;
            public static final PacketType BEACON;
            public static final PacketType HELD_ITEM_SLOT;
            public static final PacketType SET_COMMAND_BLOCK;
            public static final PacketType SET_COMMAND_MINECART;
            public static final PacketType SET_CREATIVE_SLOT;
            public static final PacketType SET_JIGSAW;
            public static final PacketType STRUCT;
            public static final PacketType UPDATE_SIGN;
            public static final PacketType ARM_ANIMATION;
            public static final PacketType SPECTATE;
            public static final PacketType USE_ITEM_ON;
            public static final PacketType USE_ITEM;
            @Deprecated
            public static final PacketType TRANSACTION;
            @Deprecated
            public static final PacketType FLYING;
            @Deprecated
            public static final PacketType CHAT_PREVIEW;
            @Deprecated
            public static final PacketType BLOCK_PLACE;
            private static final Client INSTANCE;
            
            private Client() {
            }
            
            public static Sender getSender() {
                return Client.SENDER;
            }
            
            public static Client getInstance() {
                return Client.INSTANCE;
            }
            
            static {
                SENDER = Sender.CLIENT;
                TELEPORT_ACCEPT = new PacketType(Play.PROTOCOL, Client.SENDER, 0, new String[] { "AcceptTeleportation", "TeleportAccept", "CPacketConfirmTeleport" });
                TILE_NBT_QUERY = new PacketType(Play.PROTOCOL, Client.SENDER, 1, new String[] { "BlockEntityTagQuery", "TileNBTQuery" });
                DIFFICULTY_CHANGE = new PacketType(Play.PROTOCOL, Client.SENDER, 2, new String[] { "ChangeDifficulty", "DifficultyChange" });
                CHAT_ACK = new PacketType(Play.PROTOCOL, Client.SENDER, 3, new String[] { "ChatAck" });
                CHAT_COMMAND = new PacketType(Play.PROTOCOL, Client.SENDER, 4, new String[] { "ChatCommand" });
                CHAT_COMMAND_SIGNED = new PacketType(Play.PROTOCOL, Client.SENDER, 5, new String[] { "ChatCommandSigned" });
                CHAT = new PacketType(Play.PROTOCOL, Client.SENDER, 6, new String[] { "Chat", "CPacketChatMessage" });
                CHAT_SESSION_UPDATE = new PacketType(Play.PROTOCOL, Client.SENDER, 7, new String[] { "ChatSessionUpdate" });
                CHUNK_BATCH_RECEIVED = new PacketType(Play.PROTOCOL, Client.SENDER, 8, new String[] { "ChunkBatchReceived" });
                CLIENT_COMMAND = new PacketType(Play.PROTOCOL, Client.SENDER, 9, new String[] { "ClientCommand", "CPacketClientStatus" });
                SETTINGS = new PacketType(Play.PROTOCOL, Client.SENDER, 10, new String[] { "ClientInformation", "Settings", "CPacketClientSettings" });
                TAB_COMPLETE = new PacketType(Play.PROTOCOL, Client.SENDER, 11, new String[] { "CommandSuggestion", "TabComplete", "CPacketTabComplete" });
                CONFIGURATION_ACK = new PacketType(Play.PROTOCOL, Client.SENDER, 12, new String[] { "ConfigurationAcknowledged" });
                ENCHANT_ITEM = new PacketType(Play.PROTOCOL, Client.SENDER, 13, new String[] { "ContainerButtonClick", "EnchantItem", "CPacketEnchantItem" });
                WINDOW_CLICK = new PacketType(Play.PROTOCOL, Client.SENDER, 14, new String[] { "ContainerClick", "WindowClick", "CPacketClickWindow" });
                CLOSE_WINDOW = new PacketType(Play.PROTOCOL, Client.SENDER, 15, new String[] { "ContainerClose", "CloseWindow", "CPacketCloseWindow" });
                CONTAINER_SLOT_STATE_CHANGED = new PacketType(Play.PROTOCOL, Client.SENDER, 16, new String[] { "ContainerSlotStateChanged", "ContainerSlotStateChangedPacket" });
                COOKIE_RESPONSE = new PacketType(Play.PROTOCOL, Client.SENDER, 17, new String[] { "CookieResponse" });
                CUSTOM_PAYLOAD = new PacketType(Play.PROTOCOL, Client.SENDER, 18, new String[] { "CustomPayload", "CPacketCustomPayload" });
                DEBUG_SAMPLE_SUBSCRIPTION = new PacketType(Play.PROTOCOL, Client.SENDER, 19, new String[] { "DebugSampleSubscription" });
                B_EDIT = new PacketType(Play.PROTOCOL, Client.SENDER, 20, new String[] { "EditBook", "BEdit" });
                ENTITY_NBT_QUERY = new PacketType(Play.PROTOCOL, Client.SENDER, 21, new String[] { "EntityTagQuery", "EntityNBTQuery" });
                USE_ENTITY = new PacketType(Play.PROTOCOL, Client.SENDER, 22, new String[] { "Interact", "UseEntity", "CPacketUseEntity" });
                JIGSAW_GENERATE = new PacketType(Play.PROTOCOL, Client.SENDER, 23, new String[] { "JigsawGenerate" });
                KEEP_ALIVE = new PacketType(Play.PROTOCOL, Client.SENDER, 24, new String[] { "KeepAlive", "CPacketKeepAlive" });
                DIFFICULTY_LOCK = new PacketType(Play.PROTOCOL, Client.SENDER, 25, new String[] { "LockDifficulty", "DifficultyLock" });
                POSITION = new PacketType(Play.PROTOCOL, Client.SENDER, 26, new String[] { "net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos", "Flying$Position", "Flying$PacketPlayInPosition", "CPacketPlayer$Position" });
                POSITION_LOOK = new PacketType(Play.PROTOCOL, Client.SENDER, 27, new String[] { "net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot", "Flying$PositionLook", "Flying$PacketPlayInPositionLook", "CPacketPlayer$PositionRotation" });
                LOOK = new PacketType(Play.PROTOCOL, Client.SENDER, 28, new String[] { "net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Rot", "Flying$Look", "Flying$PacketPlayInLook", "CPacketPlayer$Rotation" });
                GROUND = new PacketType(Play.PROTOCOL, Client.SENDER, 29, new String[] { "net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$StatusOnly", "Flying$d" });
                VEHICLE_MOVE = new PacketType(Play.PROTOCOL, Client.SENDER, 30, new String[] { "MoveVehicle", "VehicleMove", "CPacketVehicleMove" });
                BOAT_MOVE = new PacketType(Play.PROTOCOL, Client.SENDER, 31, new String[] { "PaddleBoat", "BoatMove", "CPacketSteerBoat" });
                PICK_ITEM = new PacketType(Play.PROTOCOL, Client.SENDER, 32, new String[] { "PickItem" });
                PING_REQUEST = new PacketType(Play.PROTOCOL, Client.SENDER, 33, new String[] { "PingRequest" });
                AUTO_RECIPE = new PacketType(Play.PROTOCOL, Client.SENDER, 34, new String[] { "PlaceRecipe", "AutoRecipe", "CPacketPlaceRecipe" });
                ABILITIES = new PacketType(Play.PROTOCOL, Client.SENDER, 35, new String[] { "PlayerAbilities", "Abilities", "CPacketPlayerAbilities" });
                BLOCK_DIG = new PacketType(Play.PROTOCOL, Client.SENDER, 36, new String[] { "PlayerAction", "BlockDig", "CPacketPlayerDigging" });
                ENTITY_ACTION = new PacketType(Play.PROTOCOL, Client.SENDER, 37, new String[] { "PlayerCommand", "EntityAction", "CPacketEntityAction" });
                STEER_VEHICLE = new PacketType(Play.PROTOCOL, Client.SENDER, 38, new String[] { "PlayerInput", "SteerVehicle", "CPacketInput" });
                PONG = new PacketType(Play.PROTOCOL, Client.SENDER, 39, new String[] { "Pong" });
                RECIPE_SETTINGS = new PacketType(Play.PROTOCOL, Client.SENDER, 40, new String[] { "RecipeBookChangeSettings", "RecipeSettings" });
                RECIPE_DISPLAYED = new PacketType(Play.PROTOCOL, Client.SENDER, 41, new String[] { "RecipeBookSeenRecipe", "RecipeDisplayed", "CPacketRecipeInfo" });
                ITEM_NAME = new PacketType(Play.PROTOCOL, Client.SENDER, 42, new String[] { "RenameItem", "ItemName" });
                RESOURCE_PACK_STATUS = new PacketType(Play.PROTOCOL, Client.SENDER, 43, new String[] { "ResourcePack", "ResourcePackStatus", "CPacketResourcePackStatus" });
                ADVANCEMENTS = new PacketType(Play.PROTOCOL, Client.SENDER, 44, new String[] { "SeenAdvancements", "Advancements", "CPacketSeenAdvancements" });
                TR_SEL = new PacketType(Play.PROTOCOL, Client.SENDER, 45, new String[] { "SelectTrade", "TrSel" });
                BEACON = new PacketType(Play.PROTOCOL, Client.SENDER, 46, new String[] { "SetBeacon", "Beacon" });
                HELD_ITEM_SLOT = new PacketType(Play.PROTOCOL, Client.SENDER, 47, new String[] { "SetCarriedItem", "HeldItemSlot", "CPacketHeldItemChange" });
                SET_COMMAND_BLOCK = new PacketType(Play.PROTOCOL, Client.SENDER, 48, new String[] { "SetCommandBlock" });
                SET_COMMAND_MINECART = new PacketType(Play.PROTOCOL, Client.SENDER, 49, new String[] { "SetCommandMinecart" });
                SET_CREATIVE_SLOT = new PacketType(Play.PROTOCOL, Client.SENDER, 50, new String[] { "SetCreativeModeSlot", "SetCreativeSlot", "CPacketCreativeInventoryAction" });
                SET_JIGSAW = new PacketType(Play.PROTOCOL, Client.SENDER, 51, new String[] { "SetJigsawBlock", "SetJigsaw" });
                STRUCT = new PacketType(Play.PROTOCOL, Client.SENDER, 52, new String[] { "SetStructureBlock", "Struct" });
                UPDATE_SIGN = new PacketType(Play.PROTOCOL, Client.SENDER, 53, new String[] { "SignUpdate", "UpdateSign", "CPacketUpdateSign" });
                ARM_ANIMATION = new PacketType(Play.PROTOCOL, Client.SENDER, 54, new String[] { "Swing", "ArmAnimation", "CPacketAnimation" });
                SPECTATE = new PacketType(Play.PROTOCOL, Client.SENDER, 55, new String[] { "TeleportToEntity", "Spectate", "CPacketSpectate" });
                USE_ITEM_ON = new PacketType(Play.PROTOCOL, Client.SENDER, 56, new String[] { "UseItemOn", "BlockPlace", "CPacketPlayerTryUseItemOnBlock" });
                USE_ITEM = new PacketType(Play.PROTOCOL, Client.SENDER, 57, new String[] { "UseItem", "CPacketPlayerTryUseItem" });
                TRANSACTION = new PacketType(Play.PROTOCOL, Client.SENDER, 255, new String[] { "Transaction", "CPacketConfirmTransaction" });
                FLYING = new PacketType(Play.PROTOCOL, Client.SENDER, 254, new String[] { "Flying", "CPacketPlayer" });
                CHAT_PREVIEW = new PacketType(Play.PROTOCOL, Client.SENDER, 253, new String[] { "ChatPreview" });
                BLOCK_PLACE = Client.USE_ITEM_ON.clone();
                INSTANCE = new Client();
            }
        }
    }
    
    public static class Status
    {
        static final Protocol PROTOCOL;
        
        public static Protocol getProtocol() {
            return Status.PROTOCOL;
        }
        
        static {
            PROTOCOL = Protocol.STATUS;
        }
        
        public static class Server extends PacketTypeEnum
        {
            private static final Sender SENDER;
            @ForceAsync
            public static final PacketType SERVER_INFO;
            @ForceAsync
            public static final PacketType PONG;
            @Deprecated
            @ForceAsync
            public static final PacketType OUT_SERVER_INFO;
            private static final Server INSTANCE;
            
            private Server() {
            }
            
            public static Sender getSender() {
                return Server.SENDER;
            }
            
            public static Server getInstance() {
                return Server.INSTANCE;
            }
            
            static {
                SENDER = Sender.SERVER;
                SERVER_INFO = new PacketType(Status.PROTOCOL, Server.SENDER, 0, new String[] { "StatusResponse", "ServerInfo", "SPacketServerInfo" });
                PONG = new PacketType(Status.PROTOCOL, Server.SENDER, 1, new String[] { "PongResponse", "Pong", "SPacketPong" });
                OUT_SERVER_INFO = Server.SERVER_INFO.clone();
                INSTANCE = new Server();
            }
        }
        
        public static class Client extends PacketTypeEnum
        {
            private static final Sender SENDER;
            public static final PacketType START;
            @ForceAsync
            public static final PacketType PING;
            private static final Client INSTANCE;
            
            private Client() {
            }
            
            public static Sender getSender() {
                return Client.SENDER;
            }
            
            public static Client getInstance() {
                return Client.INSTANCE;
            }
            
            static {
                SENDER = Sender.CLIENT;
                START = new PacketType(Status.PROTOCOL, Client.SENDER, 0, new String[] { "StatusRequest", "Start", "CPacketServerQuery" });
                PING = new PacketType(Status.PROTOCOL, Client.SENDER, 1, new String[] { "PingRequest", "Ping", "CPacketPing" });
                INSTANCE = new Client();
            }
        }
    }
    
    public static class Login
    {
        static final Protocol PROTOCOL;
        
        public static Protocol getProtocol() {
            return Login.PROTOCOL;
        }
        
        static {
            PROTOCOL = Protocol.LOGIN;
        }
        
        public static class Server extends PacketTypeEnum
        {
            private static final Sender SENDER;
            @ForceAsync
            public static final PacketType DISCONNECT;
            public static final PacketType ENCRYPTION_BEGIN;
            public static final PacketType SUCCESS;
            public static final PacketType SET_COMPRESSION;
            public static final PacketType CUSTOM_PAYLOAD;
            public static final PacketType COOKIE_REQUEST;
            private static final Server INSTANCE;
            
            private Server() {
            }
            
            public static Sender getSender() {
                return Server.SENDER;
            }
            
            public static Server getInstance() {
                return Server.INSTANCE;
            }
            
            static {
                SENDER = Sender.SERVER;
                DISCONNECT = new PacketType(Login.PROTOCOL, Server.SENDER, 0, new String[] { "LoginDisconnect", "Disconnect", "SPacketDisconnect" });
                ENCRYPTION_BEGIN = new PacketType(Login.PROTOCOL, Server.SENDER, 1, new String[] { "Hello", "EncryptionBegin", "SPacketEncryptionRequest" });
                SUCCESS = new PacketType(Login.PROTOCOL, Server.SENDER, 2, new String[] { "GameProfile", "Success", "SPacketLoginSuccess" });
                SET_COMPRESSION = new PacketType(Login.PROTOCOL, Server.SENDER, 3, new String[] { "LoginCompression", "SetCompression", "SPacketEnableCompression" });
                CUSTOM_PAYLOAD = new PacketType(Login.PROTOCOL, Server.SENDER, 4, new String[] { "CustomQuery", "CustomPayload", "SPacketCustomPayload" });
                COOKIE_REQUEST = new PacketType(Login.PROTOCOL, Server.SENDER, 5, new String[] { "CookieRequest" });
                INSTANCE = new Server();
            }
        }
        
        public static class Client extends PacketTypeEnum
        {
            private static final Sender SENDER;
            public static final PacketType START;
            public static final PacketType ENCRYPTION_BEGIN;
            public static final PacketType CUSTOM_PAYLOAD;
            public static final PacketType LOGIN_ACK;
            public static final PacketType COOKIE_RESPONSE;
            private static final Client INSTANCE;
            
            private Client() {
            }
            
            public static Sender getSender() {
                return Client.SENDER;
            }
            
            public static Client getInstance() {
                return Client.INSTANCE;
            }
            
            static {
                SENDER = Sender.CLIENT;
                START = new PacketType(Login.PROTOCOL, Client.SENDER, 0, new String[] { "Hello", "Start", "CPacketLoginStart" });
                ENCRYPTION_BEGIN = new PacketType(Login.PROTOCOL, Client.SENDER, 1, new String[] { "Key", "EncryptionBegin", "CPacketEncryptionResponse" });
                CUSTOM_PAYLOAD = new PacketType(Login.PROTOCOL, Client.SENDER, 2, new String[] { "CustomQueryAnswer", "CustomPayload", "CPacketCustomPayload" });
                LOGIN_ACK = new PacketType(Login.PROTOCOL, Client.SENDER, 3, new String[] { "LoginAcknowledged" });
                COOKIE_RESPONSE = new PacketType(Login.PROTOCOL, Client.SENDER, 4, new String[] { "CookieResponse" });
                INSTANCE = new Client();
            }
        }
    }
    
    public static class Configuration
    {
        static final Protocol PROTOCOL;
        
        static {
            PROTOCOL = Protocol.CONFIGURATION;
        }
        
        public static class Server extends PacketTypeEnum
        {
            private static final Sender SENDER;
            public static final PacketType COOKIE_REQUEST;
            public static final PacketType CUSTOM_PAYLOAD;
            public static final PacketType DISCONNECT;
            public static final PacketType FINISH_CONFIGURATION;
            public static final PacketType KEEP_ALIVE;
            public static final PacketType PING;
            public static final PacketType RESET_CHAT;
            public static final PacketType REGISTRY_DATA;
            public static final PacketType REMOVE_RESOURCE_PACK;
            public static final PacketType ADD_RESOURCE_PACK;
            public static final PacketType STORE_COOKIE;
            public static final PacketType TRANSFER;
            public static final PacketType UPDATE_ENABLED_FEATURES;
            public static final PacketType UPDATE_TAGS;
            public static final PacketType SELECT_KNOWN_PACKS;
            public static final PacketType REPORT_DETAILS;
            public static final PacketType SERVER_LINKS;
            @Deprecated
            public static final PacketType RESOURCE_PACK;
            private static final Server INSTANCE;
            
            private Server() {
            }
            
            public static Server getInstance() {
                return Server.INSTANCE;
            }
            
            static {
                SENDER = Sender.SERVER;
                COOKIE_REQUEST = new PacketType(Configuration.PROTOCOL, Server.SENDER, 0, new String[] { "CookieRequest" });
                CUSTOM_PAYLOAD = new PacketType(Configuration.PROTOCOL, Server.SENDER, 1, new String[] { "CustomPayload" });
                DISCONNECT = new PacketType(Configuration.PROTOCOL, Server.SENDER, 2, new String[] { "Disconnect" });
                FINISH_CONFIGURATION = new PacketType(Configuration.PROTOCOL, Server.SENDER, 3, new String[] { "FinishConfiguration" });
                KEEP_ALIVE = new PacketType(Configuration.PROTOCOL, Server.SENDER, 4, new String[] { "KeepAlive" });
                PING = new PacketType(Configuration.PROTOCOL, Server.SENDER, 5, new String[] { "Ping" });
                RESET_CHAT = new PacketType(Configuration.PROTOCOL, Server.SENDER, 6, new String[] { "ResetChat" });
                REGISTRY_DATA = new PacketType(Configuration.PROTOCOL, Server.SENDER, 7, new String[] { "RegistryData" });
                REMOVE_RESOURCE_PACK = new PacketType(Configuration.PROTOCOL, Server.SENDER, 8, new String[] { "ResourcePackPop" });
                ADD_RESOURCE_PACK = new PacketType(Configuration.PROTOCOL, Server.SENDER, 9, new String[] { "ResourcePackPush" });
                STORE_COOKIE = new PacketType(Configuration.PROTOCOL, Server.SENDER, 10, new String[] { "StoreCookie" });
                TRANSFER = new PacketType(Configuration.PROTOCOL, Server.SENDER, 11, new String[] { "Transfer" });
                UPDATE_ENABLED_FEATURES = new PacketType(Configuration.PROTOCOL, Server.SENDER, 12, new String[] { "UpdateEnabledFeatures" });
                UPDATE_TAGS = new PacketType(Configuration.PROTOCOL, Server.SENDER, 13, new String[] { "UpdateTags" });
                SELECT_KNOWN_PACKS = new PacketType(Configuration.PROTOCOL, Server.SENDER, 14, new String[] { "ClientboundSelectKnownPacks" });
                REPORT_DETAILS = new PacketType(Configuration.PROTOCOL, Server.SENDER, 15, new String[] { "CustomReportDetails" });
                SERVER_LINKS = new PacketType(Configuration.PROTOCOL, Server.SENDER, 16, new String[] { "ServerLinks" });
                RESOURCE_PACK = new PacketType(Configuration.PROTOCOL, Server.SENDER, 255, new String[] { "ResourcePack" });
                INSTANCE = new Server();
            }
        }
        
        public static class Client extends PacketTypeEnum
        {
            private static final Sender SENDER;
            public static final PacketType CLIENT_INFORMATION;
            public static final PacketType COOKIE_RESPONSE;
            public static final PacketType CUSTOM_PAYLOAD;
            public static final PacketType FINISH_CONFIGURATION;
            public static final PacketType KEEP_ALIVE;
            public static final PacketType PONG;
            public static final PacketType RESOURCE_PACK_ACK;
            public static final PacketType SELECT_KNOWN_PACKS;
            private static final Client INSTANCE;
            
            private Client() {
            }
            
            public static Client getInstance() {
                return Client.INSTANCE;
            }
            
            static {
                SENDER = Sender.CLIENT;
                CLIENT_INFORMATION = new PacketType(Configuration.PROTOCOL, Client.SENDER, 0, new String[] { "ClientInformation" });
                COOKIE_RESPONSE = new PacketType(Configuration.PROTOCOL, Client.SENDER, 1, new String[] { "CookieResponse" });
                CUSTOM_PAYLOAD = new PacketType(Configuration.PROTOCOL, Client.SENDER, 2, new String[] { "CustomPayload" });
                FINISH_CONFIGURATION = new PacketType(Configuration.PROTOCOL, Client.SENDER, 3, new String[] { "FinishConfiguration" });
                KEEP_ALIVE = new PacketType(Configuration.PROTOCOL, Client.SENDER, 4, new String[] { "KeepAlive" });
                PONG = new PacketType(Configuration.PROTOCOL, Client.SENDER, 5, new String[] { "Pong" });
                RESOURCE_PACK_ACK = new PacketType(Configuration.PROTOCOL, Client.SENDER, 6, new String[] { "ResourcePack" });
                SELECT_KNOWN_PACKS = new PacketType(Configuration.PROTOCOL, Client.SENDER, 7, new String[] { "ServerboundSelectKnownPacks" });
                INSTANCE = new Client();
            }
        }
    }
    
    public enum Protocol
    {
        HANDSHAKING("Handshaking", "handshake"), 
        PLAY("Play", "game"), 
        STATUS("Status", "status"), 
        LOGIN("Login", "login"), 
        CONFIGURATION("Configuration", "configuration"), 
        UNKNOWN("", "");
        
        private final String packetName;
        private final String mojangName;
        
        private Protocol(final String packetName, final String mojangName) {
            this.packetName = packetName;
            this.mojangName = mojangName;
        }
        
        public static Protocol fromVanilla(final Enum<?> vanilla) {
            if (vanilla == null) {
                return Protocol.UNKNOWN;
            }
            final String name = vanilla.name();
            switch (name) {
                case "HANDSHAKING": {
                    return Protocol.HANDSHAKING;
                }
                case "PLAY": {
                    return Protocol.PLAY;
                }
                case "STATUS": {
                    return Protocol.STATUS;
                }
                case "LOGIN": {
                    return Protocol.LOGIN;
                }
                case "CONFIGURATION": {
                    return Protocol.CONFIGURATION;
                }
                default: {
                    return Protocol.UNKNOWN;
                }
            }
        }
        
        public String getPacketName() {
            return this.packetName;
        }
        
        public String getMojangName() {
            return this.mojangName;
        }
        
        public String getMcpPacketName() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
    }
    
    public enum Sender
    {
        CLIENT("Serverbound", "In", "client"), 
        SERVER("Clientbound", "Out", "server");
        
        private final String mojangName;
        private final String packetName;
        private final String mcpName;
        
        private Sender(final String mojangName, final String packetName, final String mcpName) {
            this.mojangName = mojangName;
            this.packetName = packetName;
            this.mcpName = mcpName;
        }
        
        public ConnectionSide toSide() {
            return (this == Sender.CLIENT) ? ConnectionSide.CLIENT_SIDE : ConnectionSide.SERVER_SIDE;
        }
        
        public String getPacketName() {
            return this.packetName;
        }
        
        public String getMcpPacketName() {
            return this.mcpName;
        }
        
        public String getMojangName() {
            return this.mojangName;
        }
    }
    
    @Target({ ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface ForceAsync {
    }
}
