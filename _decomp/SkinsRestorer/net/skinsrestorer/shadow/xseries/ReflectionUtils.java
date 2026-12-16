// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.xseries;

import java.util.regex.Matcher;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.util.regex.Pattern;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;
import net.skinsrestorer.shadow.javax.annotation.Nonnull;
import java.util.concurrent.Callable;
import org.bukkit.Bukkit;
import java.lang.invoke.MethodHandle;
import net.skinsrestorer.shadow.javax.annotation.Nullable;

public final class ReflectionUtils
{
    @Nullable
    public static final String NMS_VERSION;
    public static final int MAJOR_NUMBER;
    public static final int MINOR_NUMBER;
    public static final int PATCH_NUMBER;
    public static final String CRAFTBUKKIT_PACKAGE;
    public static final String NMS_PACKAGE;
    private static final MethodHandle PLAYER_CONNECTION;
    private static final MethodHandle GET_HANDLE;
    private static final MethodHandle SEND_PACKET;
    
    @Nullable
    public static String findNMSVersionString() {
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
        return found;
    }
    
    public static String getVersionInformation() {
        return "(NMS: " + ReflectionUtils.NMS_VERSION + " | Parsed: " + ReflectionUtils.MAJOR_NUMBER + '.' + ReflectionUtils.MINOR_NUMBER + '.' + ReflectionUtils.PATCH_NUMBER + " | Minecraft: " + Bukkit.getVersion() + " | Bukkit: " + Bukkit.getBukkitVersion() + ')';
    }
    
    public static Integer getLatestPatchNumberOf(final int minorVersion) {
        if (minorVersion <= 0) {
            throw new IllegalArgumentException("Minor version must be positive: " + minorVersion);
        }
        final int[] patches = { 1, 5, 2, 7, 2, 4, 10, 8, 4, 2, 2, 2, 2, 4, 2, 5, 1, 2, 4, 4 };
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
    
    public static <T> VersionHandler<T> v(final int version, final int patch, final T handle) {
        return new VersionHandler<T>(version, patch, (Object)handle);
    }
    
    public static <T> CallableVersionHandler<T> v(final int version, final Callable<T> handle) {
        return new CallableVersionHandler<T>(version, (Callable)handle);
    }
    
    public static boolean supports(final int minorNumber) {
        return ReflectionUtils.MINOR_NUMBER >= minorNumber;
    }
    
    public static boolean supports(final int minorNumber, final int patchNumber) {
        return (ReflectionUtils.MINOR_NUMBER == minorNumber) ? supportsPatch(patchNumber) : supports(minorNumber);
    }
    
    public static boolean supportsPatch(final int patchNumber) {
        return ReflectionUtils.PATCH_NUMBER >= patchNumber;
    }
    
    @Nonnull
    public static Class<?> getNMSClass(@Nullable final String packageName, @Nonnull String name) {
        if (packageName != null && supports(17)) {
            name = packageName + '.' + name;
        }
        try {
            return Class.forName(ReflectionUtils.NMS_PACKAGE + name);
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    @Nonnull
    public static Class<?> getNMSClass(@Nonnull final String name) {
        return getNMSClass(null, name);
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
    
    @Nonnull
    public static Class<?> getCraftClass(@Nonnull final String name) {
        try {
            return Class.forName(ReflectionUtils.CRAFTBUKKIT_PACKAGE + '.' + name);
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    @Nonnull
    public static Class<?> toArrayClass(final Class<?> clazz) {
        try {
            return Class.forName("[L" + clazz.getName() + ';');
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException("Cannot find array class for class: " + clazz, ex);
        }
    }
    
    static {
        NMS_VERSION = findNMSVersionString();
        final Matcher bukkitVer = Pattern.compile("^(?<major>\\d+)\\.(?<minor>\\d+)\\.(?<patch>\\d+)?").matcher(Bukkit.getBukkitVersion());
        if (bukkitVer.find()) {
            Label_0163: {
                try {
                    final String patch = bukkitVer.group("patch");
                    MAJOR_NUMBER = Integer.parseInt(bukkitVer.group("major"));
                    MINOR_NUMBER = Integer.parseInt(bukkitVer.group("minor"));
                    PATCH_NUMBER = Integer.parseInt((patch == null || patch.isEmpty()) ? "0" : patch);
                    break Label_0163;
                }
                catch (final Throwable ex) {
                    throw new RuntimeException("Failed to parse minor number: " + bukkitVer + ' ' + getVersionInformation(), ex);
                }
                throw new IllegalStateException("Cannot parse server version: \"" + Bukkit.getBukkitVersion() + '\"');
            }
            CRAFTBUKKIT_PACKAGE = Bukkit.getServer().getClass().getPackage().getName();
            NMS_PACKAGE = v(17, "net.minecraft.").orElse("net.minecraft.server." + ReflectionUtils.NMS_VERSION + '.');
            final Class<?> entityPlayer = getNMSClass("server.level", "EntityPlayer");
            final Class<?> craftPlayer = getCraftClass("entity.CraftPlayer");
            final Class<?> playerConnection = getNMSClass("server.network", "PlayerConnection");
            Class<?> playerCommonConnection;
            if (supports(20) && supportsPatch(2)) {
                playerCommonConnection = getNMSClass("server.network", "ServerCommonPacketListenerImpl");
            }
            else {
                playerCommonConnection = playerConnection;
            }
            final MethodHandles.Lookup lookup = MethodHandles.lookup();
            MethodHandle sendPacket = null;
            MethodHandle getHandle = null;
            MethodHandle connection = null;
            try {
                connection = lookup.findGetter(entityPlayer, v(20, "c").v(17, "b").orElse("playerConnection"), playerConnection);
                getHandle = lookup.findVirtual(craftPlayer, "getHandle", MethodType.methodType(entityPlayer));
                sendPacket = lookup.findVirtual(playerCommonConnection, v(20, 2, "b").v(18, "a").orElse("sendPacket"), MethodType.methodType(Void.TYPE, getNMSClass("network.protocol", "Packet")));
            }
            catch (final NoSuchMethodException | NoSuchFieldException | IllegalAccessException ex2) {
                ex2.printStackTrace();
            }
            PLAYER_CONNECTION = connection;
            SEND_PACKET = sendPacket;
            GET_HANDLE = getHandle;
            return;
        }
        throw new IllegalStateException("Cannot parse server version: \"" + Bukkit.getBukkitVersion() + '\"');
    }
    
    public static final class VersionHandler<T>
    {
        private int version;
        private int patch;
        private T handle;
        
        private VersionHandler(final int version, final T handle) {
            this(version, 0, handle);
        }
        
        private VersionHandler(final int version, final int patch, final T handle) {
            if (ReflectionUtils.supports(version) && ReflectionUtils.supportsPatch(patch)) {
                this.version = version;
                this.patch = patch;
                this.handle = handle;
            }
        }
        
        public VersionHandler<T> v(final int version, final T handle) {
            return this.v(version, 0, handle);
        }
        
        public VersionHandler<T> v(final int version, final int patch, final T handle) {
            if (version == this.version && patch == this.patch) {
                throw new IllegalArgumentException("Cannot have duplicate version handles for version: " + version + '.' + patch);
            }
            if (version > this.version && ReflectionUtils.supports(version) && patch >= this.patch && ReflectionUtils.supportsPatch(patch)) {
                this.version = version;
                this.patch = patch;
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
