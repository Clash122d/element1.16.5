// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.nms;

import java.util.ArrayList;
import java.util.List;
import io.netty.channel.Channel;
import java.util.UUID;
import org.bukkit.Bukkit;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

public class NMSStorage
{
    private String serverPackage;
    public int minorVersion;
    public Field PING;
    public Field PLAYER_CONNECTION;
    public Field NETWORK_MANAGER;
    public Field CHANNEL;
    public Method getHandle;
    public Method getProfile;
    public Method sendPacket;
    public Class<Enum> EnumChatFormat;
    public Class<?> IChatBaseComponent;
    public Class<?> ChatSerializer;
    public Method ChatSerializer_SERIALIZE;
    public Method ChatSerializer_DESERIALIZE;
    public Class<?> PacketPlayOutBoss;
    public Class<Enum> BarColor;
    public Class<Enum> BarStyle;
    public Class<Enum> PacketPlayOutBoss_Action;
    public Constructor<?> newPacketPlayOutBoss;
    public Field PacketPlayOutBoss_UUID;
    public Field PacketPlayOutBoss_ACTION;
    public Field PacketPlayOutBoss_NAME;
    public Field PacketPlayOutBoss_PROGRESS;
    public Field PacketPlayOutBoss_COLOR;
    public Field PacketPlayOutBoss_STYLE;
    public Field PacketPlayOutBoss_DARKEN_SKY;
    public Field PacketPlayOutBoss_PLAY_MUSIC;
    public Field PacketPlayOutBoss_CREATE_FOG;
    public Class<?> PacketPlayOutChat;
    public Class<Enum> ChatMessageType;
    public Constructor<?> newPacketPlayOutChat;
    public Field PacketPlayOutChat_MESSAGE;
    public Field PacketPlayOutChat_POSITION;
    public Field PacketPlayOutChat_SENDER;
    public Class<?> PacketPlayOutPlayerListHeaderFooter;
    public Constructor<?> newPacketPlayOutPlayerListHeaderFooter;
    public Field PacketPlayOutPlayerListHeaderFooter_HEADER;
    public Field PacketPlayOutPlayerListHeaderFooter_FOOTER;
    public Class<?> PacketPlayOutScoreboardDisplayObjective;
    public Constructor<?> newPacketPlayOutScoreboardDisplayObjective;
    public Field PacketPlayOutScoreboardDisplayObjective_POSITION;
    public Field PacketPlayOutScoreboardDisplayObjective_OBJECTIVENAME;
    public Class<?> PacketPlayOutScoreboardObjective;
    public Class<Enum> EnumScoreboardHealthDisplay;
    public Constructor<?> newPacketPlayOutScoreboardObjective;
    public Field PacketPlayOutScoreboardObjective_OBJECTIVENAME;
    public Field PacketPlayOutScoreboardObjective_DISPLAYNAME;
    public Field PacketPlayOutScoreboardObjective_RENDERTYPE;
    public Field PacketPlayOutScoreboardObjective_METHOD;
    public Class<?> PacketPlayOutScoreboardScore;
    public Class<Enum> EnumScoreboardAction;
    public Constructor<?> newPacketPlayOutScoreboardScore0;
    public Constructor<?> newPacketPlayOutScoreboardScore_String;
    public Constructor<?> newPacketPlayOutScoreboardScore_1_13;
    public Field PacketPlayOutScoreboardScore_PLAYER;
    public Field PacketPlayOutScoreboardScore_OBJECTIVENAME;
    public Field PacketPlayOutScoreboardScore_SCORE;
    public Field PacketPlayOutScoreboardScore_ACTION;
    public Class<?> PacketPlayOutScoreboardTeam;
    public Constructor<?> newPacketPlayOutScoreboardTeam;
    public Field PacketPlayOutScoreboardTeam_NAME;
    public Field PacketPlayOutScoreboardTeam_DISPLAYNAME;
    public Field PacketPlayOutScoreboardTeam_PREFIX;
    public Field PacketPlayOutScoreboardTeam_SUFFIX;
    public Field PacketPlayOutScoreboardTeam_VISIBILITY;
    public Field PacketPlayOutScoreboardTeam_CHATFORMAT;
    public Field PacketPlayOutScoreboardTeam_COLLISION;
    public Field PacketPlayOutScoreboardTeam_PLAYERS;
    public Field PacketPlayOutScoreboardTeam_ACTION;
    public Field PacketPlayOutScoreboardTeam_SIGNATURE;
    public Class<?> PacketPlayOutPlayerInfo;
    public Class<Enum> EnumGamemode;
    public Class<Enum> EnumPlayerInfoAction;
    public Class<?> PlayerInfoData;
    public Constructor<?> newPacketPlayOutPlayerInfo;
    public Constructor<?> newPlayerInfoData;
    public Class<?> GameProfile;
    public Constructor<?> newGameProfile;
    public Field GameProfile_ID;
    public Field GameProfile_NAME;
    public Field GameProfile_PROPERTIES;
    public Class<?> PropertyMap;
    public Method PropertyMap_putAll;
    public Field PacketPlayOutPlayerInfo_ACTION;
    public Field PacketPlayOutPlayerInfo_PLAYERS;
    public Field PlayerInfoData_PING;
    public Field PlayerInfoData_GAMEMODE;
    public Field PlayerInfoData_PROFILE;
    public Field PlayerInfoData_LISTNAME;
    public Class<?> PacketPlayOutTitle;
    public Constructor<?> newPacketPlayOutTitle;
    public Class<Enum> EnumTitleAction;
    public Class<?> PacketPlayOutEntityDestroy;
    public Constructor<?> newPacketPlayOutEntityDestroy;
    public Field PacketPlayOutEntityDestroy_ENTITIES;
    public Class<?> PacketPlayInUseEntity;
    public Field PacketPlayInUseEntity_ENTITY;
    public Field PacketPlayInUseEntity_ACTION;
    public Class<?> PacketPlayOutNamedEntitySpawn;
    public Field PacketPlayOutNamedEntitySpawn_ENTITYID;
    public Class<?> PacketPlayOutEntity;
    public Field PacketPlayOutEntity_ENTITYID;
    public Class<?> PacketPlayOutMount;
    public Field PacketPlayOutMount_VEHICLE;
    public Field PacketPlayOutMount_PASSENGERS;
    public Class<?> PacketPlayOutAttachEntity;
    public Field PacketPlayOutAttachEntity_A;
    public Field PacketPlayOutAttachEntity_PASSENGER;
    public Field PacketPlayOutAttachEntity_VEHICLE;
    public Class<?> PacketPlayOutEntityTeleport;
    public Constructor<?> newPacketPlayOutEntityTeleport;
    public Field PacketPlayOutEntityTeleport_ENTITYID;
    public Field PacketPlayOutEntityTeleport_X;
    public Field PacketPlayOutEntityTeleport_Y;
    public Field PacketPlayOutEntityTeleport_Z;
    public Field PacketPlayOutEntityTeleport_YAW;
    public Field PacketPlayOutEntityTeleport_PITCH;
    public Class<?> PacketPlayOutEntityMetadata;
    public Constructor<?> newPacketPlayOutEntityMetadata;
    public Field PacketPlayOutEntityMetadata_LIST;
    public Class<?> PacketPlayOutSpawnEntityLiving;
    public Constructor<?> newPacketPlayOutSpawnEntityLiving;
    public Field PacketPlayOutSpawnEntityLiving_ENTITYID;
    public Field PacketPlayOutSpawnEntityLiving_UUID;
    public Field PacketPlayOutSpawnEntityLiving_ENTITYTYPE;
    public Field PacketPlayOutSpawnEntityLiving_X;
    public Field PacketPlayOutSpawnEntityLiving_Y;
    public Field PacketPlayOutSpawnEntityLiving_Z;
    public Field PacketPlayOutSpawnEntityLiving_YAW;
    public Field PacketPlayOutSpawnEntityLiving_PITCH;
    public Field PacketPlayOutSpawnEntityLiving_DATAWATCHER;
    public Class<?> DataWatcher;
    public Constructor<?> newDataWatcher;
    public Method DataWatcher_REGISTER;
    public Class<?> DataWatcherItem;
    public Constructor<?> newDataWatcherItem;
    public Class<?> DataWatcherObject;
    public Constructor<?> newDataWatcherObject;
    public Class<?> DataWatcherRegistry;
    
    public NMSStorage() throws Exception {
        this.serverPackage = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        this.minorVersion = Integer.parseInt(this.serverPackage.split("_")[1]);
        this.initializeClasses();
        this.initializeConstructors();
        this.initializeFields();
        this.initializeMethods();
    }
    
    public void initializeClasses() throws Exception {
        this.DataWatcher = this.getNMSClass("DataWatcher");
        this.EnumChatFormat = (Class<Enum>)this.getNMSClass("EnumChatFormat");
        this.IChatBaseComponent = this.getNMSClass("IChatBaseComponent");
        this.PacketPlayInUseEntity = this.getNMSClass("PacketPlayInUseEntity");
        this.PacketPlayOutChat = this.getNMSClass("PacketPlayOutChat");
        this.PacketPlayOutEntity = this.getNMSClass("PacketPlayOutEntity");
        this.PacketPlayOutEntityDestroy = this.getNMSClass("PacketPlayOutEntityDestroy");
        this.PacketPlayOutEntityMetadata = this.getNMSClass("PacketPlayOutEntityMetadata");
        this.PacketPlayOutEntityTeleport = this.getNMSClass("PacketPlayOutEntityTeleport");
        this.PacketPlayOutNamedEntitySpawn = this.getNMSClass("PacketPlayOutNamedEntitySpawn");
        this.PacketPlayOutScoreboardDisplayObjective = this.getNMSClass("PacketPlayOutScoreboardDisplayObjective");
        this.PacketPlayOutScoreboardObjective = this.getNMSClass("PacketPlayOutScoreboardObjective");
        this.PacketPlayOutScoreboardScore = this.getNMSClass("PacketPlayOutScoreboardScore");
        this.PacketPlayOutScoreboardTeam = this.getNMSClass("PacketPlayOutScoreboardTeam");
        this.PacketPlayOutSpawnEntityLiving = this.getNMSClass("PacketPlayOutSpawnEntityLiving");
        try {
            this.ChatSerializer = this.getNMSClass("IChatBaseComponent$ChatSerializer");
        }
        catch (final ClassNotFoundException e) {
            this.ChatSerializer = this.getNMSClass("ChatSerializer");
        }
        if (this.minorVersion >= 8) {
            this.GameProfile = Class.forName("com.mojang.authlib.GameProfile");
            this.PropertyMap = Class.forName("com.mojang.authlib.properties.PropertyMap");
            this.PacketPlayOutPlayerInfo = this.getNMSClass("PacketPlayOutPlayerInfo");
            this.PacketPlayOutPlayerListHeaderFooter = this.getNMSClass("PacketPlayOutPlayerListHeaderFooter");
            this.PacketPlayOutTitle = this.getNMSClass("PacketPlayOutTitle");
            try {
                this.EnumPlayerInfoAction = (Class<Enum>)this.getNMSClass("PacketPlayOutPlayerInfo$EnumPlayerInfoAction");
                this.PlayerInfoData = this.getNMSClass("PacketPlayOutPlayerInfo$PlayerInfoData");
                this.EnumScoreboardHealthDisplay = (Class<Enum>)this.getNMSClass("IScoreboardCriteria$EnumScoreboardHealthDisplay");
                this.EnumTitleAction = (Class<Enum>)this.getNMSClass("PacketPlayOutTitle$EnumTitleAction");
            }
            catch (final ClassNotFoundException e) {
                this.EnumPlayerInfoAction = (Class<Enum>)this.getNMSClass("EnumPlayerInfoAction");
                this.PlayerInfoData = this.getNMSClass("PlayerInfoData");
                this.EnumScoreboardHealthDisplay = (Class<Enum>)this.getNMSClass("EnumScoreboardHealthDisplay");
                this.EnumTitleAction = (Class<Enum>)this.getNMSClass("EnumTitleAction");
            }
            try {
                this.EnumGamemode = (Class<Enum>)this.getNMSClass("EnumGamemode");
            }
            catch (final ClassNotFoundException e) {
                this.EnumGamemode = (Class<Enum>)this.getNMSClass("WorldSettings$EnumGamemode");
            }
        }
        if (this.minorVersion >= 9) {
            this.DataWatcherItem = this.getNMSClass("DataWatcher$Item");
            this.DataWatcherObject = this.getNMSClass("DataWatcherObject");
            this.DataWatcherRegistry = this.getNMSClass("DataWatcherRegistry");
            this.PacketPlayOutBoss = this.getNMSClass("PacketPlayOutBoss");
            this.BarColor = (Class<Enum>)this.getNMSClass("BossBattle$BarColor");
            this.BarStyle = (Class<Enum>)this.getNMSClass("BossBattle$BarStyle");
            this.PacketPlayOutBoss_Action = (Class<Enum>)this.getNMSClass("PacketPlayOutBoss$Action");
            this.PacketPlayOutMount = this.getNMSClass("PacketPlayOutMount");
            (this.PacketPlayOutMount_VEHICLE = this.PacketPlayOutMount.getDeclaredField("a")).setAccessible(true);
            (this.PacketPlayOutMount_PASSENGERS = this.PacketPlayOutMount.getDeclaredField("b")).setAccessible(true);
        }
        else {
            this.PacketPlayOutAttachEntity = this.getNMSClass("PacketPlayOutAttachEntity");
            (this.PacketPlayOutAttachEntity_A = this.PacketPlayOutAttachEntity.getDeclaredField("a")).setAccessible(true);
            (this.PacketPlayOutAttachEntity_PASSENGER = this.PacketPlayOutAttachEntity.getDeclaredField("b")).setAccessible(true);
            (this.PacketPlayOutAttachEntity_VEHICLE = this.PacketPlayOutAttachEntity.getDeclaredField("c")).setAccessible(true);
            try {
                this.DataWatcherItem = this.getNMSClass("DataWatcher$WatchableObject");
            }
            catch (final ClassNotFoundException e) {
                this.DataWatcherItem = this.getNMSClass("WatchableObject");
            }
        }
        if (this.minorVersion >= 12) {
            this.ChatMessageType = (Class<Enum>)this.getNMSClass("ChatMessageType");
        }
        if (this.minorVersion >= 13) {
            this.EnumScoreboardAction = (Class<Enum>)this.getNMSClass("ScoreboardServer$Action");
        }
        else if (this.minorVersion >= 8) {
            try {
                this.EnumScoreboardAction = (Class<Enum>)this.getNMSClass("PacketPlayOutScoreboardScore$EnumScoreboardAction");
            }
            catch (final ClassNotFoundException e) {
                this.EnumScoreboardAction = (Class<Enum>)this.getNMSClass("EnumScoreboardAction");
            }
        }
    }
    
    public void initializeConstructors() throws Exception {
        this.newDataWatcher = this.DataWatcher.getConstructor(this.getNMSClass("Entity"));
        this.newDataWatcherItem = this.DataWatcherItem.getConstructors()[0];
        this.newPacketPlayOutChat = this.PacketPlayOutChat.getConstructor((Class<?>[])new Class[0]);
        this.newPacketPlayOutScoreboardDisplayObjective = this.PacketPlayOutScoreboardDisplayObjective.getConstructor((Class<?>[])new Class[0]);
        this.newPacketPlayOutScoreboardObjective = this.PacketPlayOutScoreboardObjective.getConstructor((Class<?>[])new Class[0]);
        this.newPacketPlayOutScoreboardTeam = this.PacketPlayOutScoreboardTeam.getConstructor((Class<?>[])new Class[0]);
        this.newPacketPlayOutEntityDestroy = this.PacketPlayOutEntityDestroy.getConstructor(int[].class);
        this.newPacketPlayOutEntityMetadata = this.PacketPlayOutEntityMetadata.getConstructor(Integer.TYPE, this.getNMSClass("DataWatcher"), Boolean.TYPE);
        this.newPacketPlayOutEntityTeleport = this.PacketPlayOutEntityTeleport.getConstructor((Class<?>[])new Class[0]);
        this.newPacketPlayOutSpawnEntityLiving = this.PacketPlayOutSpawnEntityLiving.getConstructor((Class<?>[])new Class[0]);
        if (this.minorVersion >= 8) {
            this.newGameProfile = this.GameProfile.getConstructor(UUID.class, String.class);
            this.newPacketPlayOutPlayerListHeaderFooter = this.PacketPlayOutPlayerListHeaderFooter.getConstructor((Class<?>[])new Class[0]);
            this.newPacketPlayOutTitle = this.PacketPlayOutTitle.getConstructor(this.EnumTitleAction, this.IChatBaseComponent, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            this.newPacketPlayOutPlayerInfo = this.PacketPlayOutPlayerInfo.getConstructor((Class<?>[])new Class[0]);
            try {
                this.newPlayerInfoData = this.PlayerInfoData.getConstructor(this.PacketPlayOutPlayerInfo, this.GameProfile, Integer.TYPE, this.EnumGamemode, this.IChatBaseComponent);
            }
            catch (final Exception e) {
                this.newPlayerInfoData = this.PlayerInfoData.getConstructor(this.GameProfile, Integer.TYPE, this.EnumGamemode, this.IChatBaseComponent);
            }
        }
        if (this.minorVersion >= 9) {
            this.newDataWatcherObject = this.DataWatcherObject.getConstructors()[0];
            this.newPacketPlayOutBoss = this.PacketPlayOutBoss.getConstructor((Class<?>[])new Class[0]);
        }
        if (this.minorVersion >= 13) {
            this.newPacketPlayOutScoreboardScore_1_13 = this.PacketPlayOutScoreboardScore.getConstructor(this.EnumScoreboardAction, String.class, String.class, Integer.TYPE);
        }
        else {
            this.newPacketPlayOutScoreboardScore0 = this.PacketPlayOutScoreboardScore.getConstructor((Class<?>[])new Class[0]);
            this.newPacketPlayOutScoreboardScore_String = this.PacketPlayOutScoreboardScore.getConstructor(String.class);
        }
    }
    
    public void initializeFields() throws Exception {
        this.PING = this.getNMSClass("EntityPlayer").getDeclaredField("ping");
        this.PLAYER_CONNECTION = this.getNMSClass("EntityPlayer").getDeclaredField("playerConnection");
        this.NETWORK_MANAGER = this.PLAYER_CONNECTION.getType().getField("networkManager");
        (this.PacketPlayOutChat_MESSAGE = this.PacketPlayOutChat.getDeclaredField("a")).setAccessible(true);
        (this.PacketPlayOutScoreboardDisplayObjective_POSITION = this.PacketPlayOutScoreboardDisplayObjective.getDeclaredField("a")).setAccessible(true);
        (this.PacketPlayOutScoreboardDisplayObjective_OBJECTIVENAME = this.PacketPlayOutScoreboardDisplayObjective.getDeclaredField("b")).setAccessible(true);
        (this.PacketPlayOutScoreboardObjective_OBJECTIVENAME = this.PacketPlayOutScoreboardObjective.getDeclaredField("a")).setAccessible(true);
        (this.PacketPlayOutScoreboardObjective_DISPLAYNAME = this.PacketPlayOutScoreboardObjective.getDeclaredField("b")).setAccessible(true);
        (this.PacketPlayOutScoreboardScore_PLAYER = this.PacketPlayOutScoreboardScore.getDeclaredField("a")).setAccessible(true);
        (this.PacketPlayOutScoreboardScore_OBJECTIVENAME = this.PacketPlayOutScoreboardScore.getDeclaredField("b")).setAccessible(true);
        (this.PacketPlayOutScoreboardScore_SCORE = this.PacketPlayOutScoreboardScore.getDeclaredField("c")).setAccessible(true);
        (this.PacketPlayOutScoreboardScore_ACTION = this.PacketPlayOutScoreboardScore.getDeclaredField("d")).setAccessible(true);
        (this.PacketPlayOutScoreboardTeam_NAME = this.PacketPlayOutScoreboardTeam.getDeclaredField("a")).setAccessible(true);
        (this.PacketPlayOutScoreboardTeam_DISPLAYNAME = this.PacketPlayOutScoreboardTeam.getDeclaredField("b")).setAccessible(true);
        (this.PacketPlayOutScoreboardTeam_PREFIX = this.PacketPlayOutScoreboardTeam.getDeclaredField("c")).setAccessible(true);
        (this.PacketPlayOutScoreboardTeam_SUFFIX = this.PacketPlayOutScoreboardTeam.getDeclaredField("d")).setAccessible(true);
        (this.PacketPlayOutEntityTeleport_ENTITYID = this.PacketPlayOutEntityTeleport.getDeclaredField("a")).setAccessible(true);
        (this.PacketPlayOutEntityTeleport_X = this.PacketPlayOutEntityTeleport.getDeclaredField("b")).setAccessible(true);
        (this.PacketPlayOutEntityTeleport_Y = this.PacketPlayOutEntityTeleport.getDeclaredField("c")).setAccessible(true);
        (this.PacketPlayOutEntityTeleport_Z = this.PacketPlayOutEntityTeleport.getDeclaredField("d")).setAccessible(true);
        (this.PacketPlayOutEntityTeleport_YAW = this.PacketPlayOutEntityTeleport.getDeclaredField("e")).setAccessible(true);
        (this.PacketPlayOutEntityTeleport_PITCH = this.PacketPlayOutEntityTeleport.getDeclaredField("f")).setAccessible(true);
        (this.PacketPlayInUseEntity_ENTITY = this.PacketPlayInUseEntity.getDeclaredField("a")).setAccessible(true);
        (this.PacketPlayInUseEntity_ACTION = this.PacketPlayInUseEntity.getDeclaredField("action")).setAccessible(true);
        (this.PacketPlayOutEntity_ENTITYID = this.PacketPlayOutEntity.getDeclaredField("a")).setAccessible(true);
        (this.PacketPlayOutEntityDestroy_ENTITIES = this.PacketPlayOutEntityDestroy.getDeclaredField("a")).setAccessible(true);
        (this.PacketPlayOutNamedEntitySpawn_ENTITYID = this.PacketPlayOutNamedEntitySpawn.getDeclaredField("a")).setAccessible(true);
        (this.PacketPlayOutEntityMetadata_LIST = this.PacketPlayOutEntityMetadata.getDeclaredField("b")).setAccessible(true);
        (this.PacketPlayOutSpawnEntityLiving_ENTITYID = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("a")).setAccessible(true);
        if (this.minorVersion >= 8) {
            this.CHANNEL = this.getFields(this.getNMSClass("NetworkManager"), Channel.class).get(0);
            (this.PacketPlayOutChat_POSITION = this.PacketPlayOutChat.getDeclaredField("b")).setAccessible(true);
            (this.PacketPlayOutScoreboardObjective_RENDERTYPE = this.PacketPlayOutScoreboardObjective.getDeclaredField("c")).setAccessible(true);
            (this.PacketPlayOutScoreboardObjective_METHOD = this.PacketPlayOutScoreboardObjective.getDeclaredField("d")).setAccessible(true);
            (this.GameProfile_ID = this.GameProfile.getDeclaredField("id")).setAccessible(true);
            (this.GameProfile_NAME = this.GameProfile.getDeclaredField("name")).setAccessible(true);
            (this.GameProfile_PROPERTIES = this.GameProfile.getDeclaredField("properties")).setAccessible(true);
            (this.PacketPlayOutPlayerInfo_ACTION = this.PacketPlayOutPlayerInfo.getDeclaredField("a")).setAccessible(true);
            (this.PacketPlayOutPlayerInfo_PLAYERS = this.PacketPlayOutPlayerInfo.getDeclaredField("b")).setAccessible(true);
            (this.PlayerInfoData_PING = this.PlayerInfoData.getDeclaredField("b")).setAccessible(true);
            (this.PlayerInfoData_GAMEMODE = this.PlayerInfoData.getDeclaredField("c")).setAccessible(true);
            (this.PlayerInfoData_PROFILE = this.PlayerInfoData.getDeclaredField("d")).setAccessible(true);
            (this.PlayerInfoData_LISTNAME = this.PlayerInfoData.getDeclaredField("e")).setAccessible(true);
            final List<Field> fields = this.getFields(this.PacketPlayOutPlayerListHeaderFooter, this.IChatBaseComponent);
            this.PacketPlayOutPlayerListHeaderFooter_HEADER = fields.get(0);
            this.PacketPlayOutPlayerListHeaderFooter_FOOTER = fields.get(1);
        }
        else {
            (this.PacketPlayOutScoreboardObjective_METHOD = this.PacketPlayOutScoreboardObjective.getDeclaredField("c")).setAccessible(true);
        }
        if (this.minorVersion >= 9) {
            (this.PacketPlayOutBoss_UUID = this.PacketPlayOutBoss.getDeclaredField("a")).setAccessible(true);
            (this.PacketPlayOutBoss_ACTION = this.PacketPlayOutBoss.getDeclaredField("b")).setAccessible(true);
            (this.PacketPlayOutBoss_NAME = this.PacketPlayOutBoss.getDeclaredField("c")).setAccessible(true);
            (this.PacketPlayOutBoss_PROGRESS = this.PacketPlayOutBoss.getDeclaredField("d")).setAccessible(true);
            (this.PacketPlayOutBoss_COLOR = this.PacketPlayOutBoss.getDeclaredField("e")).setAccessible(true);
            (this.PacketPlayOutBoss_STYLE = this.PacketPlayOutBoss.getDeclaredField("f")).setAccessible(true);
            (this.PacketPlayOutBoss_DARKEN_SKY = this.PacketPlayOutBoss.getDeclaredField("g")).setAccessible(true);
            (this.PacketPlayOutBoss_PLAY_MUSIC = this.PacketPlayOutBoss.getDeclaredField("h")).setAccessible(true);
            (this.PacketPlayOutBoss_CREATE_FOG = this.PacketPlayOutBoss.getDeclaredField("i")).setAccessible(true);
            (this.PacketPlayOutScoreboardTeam_VISIBILITY = this.PacketPlayOutScoreboardTeam.getDeclaredField("e")).setAccessible(true);
            (this.PacketPlayOutScoreboardTeam_COLLISION = this.PacketPlayOutScoreboardTeam.getDeclaredField("f")).setAccessible(true);
            (this.PacketPlayOutScoreboardTeam_PLAYERS = this.PacketPlayOutScoreboardTeam.getDeclaredField("h")).setAccessible(true);
            (this.PacketPlayOutScoreboardTeam_ACTION = this.PacketPlayOutScoreboardTeam.getDeclaredField("i")).setAccessible(true);
            (this.PacketPlayOutScoreboardTeam_SIGNATURE = this.PacketPlayOutScoreboardTeam.getDeclaredField("j")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_UUID = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("b")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_ENTITYTYPE = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("c")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_X = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("d")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_Y = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("e")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_Z = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("f")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_YAW = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("j")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_PITCH = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("k")).setAccessible(true);
        }
        else {
            (this.PacketPlayOutSpawnEntityLiving_ENTITYTYPE = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("b")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_X = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("c")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_Y = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("d")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_Z = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("e")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_YAW = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("i")).setAccessible(true);
            (this.PacketPlayOutSpawnEntityLiving_PITCH = this.PacketPlayOutSpawnEntityLiving.getDeclaredField("j")).setAccessible(true);
            if (this.minorVersion == 8) {
                (this.PacketPlayOutScoreboardTeam_VISIBILITY = this.PacketPlayOutScoreboardTeam.getDeclaredField("e")).setAccessible(true);
                (this.PacketPlayOutScoreboardTeam_PLAYERS = this.PacketPlayOutScoreboardTeam.getDeclaredField("g")).setAccessible(true);
                (this.PacketPlayOutScoreboardTeam_ACTION = this.PacketPlayOutScoreboardTeam.getDeclaredField("h")).setAccessible(true);
                (this.PacketPlayOutScoreboardTeam_SIGNATURE = this.PacketPlayOutScoreboardTeam.getDeclaredField("i")).setAccessible(true);
            }
            else {
                (this.PacketPlayOutScoreboardTeam_PLAYERS = this.PacketPlayOutScoreboardTeam.getDeclaredField("e")).setAccessible(true);
                (this.PacketPlayOutScoreboardTeam_ACTION = this.PacketPlayOutScoreboardTeam.getDeclaredField("f")).setAccessible(true);
                (this.PacketPlayOutScoreboardTeam_SIGNATURE = this.PacketPlayOutScoreboardTeam.getDeclaredField("g")).setAccessible(true);
            }
        }
        if (this.minorVersion >= 13) {
            (this.PacketPlayOutScoreboardTeam_CHATFORMAT = this.PacketPlayOutScoreboardTeam.getDeclaredField("g")).setAccessible(true);
        }
        if (this.minorVersion <= 14) {
            (this.PacketPlayOutSpawnEntityLiving_DATAWATCHER = this.getFields(this.PacketPlayOutSpawnEntityLiving, this.DataWatcher).get(0)).setAccessible(true);
        }
        if (this.minorVersion >= 16) {
            (this.PacketPlayOutChat_SENDER = this.PacketPlayOutChat.getDeclaredField("c")).setAccessible(true);
        }
    }
    
    public void initializeMethods() throws Exception {
        if (this.minorVersion >= 8) {
            for (final Method m : this.PropertyMap.getMethods()) {
                if (m.getName().equals("putAll") && m.getParameterCount() == 1) {
                    this.PropertyMap_putAll = m;
                }
            }
            if (this.PropertyMap_putAll == null) {
                throw new IllegalStateException("putAll method not found");
            }
        }
        this.ChatSerializer_SERIALIZE = this.ChatSerializer.getMethod("a", this.IChatBaseComponent);
        this.ChatSerializer_DESERIALIZE = this.ChatSerializer.getMethod("a", String.class);
        this.getHandle = Class.forName("org.bukkit.craftbukkit." + this.serverPackage + ".entity.CraftPlayer").getMethod("getHandle", (Class<?>[])new Class[0]);
        this.sendPacket = this.getNMSClass("PlayerConnection").getMethod("sendPacket", this.getNMSClass("Packet"));
        if (this.minorVersion >= 8) {
            this.getProfile = this.getNMSClass("EntityHuman").getMethod("getProfile", (Class<?>[])new Class[0]);
        }
        if (this.minorVersion >= 9) {
            this.DataWatcher_REGISTER = this.DataWatcher.getMethod("register", this.DataWatcherObject, Object.class);
        }
        else {
            this.DataWatcher_REGISTER = this.DataWatcher.getMethod("a", Integer.TYPE, Object.class);
        }
    }
    
    private Class<?> getNMSClass(final String name) throws ClassNotFoundException {
        return Class.forName("net.minecraft.server." + this.serverPackage + "." + name);
    }
    
    private List<Field> getFields(final Class<?> clazz, final Class<?> type) {
        final List<Field> list = new ArrayList<Field>();
        if (clazz == null) {
            return list;
        }
        for (final Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            if (field.getType() == type) {
                list.add(field);
            }
        }
        return list;
    }
}
