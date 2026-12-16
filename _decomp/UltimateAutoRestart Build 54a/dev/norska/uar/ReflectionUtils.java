// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar;

import java.util.regex.Matcher;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.util.regex.Pattern;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.util.concurrent.Callable;
import org.bukkit.Bukkit;
import java.lang.invoke.MethodHandle;

public final class ReflectionUtils
{
    public static final String NMS_VERSION;
    public static final int MINOR_NUMBER;
    public static final int PATCH_NUMBER;
    public static final String CRAFTBUKKIT_PACKAGE;
    public static final String NMS_PACKAGE;
    private static final MethodHandle PLAYER_CONNECTION;
    private static final MethodHandle GET_HANDLE;
    private static final MethodHandle SEND_PACKET;
    
    public static String getVersionInformation() {
        return "(NMS: " + ReflectionUtils.NMS_VERSION + " | Minecraft: " + Bukkit.getVersion() + " | Bukkit: " + Bukkit.getBukkitVersion() + ')';
    }
    
    public static Integer getLatestPatchNumberOf(final int minorVersion) {
        if (minorVersion <= 0) {
            throw new IllegalArgumentException("Minor version must be positive: " + minorVersion);
        }
        final int[] patches = { 1, 5, 2, 7, 2, 4, 10, 8, 4, 2, 2, 2, 2, 4, 2, 5, 1, 2, 4, 0 };
        if (minorVersion > patches.length) {
            return null;
        }
        return patches[minorVersion - 1];
    }
    
    private ReflectionUtils() {
    }
    
    public static <T> VersionHandler<T> v(final int version, final T handle) {
        return new VersionHandler<T>(version, (Object)handle);
    }
    
    public static <T> CallableVersionHandler<T> v(final int version, final Callable<T> handle) {
        return new CallableVersionHandler<T>(version, (Callable)handle);
    }
    
    public static boolean supports(final int minorNumber) {
        return ReflectionUtils.MINOR_NUMBER >= minorNumber;
    }
    
    public static boolean supportsPatch(final int patchNumber) {
        return ReflectionUtils.PATCH_NUMBER >= patchNumber;
    }
    
    @Nullable
    public static Class<?> getNMSClass(@Nonnull final String newPackage, @Nonnull String name) {
        if (supports(17)) {
            name = newPackage + '.' + name;
        }
        return getNMSClass(name);
    }
    
    @Nullable
    public static Class<?> getNMSClass(@Nonnull final String name) {
        try {
            return Class.forName(ReflectionUtils.NMS_PACKAGE + name);
        }
        catch (final ClassNotFoundException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    @Nonnull
    public static CompletableFuture<Void> sendPacket(@Nonnull final Player player, @Nonnull final Object... packets) {
        return CompletableFuture.runAsync(() -> sendPacketSync(player, packets)).exceptionally(ex -> {
            ex.printStackTrace();
            return null;
        });
    }
    
    public static void sendPacketSync(@Nonnull final Player player, @Nonnull final Object... packets) {
        try {
            final Object handle = ReflectionUtils.GET_HANDLE.invoke(player);
            final Object connection = ReflectionUtils.PLAYER_CONNECTION.invoke(handle);
            if (connection != null) {
                for (final Object packet : packets) {
                    ReflectionUtils.SEND_PACKET.invoke(connection, packet);
                }
            }
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    @Nullable
    public static Object getHandle(@Nonnull final Player player) {
        Objects.requireNonNull(player, "Cannot get handle of null player");
        try {
            return ReflectionUtils.GET_HANDLE.invoke(player);
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }
    
    @Nullable
    public static Object getConnection(@Nonnull final Player player) {
        Objects.requireNonNull(player, "Cannot get connection of null player");
        try {
            final Object handle = ReflectionUtils.GET_HANDLE.invoke(player);
            return ReflectionUtils.PLAYER_CONNECTION.invoke(handle);
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }
    
    @Nullable
    public static Class<?> getCraftClass(@Nonnull final String name) {
        try {
            return Class.forName(ReflectionUtils.CRAFTBUKKIT_PACKAGE + name);
        }
        catch (final ClassNotFoundException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public static Class<?> getArrayClass(String clazz, final boolean nms) {
        clazz = "[L" + (nms ? ReflectionUtils.NMS_PACKAGE : ReflectionUtils.CRAFTBUKKIT_PACKAGE) + clazz + ';';
        try {
            return Class.forName(clazz);
        }
        catch (final ClassNotFoundException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public static Class<?> toArrayClass(final Class<?> clazz) {
        try {
            return Class.forName("[L" + clazz.getName() + ';');
        }
        catch (final ClassNotFoundException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    static {
        String found = null;
        for (final Package pack : Package.getPackages()) {
            final String name = pack.getName();
            if (name.startsWith("org.bukkit.craftbukkit.v")) {
                found = pack.getName().split("\\.")[3];
                try {
                    Class.forName("org.bukkit.craftbukkit." + found + ".entity.CraftPlayer");
                    break;
                }
                catch (final ClassNotFoundException e) {
                    found = null;
                }
            }
        }
        if (found == null) {
            throw new IllegalArgumentException("Failed to parse server version. Could not find any package starting with name: 'org.bukkit.craftbukkit.v'");
        }
        NMS_VERSION = found;
        final String[] split = ReflectionUtils.NMS_VERSION.substring(1).split("_");
        if (split.length < 1) {
            throw new IllegalStateException("Version number division error: " + Arrays.toString(split) + ' ' + getVersionInformation());
        }
        final String minorVer = split[1];
        try {
            MINOR_NUMBER = Integer.parseInt(minorVer);
            if (ReflectionUtils.MINOR_NUMBER < 0) {
                throw new IllegalStateException("Negative minor number? " + minorVer + ' ' + getVersionInformation());
            }
        }
        catch (final Throwable ex) {
            throw new RuntimeException("Failed to parse minor number: " + minorVer + ' ' + getVersionInformation(), ex);
        }
        final Matcher bukkitVer = Pattern.compile("^\\d+\\.\\d+\\.(\\d+)").matcher(Bukkit.getBukkitVersion());
        Label_0356: {
            if (bukkitVer.find()) {
                try {
                    PATCH_NUMBER = Integer.parseInt(bukkitVer.group(1));
                    break Label_0356;
                }
                catch (final Throwable ex2) {
                    throw new RuntimeException("Failed to parse minor number: " + bukkitVer + ' ' + getVersionInformation(), ex2);
                }
            }
            PATCH_NUMBER = 0;
        }
        CRAFTBUKKIT_PACKAGE = "org.bukkit.craftbukkit." + ReflectionUtils.NMS_VERSION + '.';
        NMS_PACKAGE = v(17, "net.minecraft.").orElse("net.minecraft.server." + ReflectionUtils.NMS_VERSION + '.');
        final Class<?> entityPlayer = getNMSClass("server.level", "EntityPlayer");
        final Class<?> craftPlayer = getCraftClass("entity.CraftPlayer");
        final Class<?> playerConnection = getNMSClass("server.network", "PlayerConnection");
        final MethodHandles.Lookup lookup = MethodHandles.lookup();
        MethodHandle sendPacket = null;
        MethodHandle getHandle = null;
        MethodHandle connection = null;
        try {
            connection = lookup.findGetter(entityPlayer, v(20, "c").v(17, "b").orElse("playerConnection"), playerConnection);
            getHandle = lookup.findVirtual(craftPlayer, "getHandle", MethodType.methodType(entityPlayer));
            sendPacket = lookup.findVirtual(playerConnection, v(18, "a").orElse("sendPacket"), MethodType.methodType(Void.TYPE, getNMSClass("network.protocol", "Packet")));
        }
        catch (final NoSuchMethodException | NoSuchFieldException | IllegalAccessException ex3) {
            ex3.printStackTrace();
        }
        PLAYER_CONNECTION = connection;
        SEND_PACKET = sendPacket;
        GET_HANDLE = getHandle;
    }
    
    public static final class VersionHandler<T>
    {
        private int version;
        private T handle;
        
        private VersionHandler(final int version, final T handle) {
            if (ReflectionUtils.supports(version)) {
                this.version = version;
                this.handle = handle;
            }
        }
        
        public VersionHandler<T> v(final int version, final T handle) {
            if (version == this.version) {
                throw new IllegalArgumentException("Cannot have duplicate version handles for version: " + version);
            }
            if (version > this.version && ReflectionUtils.supports(version)) {
                this.version = version;
                this.handle = handle;
            }
            return this;
        }
        
        public T orElse(final T handle) {
            return (this.version == 0) ? handle : this.handle;
        }
    }
    
    public static final class CallableVersionHandler<T>
    {
        private int version;
        private Callable<T> handle;
        
        private CallableVersionHandler(final int version, final Callable<T> handle) {
            if (ReflectionUtils.supports(version)) {
                this.version = version;
                this.handle = handle;
            }
        }
        
        public CallableVersionHandler<T> v(final int version, final Callable<T> handle) {
            if (version == this.version) {
                throw new IllegalArgumentException("Cannot have duplicate version handles for version: " + version);
            }
            if (version > this.version && ReflectionUtils.supports(version)) {
                this.version = version;
                this.handle = handle;
            }
            return this;
        }
        
        public T orElse(final Callable<T> handle) {
            try {
                return ((this.version == 0) ? handle : this.handle).call();
            }
            catch (final Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }
}
