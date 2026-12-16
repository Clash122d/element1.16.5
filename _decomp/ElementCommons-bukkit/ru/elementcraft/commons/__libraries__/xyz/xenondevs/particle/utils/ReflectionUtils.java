// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils;

import java.net.URISyntaxException;
import org.bukkit.Bukkit;
import java.util.zip.ZipEntry;
import java.io.IOException;
import java.io.InputStream;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.zip.ZipFile;
import org.bukkit.plugin.Plugin;
import java.lang.reflect.Field;

public final class ReflectionUtils
{
    private static final String NET_MINECRAFT_SERVER_PACKAGE_PATH;
    private static final String CRAFT_BUKKIT_PACKAGE_PATH;
    public static final double MINECRAFT_VERSION;
    private static final Class<?> PLUGIN_CLASS_LOADER_CLASS;
    private static final Field PLUGIN_CLASS_LOADER_PLUGIN_FIELD;
    public static final PlayerConnectionCache PLAYER_CONNECTION_CACHE;
    private static Plugin plugin;
    private static final ZipFile zipFile;
    
    public static Plugin getPlugin() {
        return ReflectionUtils.plugin;
    }
    
    public static void setPlugin(final Plugin plugin) {
        final boolean wasNull = ReflectionUtils.plugin == null;
        ReflectionUtils.plugin = plugin;
        if (wasNull) {
            ReflectionUtils.PLAYER_CONNECTION_CACHE.registerListener();
        }
    }
    
    public static Class<?> getClassSafe(final String path) {
        try {
            return Class.forName(path);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static String getNMSPath(final String path) {
        return getNetMinecraftServerPackagePath() + "." + path;
    }
    
    public static Class<?> getNMSClass(final String path) {
        return getClassSafe(getNMSPath(path));
    }
    
    public static String getCraftBukkitPath(final String path) {
        return getCraftBukkitPackagePath() + "." + path;
    }
    
    public static Class<?> getCraftBukkitClass(final String path) {
        return getClassSafe(getCraftBukkitPath(path));
    }
    
    public static Method getMethodOrNull(final Class targetClass, final String methodName, final Class<?>... parameterTypes) {
        try {
            return targetClass.getMethod(methodName, (Class[])parameterTypes);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Field getFieldOrNull(final Class targetClass, final String fieldName, final boolean declared) {
        try {
            return declared ? targetClass.getDeclaredField(fieldName) : targetClass.getField(fieldName);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Constructor getConstructorOrNull(final Class targetClass, final Class... parameterTypes) {
        try {
            return targetClass.getConstructor((Class[])parameterTypes);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static boolean existsClass(final String path) {
        try {
            Class.forName(path);
            return true;
        }
        catch (final Exception ignored) {
            return false;
        }
    }
    
    public static Object readField(final Class targetClass, final String fieldName, final Object object) {
        if (targetClass == null || fieldName == null) {
            return null;
        }
        return readField(getFieldOrNull(targetClass, fieldName, false), object);
    }
    
    public static <T> T readField(final Field field, final Object object) {
        if (field == null) {
            return null;
        }
        try {
            return (T)field.get(object);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Object readDeclaredField(final Class targetClass, final String fieldName, final Object object) {
        if (targetClass == null || fieldName == null) {
            return null;
        }
        return readDeclaredField(getFieldOrNull(targetClass, fieldName, true), object);
    }
    
    public static <T> T readDeclaredField(final Field field, final Object object) {
        if (field == null) {
            return null;
        }
        field.setAccessible(true);
        try {
            return (T)field.get(object);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static void writeDeclaredField(final Class targetClass, final String fieldName, final Object object, final Object value) {
        if (targetClass == null || fieldName == null) {
            return;
        }
        writeDeclaredField(getFieldOrNull(targetClass, fieldName, true), object, value);
    }
    
    public static void writeDeclaredField(final Field field, final Object object, final Object value) {
        if (field == null) {
            return;
        }
        field.setAccessible(true);
        try {
            field.set(object, value);
        }
        catch (final Exception ex) {}
    }
    
    public static void writeField(final Class targetClass, final String fieldName, final Object object, final Object value) {
        if (targetClass == null || fieldName == null) {
            return;
        }
        writeField(getFieldOrNull(targetClass, fieldName, false), object, value);
    }
    
    public static void writeField(final Field field, final Object object, final Object value) {
        if (field == null) {
            return;
        }
        try {
            field.set(object, value);
        }
        catch (final Exception ex) {}
    }
    
    public static String getNetMinecraftServerPackagePath() {
        return ReflectionUtils.NET_MINECRAFT_SERVER_PACKAGE_PATH;
    }
    
    public static String getCraftBukkitPackagePath() {
        return ReflectionUtils.CRAFT_BUKKIT_PACKAGE_PATH;
    }
    
    public static Object getMinecraftKey(final String key) {
        if (key == null) {
            return null;
        }
        try {
            return ParticleConstants.MINECRAFT_KEY_CONSTRUCTOR.newInstance(key);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Object createVector3fa(final float x, final float y, final float z) {
        try {
            return ParticleConstants.VECTOR_3FA_CONSTRUCTOR.newInstance(x, y, z);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Object createBlockPosition(final Location location) {
        try {
            return ParticleConstants.BLOCK_POSITION_CONSTRUCTOR.newInstance(location.getBlockX(), location.getBlockY(), location.getBlockZ());
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Object getEntityHandle(final Entity entity) {
        if (entity == null || !ParticleConstants.CRAFT_ENTITY_CLASS.isAssignableFrom(entity.getClass())) {
            return null;
        }
        try {
            return ParticleConstants.CRAFT_ENTITY_GET_HANDLE_METHOD.invoke(entity, new Object[0]);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Object getPlayerHandle(final Player player) {
        if (player == null || player.getClass() != ParticleConstants.CRAFT_PLAYER_CLASS) {
            return null;
        }
        try {
            return ParticleConstants.CRAFT_PLAYER_GET_HANDLE_METHOD.invoke(player, new Object[0]);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Object getPlayerConnection(final Player target) {
        try {
            return readField(ParticleConstants.ENTITY_PLAYER_PLAYER_CONNECTION_FIELD, getPlayerHandle(target));
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static void sendPacket(final Player player, final Object packet) {
        try {
            final Object connection = ReflectionUtils.PLAYER_CONNECTION_CACHE.getConnection(player);
            ParticleConstants.PLAYER_CONNECTION_SEND_PACKET_METHOD.invoke(connection, packet);
        }
        catch (final Exception ex) {}
    }
    
    public static InputStream getResourceStreamSafe(final String resource) {
        final ZipEntry entry = ReflectionUtils.zipFile.getEntry(resource);
        if (entry == null) {
            return null;
        }
        try {
            return ReflectionUtils.zipFile.getInputStream(entry);
        }
        catch (final IOException ex) {
            return null;
        }
    }
    
    static {
        PLUGIN_CLASS_LOADER_CLASS = getClassSafe("org.bukkit.plugin.java.PluginClassLoader");
        PLUGIN_CLASS_LOADER_PLUGIN_FIELD = getFieldOrNull(ReflectionUtils.PLUGIN_CLASS_LOADER_CLASS, "plugin", true);
        final String serverPath = Bukkit.getServer().getClass().getPackage().getName();
        final String version = serverPath.substring(serverPath.lastIndexOf(".") + 1);
        final String bukkitVersion = Bukkit.getBukkitVersion();
        final int dashIndex = bukkitVersion.indexOf("-");
        MINECRAFT_VERSION = Double.parseDouble(bukkitVersion.substring(2, (dashIndex > -1) ? bukkitVersion.indexOf("-") : bukkitVersion.length()));
        NET_MINECRAFT_SERVER_PACKAGE_PATH = "net.minecraft" + ((ReflectionUtils.MINECRAFT_VERSION < 17.0) ? (".server." + version) : "");
        CRAFT_BUKKIT_PACKAGE_PATH = "org.bukkit.craftbukkit." + version;
        ReflectionUtils.plugin = readDeclaredField(ReflectionUtils.PLUGIN_CLASS_LOADER_PLUGIN_FIELD, ReflectionUtils.class.getClassLoader());
        PLAYER_CONNECTION_CACHE = new PlayerConnectionCache();
        try {
            zipFile = new ZipFile(ReflectionUtils.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath());
        }
        catch (final IOException | URISyntaxException ex) {
            throw new IllegalStateException("Error while finding zip file", ex);
        }
    }
}
