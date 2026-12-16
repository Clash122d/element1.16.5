// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import java.util.HashMap;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Constructor;
import java.util.List;
import com.comphenix.protocol.reflect.fuzzy.FuzzyClassContract;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import com.comphenix.protocol.injector.BukkitUnwrapper;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.wrappers.EnumWrappers;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import java.util.function.Supplier;
import java.lang.reflect.Array;
import com.comphenix.protocol.PacketType;
import java.util.Optional;
import com.comphenix.protocol.reflect.FuzzyReflection;
import org.bukkit.entity.Player;
import com.comphenix.protocol.reflect.accessors.Accessors;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import org.bukkit.Server;
import com.comphenix.protocol.ProtocolLogger;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMatchers;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import java.util.Map;
import java.util.regex.Pattern;

public final class MinecraftReflection
{
    private static final ClassSource CLASS_SOURCE;
    private static final String CANONICAL_REGEX = "(\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*\\.)+\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*";
    private static final String MINECRAFT_CLASS_NAME_REGEX = "net\\.minecraft\\.(\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*\\.)+\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*";
    private static final Pattern PACKAGE_VERSION_MATCHER;
    private static final Map<Class<?>, MethodAccessor> BUKKIT_ENTITY_CACHE;
    private static final String FORGE_ENTITY_PACKAGE = "net.minecraft.entity";
    static CachedPackage minecraftPackage;
    static CachedPackage craftbukkitPackage;
    static CachedPackage libraryPackage;
    private static String DYNAMIC_PACKAGE_MATCHER;
    private static String MINECRAFT_PREFIX_PACKAGE;
    private static String MINECRAFT_FULL_PACKAGE;
    private static String CRAFTBUKKIT_PACKAGE;
    private static AbstractFuzzyMatcher<Class<?>> fuzzyMatcher;
    private static String packageVersion;
    private static Class<?> itemStackArrayClass;
    private static Boolean cachedWatcherObject;
    private static Object itemStackAir;
    private static Boolean nullEnforced;
    private static MethodAccessor asNMSCopy;
    private static MethodAccessor asCraftMirror;
    private static MethodAccessor isEmpty;
    private static Boolean isMojangMapped;
    
    private MinecraftReflection() {
    }
    
    public static String getMinecraftObjectRegex() {
        if (MinecraftReflection.DYNAMIC_PACKAGE_MATCHER == null) {
            getMinecraftPackage();
        }
        return MinecraftReflection.DYNAMIC_PACKAGE_MATCHER;
    }
    
    public static AbstractFuzzyMatcher<Class<?>> getMinecraftObjectMatcher() {
        if (MinecraftReflection.fuzzyMatcher == null) {
            MinecraftReflection.fuzzyMatcher = FuzzyMatchers.matchRegex(getMinecraftObjectRegex());
        }
        return MinecraftReflection.fuzzyMatcher;
    }
    
    public static String getMinecraftPackage() {
        if (MinecraftReflection.MINECRAFT_FULL_PACKAGE != null) {
            return MinecraftReflection.MINECRAFT_FULL_PACKAGE;
        }
        try {
            final Server craftServer = Bukkit.getServer();
            MinecraftReflection.CRAFTBUKKIT_PACKAGE = craftServer.getClass().getPackage().getName();
            final Matcher packageMatcher = MinecraftReflection.PACKAGE_VERSION_MATCHER.matcher(MinecraftReflection.CRAFTBUKKIT_PACKAGE);
            if (packageMatcher.matches()) {
                MinecraftReflection.packageVersion = packageMatcher.group(1);
            }
            else if (!MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
                final MinecraftVersion version = new MinecraftVersion(craftServer);
                MinecraftReflection.packageVersion = "v" + version.getMajor() + "_" + version.getMinor() + "_R1";
                ProtocolLogger.log(Level.SEVERE, "Assuming package version: " + MinecraftReflection.packageVersion, new Object[0]);
            }
            if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
                MinecraftReflection.MINECRAFT_FULL_PACKAGE = (MinecraftReflection.MINECRAFT_PREFIX_PACKAGE = "net.minecraft");
                setDynamicPackageMatcher("net\\.minecraft\\.(\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*\\.)+\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*");
            }
            else {
                final Method getHandle = getCraftEntityClass().getMethod("getHandle", (Class<?>[])new Class[0]);
                MinecraftReflection.MINECRAFT_FULL_PACKAGE = getHandle.getReturnType().getPackage().getName();
                if (!MinecraftReflection.MINECRAFT_FULL_PACKAGE.startsWith(MinecraftReflection.MINECRAFT_PREFIX_PACKAGE)) {
                    if (MinecraftReflection.MINECRAFT_FULL_PACKAGE.equals("net.minecraft.entity")) {
                        MinecraftReflection.MINECRAFT_FULL_PACKAGE = CachedPackage.combine(MinecraftReflection.MINECRAFT_PREFIX_PACKAGE, MinecraftReflection.packageVersion);
                    }
                    else {
                        MinecraftReflection.MINECRAFT_PREFIX_PACKAGE = MinecraftReflection.MINECRAFT_FULL_PACKAGE;
                    }
                    final String matcher = ((MinecraftReflection.MINECRAFT_PREFIX_PACKAGE.length() > 0) ? Pattern.quote(MinecraftReflection.MINECRAFT_PREFIX_PACKAGE + ".") : "") + "(\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*\\.)+\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*";
                    setDynamicPackageMatcher("(" + matcher + ")|(" + "net\\.minecraft\\.(\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*\\.)+\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*" + ")");
                }
                else {
                    setDynamicPackageMatcher("net\\.minecraft\\.(\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*\\.)+\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*");
                }
            }
            return MinecraftReflection.MINECRAFT_FULL_PACKAGE;
        }
        catch (final NoSuchMethodException exception) {
            throw new IllegalStateException("Cannot find getHandle() in CraftEntity", exception);
        }
    }
    
    public static String getPackageVersion() {
        getMinecraftPackage();
        return MinecraftReflection.packageVersion;
    }
    
    private static void setDynamicPackageMatcher(final String regex) {
        MinecraftReflection.DYNAMIC_PACKAGE_MATCHER = regex;
        MinecraftReflection.fuzzyMatcher = null;
    }
    
    static void setMinecraftPackage(final String minecraftPackage, final String craftBukkitPackage) {
        MinecraftReflection.MINECRAFT_FULL_PACKAGE = minecraftPackage;
        MinecraftReflection.CRAFTBUKKIT_PACKAGE = craftBukkitPackage;
        if (getMinecraftServerClass() == null) {
            throw new IllegalArgumentException("Cannot find MinecraftServer for package " + minecraftPackage);
        }
        setDynamicPackageMatcher("net\\.minecraft\\.(\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*\\.)+\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*");
    }
    
    public static String getCraftBukkitPackage() {
        if (MinecraftReflection.CRAFTBUKKIT_PACKAGE == null) {
            getMinecraftPackage();
        }
        return MinecraftReflection.CRAFTBUKKIT_PACKAGE;
    }
    
    public static Object getBukkitEntity(final Object nmsObject) {
        if (nmsObject == null) {
            return null;
        }
        try {
            final Class<?> clazz = nmsObject.getClass();
            MethodAccessor accessor = MinecraftReflection.BUKKIT_ENTITY_CACHE.get(clazz);
            if (accessor == null) {
                final MethodAccessor created = Accessors.getMethodAccessor(clazz, "getBukkitEntity", (Class<?>[])new Class[0]);
                accessor = MinecraftReflection.BUKKIT_ENTITY_CACHE.putIfAbsent(clazz, created);
                if (accessor == null) {
                    accessor = created;
                }
            }
            return accessor.invoke(nmsObject, new Object[0]);
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Cannot get Bukkit entity from " + nmsObject, e);
        }
    }
    
    public static Player getBukkitPlayerFromConnection(final Object playerConnection) {
        try {
            return (Player)getBukkitEntity(MinecraftFields.getPlayerFromConnection(playerConnection));
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Cannot get Bukkit entity from connection " + playerConnection, e);
        }
    }
    
    public static boolean isMinecraftObject(final Object obj) {
        return obj != null && obj.getClass().getName().startsWith(MinecraftReflection.MINECRAFT_PREFIX_PACKAGE);
    }
    
    public static boolean isMinecraftClass(final Class<?> clazz) {
        if (clazz == null) {
            throw new IllegalArgumentException("clazz cannot be NULL.");
        }
        return getMinecraftObjectMatcher().isMatch(clazz, null);
    }
    
    public static boolean isMinecraftObject(final Object obj, final String className) {
        if (obj == null) {
            return false;
        }
        final String javaName = obj.getClass().getName();
        return javaName.startsWith(MinecraftReflection.MINECRAFT_PREFIX_PACKAGE) && javaName.endsWith(className);
    }
    
    public static boolean is(final Class<?> clazz, final Object object) {
        if (clazz == null || object == null) {
            return false;
        }
        if (object instanceof Class) {
            return clazz.isAssignableFrom((Class<?>)object);
        }
        return clazz.isAssignableFrom(object.getClass());
    }
    
    public static boolean is(final Class<?> clazz, final Class<?> test) {
        return clazz != null && test != null && clazz.isAssignableFrom(test);
    }
    
    public static boolean isBlockPosition(final Object obj) {
        return is(getBlockPositionClass(), obj);
    }
    
    public static boolean isChunkCoordIntPair(final Object obj) {
        return is(getChunkCoordIntPair(), obj);
    }
    
    public static boolean isPacketClass(final Object obj) {
        return is(getPacketClass(), obj);
    }
    
    public static boolean isPacketClass(final Class<?> clazz) {
        return is(getPacketClass(), clazz);
    }
    
    public static boolean isServerHandler(final Object obj) {
        return is(getPlayerConnectionClass(), obj);
    }
    
    public static boolean isMinecraftEntity(final Object obj) {
        return is(getEntityClass(), obj);
    }
    
    public static boolean isItemStack(final Object value) {
        return is(getItemStackClass(), value);
    }
    
    public static boolean isCraftPlayer(final Object value) {
        return is(getCraftPlayerClass(), value);
    }
    
    public static boolean isMinecraftPlayer(final Object obj) {
        return is(getEntityPlayerClass(), obj);
    }
    
    public static boolean isDataWatcher(final Object obj) {
        return is(getDataWatcherClass(), obj);
    }
    
    public static boolean isIntHashMap(final Object obj) {
        return is(getIntHashMapClass(), obj);
    }
    
    public static boolean isCraftItemStack(final Object obj) {
        return is(getCraftItemStackClass(), obj);
    }
    
    public static boolean isIChatBaseComponent(final Class<?> target) {
        return is(getIChatBaseComponentClass(), target);
    }
    
    public static Class<?> getEntityPlayerClass() {
        try {
            return getMinecraftClass("server.level.EntityPlayer", "server.level.ServerPlayer", "EntityPlayer");
        }
        catch (final RuntimeException e) {
            try {
                final Method getHandle = FuzzyReflection.fromClass(getCraftBukkitClass("entity.CraftPlayer")).getMethodByName("getHandle");
                return setMinecraftClass("server.level.EntityPlayer", getHandle.getReturnType());
            }
            catch (final IllegalArgumentException e2) {
                throw new RuntimeException("Could not find EntityPlayer class.", e2);
            }
        }
    }
    
    public static Class<?> getEntityHumanClass() {
        return getEntityPlayerClass().getSuperclass();
    }
    
    public static Class<?> getGameProfileClass() {
        return getClass("com.mojang.authlib.GameProfile");
    }
    
    public static Class<?> getEntityClass() {
        try {
            return getMinecraftClass("world.entity.Entity", "Entity");
        }
        catch (final RuntimeException e) {
            return fallbackMethodReturn("Entity", "entity.CraftEntity", "getHandle");
        }
    }
    
    public static Class<?> getCraftChatMessage() {
        return getCraftBukkitClass("util.CraftChatMessage");
    }
    
    public static Class<?> getWorldServerClass() {
        try {
            return getMinecraftClass("server.level.WorldServer", "server.level.ServerLevel", "WorldServer");
        }
        catch (final RuntimeException e) {
            return fallbackMethodReturn("WorldServer", "CraftWorld", "getHandle");
        }
    }
    
    public static Class<?> getNmsWorldClass() {
        try {
            return getMinecraftClass("world.level.World", "world.level.Level", "World");
        }
        catch (final RuntimeException e) {
            return setMinecraftClass("world.level.World", getWorldServerClass().getSuperclass());
        }
    }
    
    private static Class<?> fallbackMethodReturn(final String nmsClass, final String craftClass, final String methodName) {
        final Class<?> result = FuzzyReflection.fromClass(getCraftBukkitClass(craftClass)).getMethodByName(methodName).getReturnType();
        return setMinecraftClass(nmsClass, result);
    }
    
    public static Class<?> getPacketClass() {
        return getMinecraftClass("network.protocol.Packet", "Packet");
    }
    
    public static Class<?> getByteBufClass() {
        return getClass("io.netty.buffer.ByteBuf");
    }
    
    public static Class<?> getEnumProtocolClass() {
        return getMinecraftClass("network.EnumProtocol", "network.ConnectionProtocol", "EnumProtocol");
    }
    
    public static Class<?> getIChatBaseComponentClass() {
        return getMinecraftClass("network.chat.IChatBaseComponent", "network.chat.IChatbaseComponent", "network.chat.Component", "IChatBaseComponent");
    }
    
    public static Optional<Class<?>> getPackedBundlePacketClass() {
        return getOptionalNMS("network.protocol.game.ClientboundBundlePacket", "ClientboundBundlePacket");
    }
    
    public static boolean isBundlePacket(final Class<?> packetClass) {
        return Optionals.Equals(getPackedBundlePacketClass(), packetClass);
    }
    
    public static boolean isBundleDelimiter(final Class<?> packetClass) {
        final Class<?> bundleDelimiterClass = getBundleDelimiterClass().orElse(null);
        return bundleDelimiterClass != null && (packetClass.equals(bundleDelimiterClass) || bundleDelimiterClass.isAssignableFrom(packetClass));
    }
    
    public static Optional<Class<?>> getBundleDelimiterClass() {
        return getOptionalNMS("network.protocol.BundleDelimiterPacket", "BundleDelimiterPacket");
    }
    
    public static Class<?> getIChatBaseComponentArrayClass() {
        return getArrayClass(getIChatBaseComponentClass());
    }
    
    public static Class<?> getChatComponentTextClass() {
        return getMinecraftClass("network.chat.ChatComponentText", "network.chat.TextComponent", "ChatComponentText");
    }
    
    public static Class<?> getChatSerializerClass() {
        return getMinecraftClass("network.chat.IChatBaseComponent$ChatSerializer", "network.chat.Component$Serializer", "IChatBaseComponent$ChatSerializer");
    }
    
    public static Class<?> getStyleSerializerClass() {
        return getMinecraftClass("network.chat.Style$Serializer", "network.chat.ChatModifier$ChatModifierSerializer", "ChatModifier$ChatModifierSerializer");
    }
    
    public static Class<?> getServerPingClass() {
        return getMinecraftClass("network.protocol.status.ServerPing", "network.protocol.status.ServerStatus", "ServerPing");
    }
    
    public static Class<?> getServerPingServerDataClass() {
        return getMinecraftClass("network.protocol.status.ServerPing$ServerData", "network.protocol.status.ServerStatus$Version", "ServerPing$ServerData");
    }
    
    public static Class<?> getServerPingPlayerSampleClass() {
        return getMinecraftClass("network.protocol.status.ServerPing$ServerPingPlayerSample", "network.protocol.status.ServerStatus$Players", "ServerPing$ServerPingPlayerSample");
    }
    
    public static Class<?> getMinecraftServerClass() {
        try {
            return getMinecraftClass("server.MinecraftServer", "MinecraftServer");
        }
        catch (final RuntimeException e) {
            resetCacheForNMSClass("server.MinecraftServer");
            useFallbackServer();
            return getMinecraftClass("server.MinecraftServer");
        }
    }
    
    public static Class<?> getStatisticClass() {
        return getMinecraftClass("stats.Statistic", "stats.Stat", "Statistic");
    }
    
    public static Class<?> getStatisticListClass() {
        return getMinecraftClass("stats.StatisticList", "stats.Stats", "StatisticList");
    }
    
    public static Class<?> getPlayerListClass() {
        try {
            return getMinecraftClass("server.players.PlayerList", "PlayerList");
        }
        catch (final RuntimeException e) {
            resetCacheForNMSClass("server.players.PlayerList");
            useFallbackServer();
            return getMinecraftClass("server.players.PlayerList");
        }
    }
    
    public static Class<?> getPlayerConnectionClass() {
        return getMinecraftClass("server.network.PlayerConnection", "server.network.ServerGamePacketListenerImpl", "PlayerConnection");
    }
    
    public static Class<?> getNetworkManagerClass() {
        return getMinecraftClass("network.NetworkManager", "network.Connection", "NetworkManager");
    }
    
    public static Class<?> getItemStackClass() {
        try {
            return getMinecraftClass("world.item.ItemStack", "ItemStack");
        }
        catch (final RuntimeException e) {
            return setMinecraftClass("world.item.ItemStack", FuzzyReflection.fromClass(getCraftItemStackClass(), true).getFieldByName("handle").getType());
        }
    }
    
    public static Class<?> getBlockClass() {
        return getMinecraftClass("world.level.block.Block", "Block");
    }
    
    public static Class<?> getItemClass() {
        return getNullableNMS("world.item.Item", "Item");
    }
    
    public static Class<?> getFluidTypeClass() {
        return getNullableNMS("world.level.material.FluidType", "world.level.material.Fluid", "FluidType");
    }
    
    public static Class<?> getParticleTypeClass() {
        return getNullableNMS("core.particles.ParticleType", "core.particles.SimpleParticleType", "ParticleType");
    }
    
    public static Class<?> getParticleClass() {
        return getNullableNMS("core.particles.Particle", new String[0]);
    }
    
    public static Class<?> getWorldTypeClass() {
        return getMinecraftClass("WorldType");
    }
    
    public static Class<?> getDataWatcherClass() {
        return getMinecraftClass("network.syncher.DataWatcher", "network.syncher.SynchedEntityData", "DataWatcher");
    }
    
    public static Class<?> getBlockPositionClass() {
        return getMinecraftClass("core.BlockPosition", "core.BlockPos", "BlockPosition");
    }
    
    public static Class<?> getVec3DClass() {
        return getMinecraftClass("world.phys.Vec3D", "world.phys.Vec3", "Vec3D");
    }
    
    public static Class<?> getChunkCoordIntPair() {
        return getMinecraftClass("world.level.ChunkCoordIntPair", "world.level.ChunkPos", "ChunkCoordIntPair");
    }
    
    public static Class<?> getDataWatcherItemClass() {
        return getMinecraftClass("network.syncher.DataWatcher$Item", "network.syncher.SynchedEntityData$DataItem", "DataWatcher$Item", "DataWatcher$WatchableObject");
    }
    
    public static Class<?> getDataWatcherObjectClass() {
        return getNullableNMS("network.syncher.DataWatcherObject", "network.syncher.EntityDataAccessor", "DataWatcherObject");
    }
    
    public static boolean watcherObjectExists() {
        if (MinecraftReflection.cachedWatcherObject == null) {
            MinecraftReflection.cachedWatcherObject = (getDataWatcherObjectClass() != null);
        }
        return MinecraftReflection.cachedWatcherObject;
    }
    
    public static Class<?> getDataWatcherSerializerClass() {
        return getNullableNMS("network.syncher.DataWatcherSerializer", "network.syncher.EntityDataSerializer", "DataWatcherSerializer");
    }
    
    public static Class<?> getDataWatcherRegistryClass() {
        return getMinecraftClass("network.syncher.DataWatcherRegistry", "network.syncher.EntityDataSerializers", "DataWatcherRegistry");
    }
    
    public static Class<?> getMinecraftKeyClass() {
        return getMinecraftClass("resources.MinecraftKey", "resources.ResourceLocation", "MinecraftKey");
    }
    
    public static Class<?> getMobEffectListClass() {
        return getMinecraftClass("world.effect.MobEffectList", "MobEffectList", "world.effect.MobEffect");
    }
    
    public static Class<?> getSoundEffectClass() {
        return getNullableNMS("sounds.SoundEffect", "sounds.SoundEvent", "SoundEffect");
    }
    
    public static Class<?> getServerConnectionClass() {
        return getMinecraftClass("server.network.ServerConnection", "server.network.ServerConnectionListener", "ServerConnection");
    }
    
    public static Class<?> getNBTBaseClass() {
        return getMinecraftClass("nbt.NBTBase", "nbt.Tag", "NBTBase");
    }
    
    public static Class<?> getNBTReadLimiterClass() {
        return getMinecraftClass("nbt.NBTReadLimiter", "nbt.NbtAccounter", "NBTReadLimiter");
    }
    
    public static Class<?> getNBTCompoundClass() {
        return getMinecraftClass("nbt.NBTTagCompound", "nbt.CompoundTag", "NBTTagCompound");
    }
    
    public static Class<?> getEntityTrackerClass() {
        return getMinecraftClass("server.level.PlayerChunkMap$EntityTracker", "server.level.ChunkMap$TrackedEntity", "EntityTracker");
    }
    
    public static Class<?> getAttributeSnapshotClass() {
        return getMinecraftClass("network.protocol.game.PacketPlayOutUpdateAttributes$AttributeSnapshot", "network.protocol.game.ClientboundUpdateAttributesPacket$AttributeSnapshot", "AttributeSnapshot", "PacketPlayOutUpdateAttributes$AttributeSnapshot");
    }
    
    public static Class<?> getIntHashMapClass() {
        return getNullableNMS("IntHashMap", new String[0]);
    }
    
    public static Class<?> getAttributeModifierClass() {
        return getMinecraftClass("world.entity.ai.attributes.AttributeModifier", "AttributeModifier");
    }
    
    public static Class<?> getMobEffectClass() {
        return getMinecraftClass("world.effect.MobEffect", "world.effect.MobEffectInstance", "MobEffect");
    }
    
    public static Class<?> getPacketDataSerializerClass() {
        return getMinecraftClass("network.PacketDataSerializer", "network.FriendlyByteBuf", "PacketDataSerializer");
    }
    
    public static Class<?> getNbtCompressedStreamToolsClass() {
        return getMinecraftClass("nbt.NBTCompressedStreamTools", "nbt.NbtIo", "NBTCompressedStreamTools");
    }
    
    public static Class<?> getTileEntityClass() {
        return getMinecraftClass("world.level.block.entity.TileEntity", "world.level.block.entity.BlockEntity", "TileEntity");
    }
    
    public static Optional<Class<?>> getTeamParametersClass() {
        final Optional<Class<?>> clazz = getOptionalNMS("network.protocol.game.ClientboundSetPlayerTeamPacket$Parameters", "network.protocol.game.PacketPlayOutScoreboardTeam$b");
        if (!clazz.isPresent()) {
            try {
                final Class<?> clazz2 = PacketType.Play.Server.SCOREBOARD_TEAM.getPacketClass().getClasses()[0];
                setMinecraftClass("network.protocol.game.ClientboundSetPlayerTeamPacket$Parameters", clazz2);
                return Optional.of(clazz2);
            }
            catch (final Exception ex) {}
        }
        return clazz;
    }
    
    public static Class<?> getComponentStyleClass() {
        return getMinecraftClass("network.chat.Style", "network.chat.ChatModifier", "ChatModifier");
    }
    
    public static Optional<Class<?>> getNumberFormatClass() {
        return getOptionalNMS("network.chat.numbers.NumberFormat", new String[0]);
    }
    
    public static Optional<Class<?>> getBlankFormatClass() {
        return getOptionalNMS("network.chat.numbers.BlankFormat", new String[0]);
    }
    
    public static Optional<Class<?>> getFixedFormatClass() {
        return getOptionalNMS("network.chat.numbers.FixedFormat", new String[0]);
    }
    
    public static Optional<Class<?>> getStyledFormatClass() {
        return getOptionalNMS("network.chat.numbers.StyledFormat", new String[0]);
    }
    
    public static Class<?> getMinecraftGsonClass() {
        return getMinecraftLibraryClass("com.google.gson.Gson");
    }
    
    public static Class<?> getItemStackArrayClass() {
        if (MinecraftReflection.itemStackArrayClass == null) {
            MinecraftReflection.itemStackArrayClass = getArrayClass(getItemStackClass());
        }
        return MinecraftReflection.itemStackArrayClass;
    }
    
    public static Class<?> getArrayClass(final Class<?> componentType) {
        return Array.newInstance(componentType, 0).getClass();
    }
    
    public static Class<?> getCraftItemStackClass() {
        return getCraftBukkitClass("inventory.CraftItemStack");
    }
    
    public static Class<?> getCraftPlayerClass() {
        return getCraftBukkitClass("entity.CraftPlayer");
    }
    
    public static Class<?> getCraftWorldClass() {
        return getCraftBukkitClass("CraftWorld");
    }
    
    public static Class<?> getCraftEntityClass() {
        return getCraftBukkitClass("entity.CraftEntity");
    }
    
    public static Class<?> getCraftMessageClass() {
        return getCraftBukkitClass("util.CraftChatMessage");
    }
    
    public static Class<?> getPlayerInfoDataClass() {
        try {
            return getMinecraftClass("network.protocol.game.ClientboundPlayerInfoUpdatePacket$Entry", "network.protocol.game.PacketPlayOutPlayerInfo$PlayerInfoData", "network.protocol.game.ClientboundPlayerInfoPacket$PlayerUpdate", "PacketPlayOutPlayerInfo$PlayerInfoData", "PlayerInfoData");
        }
        catch (final Exception ignored) {
            return setMinecraftClass("network.protocol.game.ClientboundPlayerInfoUpdatePacket$Entry", PacketType.Play.Server.PLAYER_INFO.getPacketClass().getClasses()[0]);
        }
    }
    
    static Class<?> getOrInferMinecraftClass(final String className, final Supplier<Class<?>> supplier, final String... aliases) {
        return getOptionalNMS(className, aliases).orElseGet(() -> {
            final Class<?> clazz = supplier.get();
            return setMinecraftClass(className, clazz);
        });
    }
    
    public static Class<?> getEnumEntityUseActionClass() {
        return getOrInferMinecraftClass("ServerboundInteractPacket.Action", () -> {
            final Class<?> packetClass = PacketType.Play.Client.USE_ENTITY.getPacketClass();
            final FuzzyReflection fuzzyReflection = FuzzyReflection.fromClass(packetClass, true);
            final Field field = fuzzyReflection.getField(FuzzyFieldContract.newBuilder().banModifier(8).typeDerivedOf(Object.class).build());
            if (field != null) {
                return field.getType();
            }
            else {
                try {
                    return fuzzyReflection.getFieldByType("^.*(EnumEntityUseAction)").getType();
                }
                catch (final IllegalArgumentException ignored) {
                    return fuzzyReflection.getFieldByType("^.*(Action)").getType();
                }
            }
        }, new String[0]);
    }
    
    public static MethodAccessor getEntityUseActionEnumMethodAccessor() {
        final FuzzyReflection fuzzy = FuzzyReflection.fromClass(getEnumEntityUseActionClass(), true);
        return Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().returnTypeExact(EnumWrappers.getEntityUseActionClass()).build()));
    }
    
    public static FieldAccessor getHandEntityUseActionEnumFieldAccessor(final Object enumEntityUseAction) {
        final FuzzyReflection fuzzy = FuzzyReflection.fromObject(enumEntityUseAction, true);
        return Accessors.getFieldAccessor(fuzzy.getField(FuzzyFieldContract.newBuilder().typeExact(EnumWrappers.getHandClass()).build()));
    }
    
    public static FieldAccessor getVec3EntityUseActionEnumFieldAccessor(final Object enumEntityUseAction) {
        final FuzzyReflection fuzzy = FuzzyReflection.fromObject(enumEntityUseAction, true);
        return Accessors.getFieldAccessor(fuzzy.getField(FuzzyFieldContract.newBuilder().typeExact(getVec3DClass()).build()));
    }
    
    public static boolean isPlayerInfoData(final Object obj) {
        return is(getPlayerInfoDataClass(), obj);
    }
    
    public static Class<?> getIBlockDataClass() {
        return getMinecraftClass("world.level.block.state.IBlockData", "world.level.block.state.BlockState", "IBlockData");
    }
    
    public static Class<?> getMultiBlockChangeInfoClass() {
        return getMinecraftClass("MultiBlockChangeInfo", "PacketPlayOutMultiBlockChange$MultiBlockChangeInfo");
    }
    
    public static Class<?> getMultiBlockChangeInfoArrayClass() {
        return getArrayClass(getMultiBlockChangeInfoClass());
    }
    
    public static Class<?> getGameStateClass() {
        final Class<?> packetClass = PacketType.Play.Server.GAME_STATE_CHANGE.getPacketClass();
        return packetClass.getClasses()[0];
    }
    
    public static boolean signUpdateExists() {
        return getNullableNMS("PacketPlayOutUpdateSign", new String[0]) != null;
    }
    
    public static Class<?> getNonNullListClass() {
        return getMinecraftClass("core.NonNullList", "NonNullList");
    }
    
    public static MethodAccessor getNonNullListCreateAccessor() {
        try {
            final Class<?> nonNullListType = getNonNullListClass();
            final Method method = FuzzyReflection.fromClass(nonNullListType).getMethod(FuzzyMethodContract.newBuilder().returnTypeExact(nonNullListType).requireModifier(8).parameterCount(0).build());
            return Accessors.getMethodAccessor(method);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Class<?> getCraftSoundClass() {
        return getCraftBukkitClass("CraftSound");
    }
    
    public static Class<?> getSectionPositionClass() {
        return getMinecraftClass("core.SectionPosition", "core.SectionPos", "SectionPosition");
    }
    
    public static ItemStack getBukkitItemStack(final Object generic) {
        if (generic == null) {
            return new ItemStack(Material.AIR);
        }
        if (generic instanceof ItemStack) {
            final ItemStack bukkit = (ItemStack)generic;
            if (is(getCraftItemStackClass(), generic)) {
                return bukkit;
            }
            final Object nmsStack = getMinecraftItemStack(bukkit);
            return getBukkitItemStack(nmsStack);
        }
        else {
            if (!is(getItemStackClass(), generic)) {
                throw new IllegalArgumentException(generic + " is not an ItemStack!");
            }
            try {
                if (MinecraftReflection.nullEnforced == null) {
                    MinecraftReflection.isEmpty = Accessors.getMethodAccessor(getItemStackClass().getMethod("isEmpty", (Class<?>[])new Class[0]));
                    MinecraftReflection.nullEnforced = true;
                }
                if (MinecraftReflection.nullEnforced && (boolean)MinecraftReflection.isEmpty.invoke(generic, new Object[0])) {
                    return new ItemStack(Material.AIR);
                }
            }
            catch (final ReflectiveOperationException ex) {
                MinecraftReflection.nullEnforced = false;
            }
            if (MinecraftReflection.asCraftMirror == null) {
                try {
                    final Method asMirrorMethod = getCraftItemStackClass().getMethod("asCraftMirror", getItemStackClass());
                    MinecraftReflection.asCraftMirror = Accessors.getMethodAccessor(asMirrorMethod);
                }
                catch (final ReflectiveOperationException ex) {
                    throw new RuntimeException("Failed to obtain CraftItemStack.asCraftMirror", ex);
                }
            }
            try {
                return (ItemStack)MinecraftReflection.asCraftMirror.invoke(MinecraftReflection.nullEnforced, generic);
            }
            catch (final IllegalStateException ex2) {
                throw new RuntimeException("Failed to obtain craft mirror of " + generic, ex2);
            }
        }
    }
    
    public static Object getMinecraftItemStack(final ItemStack specific) {
        if (MinecraftReflection.asNMSCopy == null) {
            try {
                final Method asNmsCopyMethod = getCraftItemStackClass().getMethod("asNMSCopy", ItemStack.class);
                MinecraftReflection.asNMSCopy = Accessors.getMethodAccessor(asNmsCopyMethod);
            }
            catch (final ReflectiveOperationException ex) {
                throw new RuntimeException("Failed to obtain CraftItemStack.asNMSCopy", ex);
            }
        }
        if (is(getCraftItemStackClass(), specific)) {
            final Object unwrapped = BukkitUnwrapper.getInstance().unwrapItem(specific);
            if (unwrapped != null) {
                return unwrapped;
            }
            if (MinecraftReflection.itemStackAir == null) {
                MinecraftReflection.itemStackAir = getMinecraftItemStack(new ItemStack(Material.AIR));
            }
            return MinecraftReflection.itemStackAir;
        }
        else {
            try {
                return MinecraftReflection.asNMSCopy.invoke(null, specific);
            }
            catch (final IllegalStateException ex2) {
                throw new RuntimeException("Failed to make NMS copy of " + specific, ex2);
            }
        }
    }
    
    private static Class<?> getClass(final String className) {
        return getClassSource().loadClass(className).orElseThrow(() -> {
            new RuntimeException("Cannot find class " + className);
            return;
        });
    }
    
    public static Class<?> getCraftBukkitClass(final String className) {
        if (MinecraftReflection.craftbukkitPackage == null) {
            MinecraftReflection.craftbukkitPackage = new CachedPackage(getCraftBukkitPackage(), getClassSource());
        }
        return MinecraftReflection.craftbukkitPackage.getPackageClass(className, new String[0]).orElseThrow(() -> {
            new RuntimeException("Failed to find CraftBukkit class: " + className);
            return;
        });
    }
    
    public static Class<?> getMinecraftClass(final String className) {
        if (MinecraftReflection.minecraftPackage == null) {
            MinecraftReflection.minecraftPackage = new CachedPackage(getMinecraftPackage(), getClassSource());
        }
        return MinecraftReflection.minecraftPackage.getPackageClass(className, new String[0]).orElseThrow(() -> {
            new RuntimeException("Failed to find NMS class: " + className);
            return;
        });
    }
    
    public static Optional<Class<?>> getOptionalNMS(final String className, final String... aliases) {
        if (MinecraftReflection.minecraftPackage == null) {
            MinecraftReflection.minecraftPackage = new CachedPackage(getMinecraftPackage(), getClassSource());
        }
        return MinecraftReflection.minecraftPackage.getPackageClass(className, aliases);
    }
    
    public static Class<?> getNullableNMS(final String className, final String... aliases) {
        return getOptionalNMS(className, aliases).orElse(null);
    }
    
    private static void resetCacheForNMSClass(final String className) {
        if (MinecraftReflection.minecraftPackage == null) {
            MinecraftReflection.minecraftPackage = new CachedPackage(getMinecraftPackage(), getClassSource());
        }
        MinecraftReflection.minecraftPackage.removePackageClass(className);
    }
    
    private static Class<?> setMinecraftClass(final String className, final Class<?> clazz) {
        if (MinecraftReflection.minecraftPackage == null) {
            MinecraftReflection.minecraftPackage = new CachedPackage(getMinecraftPackage(), getClassSource());
        }
        MinecraftReflection.minecraftPackage.setPackageClass(className, clazz);
        return clazz;
    }
    
    private static ClassSource getClassSource() {
        return MinecraftReflection.CLASS_SOURCE;
    }
    
    public static Class<?> getMinecraftClass(final String className, final String... aliases) {
        return getOptionalNMS(className, aliases).orElseThrow(() -> {
            new RuntimeException(String.format("Unable to find %s (%s)", className, String.join(", ", (CharSequence[])aliases)));
            return;
        });
    }
    
    public static Class<?> getMinecraftLibraryClass(final String className) {
        if (MinecraftReflection.libraryPackage == null) {
            MinecraftReflection.libraryPackage = new CachedPackage("", getClassSource());
        }
        return MinecraftReflection.libraryPackage.getPackageClass(className, new String[0]).orElseThrow(() -> {
            new RuntimeException("Failed to find class: " + className);
            return;
        });
    }
    
    public static Optional<Class<?>> getOptionalLibraryClass(final String className) {
        if (MinecraftReflection.libraryPackage == null) {
            MinecraftReflection.libraryPackage = new CachedPackage("", getClassSource());
        }
        return MinecraftReflection.libraryPackage.getPackageClass(className, new String[0]);
    }
    
    private static Class<?> setMinecraftLibraryClass(final String className, final Class<?> clazz) {
        if (MinecraftReflection.libraryPackage == null) {
            MinecraftReflection.libraryPackage = new CachedPackage("", getClassSource());
        }
        MinecraftReflection.libraryPackage.setPackageClass(className, clazz);
        return clazz;
    }
    
    public static String getNetworkManagerName() {
        return getNetworkManagerClass().getSimpleName();
    }
    
    public static Object getPacketDataSerializer(final Object buffer) {
        try {
            return MinecraftMethods.getFriendlyBufBufConstructor().apply((ByteBuf)buffer);
        }
        catch (final Exception e) {
            throw new RuntimeException("Cannot construct packet serializer.", e);
        }
    }
    
    public static Object createPacketDataSerializer(int initialSize) {
        if (initialSize <= 0) {
            initialSize = 256;
        }
        final Object buffer = Unpooled.buffer(initialSize);
        return getPacketDataSerializer(buffer);
    }
    
    public static Class<?> getNbtTagTypes() {
        return getMinecraftClass("nbt.NBTTagTypes", "nbt.TagTypes", "NBTTagTypes");
    }
    
    public static Class<?> getChatDeserializer() {
        return getMinecraftClass("util.ChatDeserializer", "util.GsonHelper", "ChatDeserializer");
    }
    
    public static Class<?> getChatMutableComponentClass() {
        return getMinecraftClass("network.chat.IChatMutableComponent", "network.chat.MutableComponent");
    }
    
    public static Class<?> getDimensionManager() {
        return getMinecraftClass("world.level.dimension.DimensionManager", "world.level.dimension.DimensionType", "DimensionManager");
    }
    
    public static Class<?> getMerchantRecipeList() {
        return getMinecraftClass("world.item.trading.MerchantRecipeList", "world.item.trading.MerchantOffers", "MerchantRecipeList");
    }
    
    public static Class<?> getResourceKey() {
        return getMinecraftClass("resources.ResourceKey", "ResourceKey");
    }
    
    public static Class<?> getEntityTypes() {
        return getMinecraftClass("world.entity.EntityTypes", "world.entity.EntityType", "EntityTypes");
    }
    
    public static Class<?> getParticleParam() {
        return getMinecraftClass("core.particles.ParticleParam", "core.particles.ParticleOptions", "ParticleParam");
    }
    
    public static Class<?> getSectionPosition() {
        return getMinecraftClass("core.SectionPosition", "core.SectionPos", "SectionPosition");
    }
    
    public static Class<?> getChunkProviderServer() {
        return getMinecraftClass("server.level.ChunkProviderServer", "server.level.ServerChunkCache", "ChunkProviderServer");
    }
    
    public static Class<?> getPlayerChunkMap() {
        return getMinecraftClass("server.level.PlayerChunkMap", "server.level.ChunkMap", "PlayerChunkMap");
    }
    
    public static Class<?> getIRegistry() {
        return getNullableNMS("core.IRegistry", "core.Registry", "IRegistry");
    }
    
    public static Class<?> getBuiltInRegistries() {
        return getNullableNMS("core.registries.BuiltInRegistries", new String[0]);
    }
    
    public static Class<?> getAttributeBase() {
        return getMinecraftClass("world.entity.ai.attributes.AttributeBase", "world.entity.ai.attributes.Attribute", "AttributeBase");
    }
    
    public static Class<?> getProfilePublicKeyClass() {
        return getMinecraftClass("world.entity.player.ProfilePublicKey");
    }
    
    public static Class<?> getMessageSignatureClass() {
        return getMinecraftClass("network.chat.MessageSignature");
    }
    
    public static Class<?> getSaltedSignatureClass() {
        try {
            return getMinecraftClass("SaltedSignature");
        }
        catch (final RuntimeException runtimeException) {
            final Class<?> minecraftEncryption = getMinecraftClass("util.MinecraftEncryption", "util.Crypt", "MinecraftEncryption");
            final FuzzyMethodContract constructorContract = FuzzyMethodContract.newBuilder().parameterCount(2).parameterExactType(Long.TYPE, 0).parameterExactType(byte[].class, 1).build();
            for (final Class<?> subclass : minecraftEncryption.getClasses()) {
                final FuzzyReflection fuzzyReflection = FuzzyReflection.fromClass(subclass, true);
                final List<Constructor<?>> constructors = fuzzyReflection.getConstructorList(constructorContract);
                if (!constructors.isEmpty()) {
                    return setMinecraftClass("SaltedSignature", subclass);
                }
            }
            final Class<?> messageSigClass = getMinecraftClass("network.chat.MessageSignature", "MessageSignature");
            final FuzzyClassContract signatureContract = FuzzyClassContract.newBuilder().constructor(FuzzyMethodContract.newBuilder().parameterCount(2).parameterSuperOf(Long.TYPE, 0).parameterSuperOf(byte[].class, 1).build()).build();
            final FuzzyFieldContract fuzzyFieldContract = FuzzyFieldContract.newBuilder().typeMatches(getMinecraftObjectMatcher().and(signatureContract)).build();
            final Class<?> signatureClass = FuzzyReflection.fromClass(messageSigClass, true).getField(fuzzyFieldContract).getType();
            return setMinecraftClass("SaltedSignature", signatureClass);
        }
    }
    
    public static Class<?> getProfilePublicKeyDataClass() {
        return getProfilePublicKeyClass().getClasses()[0];
    }
    
    public static Class<?> getRemoteChatSessionClass() {
        return getMinecraftClass("network.chat.RemoteChatSession");
    }
    
    public static Class<?> getRemoteChatSessionDataClass() {
        return getRemoteChatSessionClass().getClasses()[0];
    }
    
    public static Class<?> getFastUtilClass(final String className) {
        return getLibraryClass("it.unimi.dsi.fastutil." + className);
    }
    
    public static Class<?> getInt2ObjectMapClass() {
        return getFastUtilClass("ints.Int2ObjectMap");
    }
    
    public static Class<?> getIntArrayListClass() {
        return getFastUtilClass("ints.IntArrayList");
    }
    
    public static Class<?> getLibraryClass(final String classname) {
        try {
            return getMinecraftLibraryClass(classname);
        }
        catch (final RuntimeException ex) {
            try {
                final Class<?> clazz = getMinecraftLibraryClass("org.bukkit.craftbukkit.libs." + classname);
                setMinecraftLibraryClass(classname, clazz);
                return clazz;
            }
            catch (final Exception ignored) {
                throw ex;
            }
        }
    }
    
    private static void useFallbackServer() {
        final Constructor<?> selected = FuzzyReflection.fromClass(getCraftServer()).getConstructor(FuzzyMethodContract.newBuilder().parameterMatches(getMinecraftObjectMatcher(), 0).parameterCount(2).build());
        final Class<?>[] params = selected.getParameterTypes();
        setMinecraftClass("MinecraftServer", params[0]);
        setMinecraftClass("PlayerList", params[1]);
    }
    
    public static Class<?> getLevelChunkPacketDataClass() {
        return getNullableNMS("network.protocol.game.ClientboundLevelChunkPacketData", new String[0]);
    }
    
    public static Class<?> getLightUpdatePacketDataClass() {
        return getNullableNMS("network.protocol.game.ClientboundLightUpdatePacketData", new String[0]);
    }
    
    public static Class<?> getBlockEntityTypeClass() {
        return getMinecraftClass("world.level.block.entity.BlockEntityType", "world.level.block.entity.TileEntityTypes", "TileEntityTypes");
    }
    
    public static Class<?> getBlockEntityInfoClass() {
        try {
            return getMinecraftClass("BlockEntityInfo");
        }
        catch (final RuntimeException expected) {
            final Class<?> infoClass = (Class<?>)((ParameterizedType)FuzzyReflection.fromClass(getLevelChunkPacketDataClass(), true).getFieldListByType(List.class).get(0).getGenericType()).getActualTypeArguments()[0];
            setMinecraftClass("BlockEntityInfo", infoClass);
            return infoClass;
        }
    }
    
    public static Class<?> getDynamicOpsClass() {
        return getLibraryClass("com.mojang.serialization.DynamicOps");
    }
    
    public static Class<?> getJsonOpsClass() {
        return getLibraryClass("com.mojang.serialization.JsonOps");
    }
    
    public static Class<?> getNbtOpsClass() {
        return getMinecraftClass("nbt.DynamicOpsNBT", "nbt.NbtOps");
    }
    
    public static Class<?> getCodecClass() {
        return getLibraryClass("com.mojang.serialization.Codec");
    }
    
    public static Class<?> getHolderClass() {
        return getMinecraftClass("core.Holder");
    }
    
    public static Class<?> getCraftServer() {
        return getCraftBukkitClass("CraftServer");
    }
    
    public static Class<?> getHolderLookupProviderClass() {
        return getMinecraftClass("core.HolderLookup$a", "core.HolderLookup$Provider");
    }
    
    public static Class<?> getRegistryAccessClass() {
        return getMinecraftClass("core.IRegistryCustom", "core.RegistryAccess");
    }
    
    public static Class<?> getProtocolInfoClass() {
        return getMinecraftClass("network.ProtocolInfo");
    }
    
    public static Class<?> getProtocolInfoUnboundClass() {
        return getMinecraftClass("network.ProtocolInfo$a", "network.ProtocolInfo$Unbound");
    }
    
    public static Class<?> getPacketFlowClass() {
        return getMinecraftClass("network.protocol.EnumProtocolDirection", "network.protocol.PacketFlow");
    }
    
    public static Class<?> getStreamCodecClass() {
        return getMinecraftClass("network.codec.StreamCodec");
    }
    
    public static Optional<Class<?>> getRegistryFriendlyByteBufClass() {
        return getOptionalNMS("network.RegistryFriendlyByteBuf", new String[0]);
    }
    
    public static boolean isMojangMapped() {
        if (MinecraftReflection.isMojangMapped == null) {
            final String nmsWorldName = getWorldServerClass().getName();
            MinecraftReflection.isMojangMapped = nmsWorldName.contains("ServerLevel");
        }
        return MinecraftReflection.isMojangMapped;
    }
    
    static {
        CLASS_SOURCE = ClassSource.fromClassLoader();
        PACKAGE_VERSION_MATCHER = Pattern.compile(".*\\.(v\\d+_\\d+_\\w*\\d+)");
        BUKKIT_ENTITY_CACHE = new HashMap<Class<?>, MethodAccessor>();
        MinecraftReflection.DYNAMIC_PACKAGE_MATCHER = null;
        MinecraftReflection.MINECRAFT_PREFIX_PACKAGE = "net.minecraft.server";
        MinecraftReflection.MINECRAFT_FULL_PACKAGE = null;
        MinecraftReflection.CRAFTBUKKIT_PACKAGE = null;
        MinecraftReflection.itemStackAir = null;
        MinecraftReflection.nullEnforced = null;
        MinecraftReflection.asNMSCopy = null;
        MinecraftReflection.asCraftMirror = null;
        MinecraftReflection.isEmpty = null;
        MinecraftReflection.isMojangMapped = null;
    }
}
