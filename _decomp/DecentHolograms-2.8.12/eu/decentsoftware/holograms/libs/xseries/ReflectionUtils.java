// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.lang.invoke.MethodType;
import java.util.function.Function;
import java.util.Collection;
import java.util.Arrays;
import java.lang.reflect.Member;
import java.lang.reflect.AccessibleObject;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.ApiStatus;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;
import javax.annotation.Nonnull;
import java.util.concurrent.Callable;
import org.bukkit.Bukkit;
import java.lang.invoke.MethodHandle;
import javax.annotation.Nullable;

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
        final int[] patches = { 1, 5, 2, 7, 2, 4, 10, 8, 4, 2, 2, 2, 2, 4, 2, 5, 1, 2, 4, 6 };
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
    
    public static <T> VersionHandler<T> v(final int version, final Callable<T> handle) {
        return new VersionHandler<T>(version, (Callable)handle);
    }
    
    public static <T> VersionHandler<T> v(final int version, final int patch, final Callable<T> handle) {
        return new VersionHandler<T>(version, patch, (Callable)handle);
    }
    
    public static boolean supports(final int minorNumber) {
        return ReflectionUtils.MINOR_NUMBER >= minorNumber;
    }
    
    public static boolean supports(final int minorNumber, final int patchNumber) {
        return (ReflectionUtils.MINOR_NUMBER == minorNumber) ? (ReflectionUtils.PATCH_NUMBER >= patchNumber) : supports(minorNumber);
    }
    
    @Deprecated
    public static boolean supportsPatch(final int patchNumber) {
        return ReflectionUtils.PATCH_NUMBER >= patchNumber;
    }
    
    @Nonnull
    public static Class<?> getNMSClass(@Nullable final String packageName, @Nonnull String name) {
        if (packageName != null && supports(17)) {
            name = packageName + '.' + name;
        }
        try {
            return Class.forName(ReflectionUtils.NMS_PACKAGE + '.' + name);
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
    
    @ApiStatus.Experimental
    public static MinecraftClassHandle ofMinecraft() {
        return new MinecraftClassHandle();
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
            NMS_PACKAGE = v(17, "net.minecraft").orElse("net.minecraft.server." + ReflectionUtils.NMS_VERSION);
            final MinecraftClassHandle entityPlayer = ofMinecraft().inPackage(MinecraftPackage.NMS, "server.level").map(MinecraftMapping.MOJANG, "ServerPlayer").map(MinecraftMapping.SPIGOT, "EntityPlayer");
            final MinecraftClassHandle craftPlayer = ofMinecraft().inPackage(MinecraftPackage.CB, "entity").named("CraftPlayer");
            final MinecraftClassHandle playerConnection = ofMinecraft().inPackage(MinecraftPackage.NMS, "server.network").map(MinecraftMapping.MOJANG, "ServerPlayerConnection").map(MinecraftMapping.SPIGOT, "PlayerConnection");
            final MinecraftClassHandle playerConnectionImpl = ofMinecraft().inPackage(MinecraftPackage.NMS, "server.network").map(MinecraftMapping.MOJANG, "ServerGamePacketListenerImpl").map(MinecraftMapping.SPIGOT, "PlayerConnection");
            final MinecraftClassHandle packetClass = ofMinecraft().inPackage(MinecraftPackage.NMS, "network.protocol").map(MinecraftMapping.SPIGOT, "Packet");
            PLAYER_CONNECTION = entityPlayer.getterField(v(20, 5, "connection").v(20, "c").v(17, "b").orElse("playerConnection")).returns(playerConnectionImpl).unreflect();
            SEND_PACKET = playerConnection.method(v(20, 5, "send").v(20, 2, "b").v(18, "a").orElse("sendPacket")).returns(Void.TYPE).parameters(packetClass).unreflect();
            GET_HANDLE = craftPlayer.method("getHandle").returns(entityPlayer).unreflect();
            return;
        }
        throw new IllegalStateException("Cannot parse server version: \"" + Bukkit.getBukkitVersion() + '\"');
    }
    
    public enum MinecraftMapping
    {
        MOJANG, 
        SPIGOT;
    }
    
    public enum MinecraftPackage
    {
        NMS(ReflectionUtils.NMS_PACKAGE), 
        CB(ReflectionUtils.CRAFTBUKKIT_PACKAGE);
        
        private final String packageName;
        
        private MinecraftPackage(final String packageName) {
            this.packageName = packageName;
        }
    }
    
    @ApiStatus.Experimental
    public static class MinecraftClassHandle extends ClassHandle
    {
        public MinecraftClassHandle inPackage(final MinecraftPackage minecraftPackage, final String packageName) {
            this.packageName = minecraftPackage.packageName;
            if (minecraftPackage != MinecraftPackage.NMS || ReflectionUtils.supports(17)) {
                this.packageName = this.packageName + '.' + packageName;
            }
            return this;
        }
        
        @Override
        public MinecraftClassHandle named(final String... clazzNames) {
            super.named(clazzNames);
            return this;
        }
        
        public MinecraftClassHandle map(final MinecraftMapping mapping, final String className) {
            this.classNames.add(className);
            return this;
        }
    }
    
    public static final class AggregateClassHandle
    {
        private final List<ClassHandle> handles;
        
        public AggregateClassHandle() {
            this.handles = new ArrayList<ClassHandle>(5);
        }
        
        public AggregateClassHandle add(final ClassHandle handle) {
            this.handles.add(handle);
            return this;
        }
        
        public boolean exists() {
            return this.handles.stream().allMatch(ClassHandle::exists);
        }
        
        public Class<?> unreflect() {
            try {
                return this.reflect();
            }
            catch (final ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        
        public Class<?> reflect() throws ClassNotFoundException {
            ClassNotFoundException errors = null;
            for (final ClassHandle handle : this.handles) {
                try {
                    return handle.reflect();
                }
                catch (final ClassNotFoundException ex) {
                    if (errors == null) {
                        errors = new ClassNotFoundException("None of the classes were found");
                    }
                    errors.addSuppressed(ex);
                    continue;
                }
                break;
            }
            throw errors;
        }
    }
    
    public abstract static class MemberHandle
    {
        protected boolean makeAccessible;
        protected final ClassHandle clazz;
        protected final MethodHandles.Lookup lookup;
        
        protected MemberHandle(final ClassHandle clazz) {
            this.lookup = MethodHandles.lookup();
            this.clazz = clazz;
        }
        
        public MemberHandle makeAccessible() {
            this.makeAccessible = true;
            return this;
        }
        
        public final MethodHandle unreflect() {
            try {
                return this.reflect();
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
        
        public abstract MethodHandle reflect() throws ReflectiveOperationException;
        
        public abstract <T extends AccessibleObject & Member> T reflectJvm() throws ReflectiveOperationException;
        
        protected <T extends AccessibleObject> T handleAccessible(final T accessibleObject) {
            if (this.makeAccessible) {
                accessibleObject.setAccessible(true);
            }
            return accessibleObject;
        }
    }
    
    public abstract static class NamedMemberHandle extends MemberHandle
    {
        protected Class<?> returnType;
        protected boolean isStatic;
        protected final List<String> names;
        
        protected NamedMemberHandle(final ClassHandle clazz) {
            super(clazz);
            this.names = new ArrayList<String>(5);
        }
        
        public NamedMemberHandle asStatic() {
            this.isStatic = true;
            return this;
        }
        
        public NamedMemberHandle returns(final Class<?> clazz) {
            this.returnType = clazz;
            return this;
        }
        
        public NamedMemberHandle returns(final ClassHandle clazz) {
            this.returnType = clazz.unreflect();
            return this;
        }
        
        public MemberHandle named(final String... names) {
            this.names.addAll(Arrays.asList(names));
            return this;
        }
    }
    
    public static class ConstructorMemberHandle extends MemberHandle
    {
        protected Class<?>[] parameterTypes;
        
        protected ConstructorMemberHandle(final ClassHandle clazz) {
            super(clazz);
            this.parameterTypes = new Class[0];
        }
        
        public ConstructorMemberHandle parameters(final Class<?>... parameterTypes) {
            this.parameterTypes = parameterTypes;
            return this;
        }
        
        public ConstructorMemberHandle parameters(final ClassHandle... parameterTypes) {
            this.parameterTypes = Arrays.stream(parameterTypes).map((Function<? super ClassHandle, ?>)ClassHandle::unreflect).toArray(Class[]::new);
            return this;
        }
        
        @Override
        public MethodHandle reflect() throws NoSuchMethodException, IllegalAccessException {
            if (this.makeAccessible) {
                return this.lookup.unreflectConstructor(this.reflectJvm());
            }
            return this.lookup.findConstructor(this.clazz.unreflect(), MethodType.methodType(Void.TYPE, this.parameterTypes));
        }
        
        @Override
        public Constructor<?> reflectJvm() throws NoSuchMethodException {
            return this.handleAccessible(this.clazz.unreflect().getDeclaredConstructor(this.parameterTypes));
        }
    }
    
    public static class MethodMemberHandle extends NamedMemberHandle
    {
        protected Class<?>[] parameterTypes;
        
        protected MethodMemberHandle(final ClassHandle clazz) {
            super(clazz);
            this.parameterTypes = new Class[0];
        }
        
        public MethodMemberHandle parameters(final ClassHandle... parameterTypes) {
            this.parameterTypes = Arrays.stream(parameterTypes).map((Function<? super ClassHandle, ?>)ClassHandle::unreflect).toArray(Class[]::new);
            return this;
        }
        
        @Override
        public MethodMemberHandle returns(final Class<?> clazz) {
            super.returns(clazz);
            return this;
        }
        
        public MethodMemberHandle parameters(final Class<?>... parameterTypes) {
            this.parameterTypes = parameterTypes;
            return this;
        }
        
        @Override
        public MethodHandle reflect() throws NoSuchMethodException, IllegalAccessException {
            return this.lookup.unreflect(this.reflectJvm());
        }
        
        @Override
        public MethodMemberHandle named(final String... names) {
            super.named(names);
            return this;
        }
        
        @Override
        public Method reflectJvm() throws NoSuchMethodException {
            NoSuchMethodException errors = null;
            Method method = null;
            final Class<?> clazz = this.clazz.unreflect();
            for (final String name : this.names) {
                try {
                    method = clazz.getDeclaredMethod(name, this.parameterTypes);
                    if (method.getReturnType() != this.returnType) {
                        throw new NoSuchMethodException("Method named '" + name + "' was found but the types don't match: " + this.returnType + " != " + method);
                    }
                    continue;
                }
                catch (final NoSuchMethodException ex) {
                    method = null;
                    if (errors == null) {
                        errors = new NoSuchMethodException("None of the fields were found");
                    }
                    errors.addSuppressed(ex);
                }
            }
            if (method == null) {
                throw errors;
            }
            return this.handleAccessible(method);
        }
    }
    
    public static class FieldMemberHandle extends NamedMemberHandle
    {
        protected Boolean getter;
        
        protected FieldMemberHandle(final ClassHandle clazz) {
            super(clazz);
        }
        
        @Override
        public FieldMemberHandle named(final String... names) {
            super.named(names);
            return this;
        }
        
        public FieldMemberHandle getter() {
            this.getter = true;
            return this;
        }
        
        public FieldMemberHandle setter() {
            this.getter = false;
            return this;
        }
        
        @Override
        public FieldMemberHandle returns(final Class<?> clazz) {
            super.returns(clazz);
            return this;
        }
        
        @Override
        public FieldMemberHandle returns(final ClassHandle clazz) {
            super.returns(clazz);
            return this;
        }
        
        @Override
        public MethodHandle reflect() throws NoSuchFieldException, IllegalAccessException {
            if (this.getter == null) {
                throw new IllegalStateException("Not specified whether the field is a getter or setter");
            }
            if (this.getter) {
                return this.lookup.unreflectGetter(this.reflectJvm());
            }
            return this.lookup.unreflectSetter(this.reflectJvm());
        }
        
        @Override
        public Field reflectJvm() throws NoSuchFieldException {
            NoSuchFieldException errors = null;
            Field field = null;
            final Class<?> clazz = this.clazz.unreflect();
            for (final String name : this.names) {
                try {
                    field = clazz.getDeclaredField(name);
                    if (field.getType() != this.returnType) {
                        throw new NoSuchFieldException("Field named '" + name + "' was found but the types don't match: " + this.returnType + " != " + field.getType());
                    }
                    continue;
                }
                catch (final NoSuchFieldException ex) {
                    field = null;
                    if (errors == null) {
                        errors = new NoSuchFieldException("None of the fields were found");
                    }
                    errors.addSuppressed(ex);
                }
            }
            if (field == null) {
                throw errors;
            }
            return this.handleAccessible(field);
        }
    }
    
    @ApiStatus.Experimental
    public static class ClassHandle
    {
        protected String packageName;
        protected final List<String> classNames;
        protected boolean array;
        
        public ClassHandle() {
            this.classNames = new ArrayList<String>(5);
        }
        
        public ClassHandle inPackage(final String packageName) {
            this.packageName = packageName;
            return this;
        }
        
        public ClassHandle named(final String... clazzNames) {
            this.classNames.addAll(Arrays.asList(clazzNames));
            return this;
        }
        
        public ClassHandle asArray() {
            this.array = true;
            return this;
        }
        
        public MethodMemberHandle method(final String... names) {
            return new MethodMemberHandle(this).named(names);
        }
        
        public FieldMemberHandle getterField(final String... names) {
            return new FieldMemberHandle(this).named(names).getter();
        }
        
        public FieldMemberHandle setterField(final String... names) {
            return new FieldMemberHandle(this).named(names).setter();
        }
        
        public ConstructorMemberHandle constructor(final Class<?>... parameters) {
            return new ConstructorMemberHandle(this).parameters(parameters);
        }
        
        public ConstructorMemberHandle constructor(final ClassHandle... parameters) {
            return new ConstructorMemberHandle(this).parameters(parameters);
        }
        
        public String[] reflectClassNames() {
            Objects.requireNonNull(this.packageName, "Package name is null");
            final String[] classNames = new String[this.classNames.size()];
            for (int i = 0; i < this.classNames.size(); ++i) {
                String clazz = this.packageName + '.' + this.classNames.get(i);
                if (this.array) {
                    clazz = "[L" + clazz + ';';
                }
                classNames[i] = clazz;
            }
            return classNames;
        }
        
        public boolean exists() {
            try {
                this.reflect();
                return true;
            }
            catch (final ClassNotFoundException ignored) {
                return false;
            }
        }
        
        public Class<?> unreflect() {
            try {
                return this.reflect();
            }
            catch (final ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        
        public Class<?> reflect() throws ClassNotFoundException {
            ClassNotFoundException errors = null;
            final String[] reflectClassNames = this.reflectClassNames();
            final int length = reflectClassNames.length;
            int i = 0;
            while (i < length) {
                final String className = reflectClassNames[i];
                try {
                    return Class.forName(className);
                }
                catch (final ClassNotFoundException ex) {
                    if (errors == null) {
                        errors = new ClassNotFoundException("None of the classes were found");
                    }
                    errors.addSuppressed(ex);
                    ++i;
                    continue;
                }
                break;
            }
            throw errors;
        }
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
            if (ReflectionUtils.supports(version, patch)) {
                this.version = version;
                this.patch = patch;
                this.handle = handle;
            }
        }
        
        private VersionHandler(final int version, final int patch, final Callable<T> handle) {
            if (ReflectionUtils.supports(version, patch)) {
                this.version = version;
                this.patch = patch;
                try {
                    this.handle = handle.call();
                }
                catch (final Exception ex) {}
            }
        }
        
        private VersionHandler(final int version, final Callable<T> handle) {
            this(version, 0, handle);
        }
        
        public VersionHandler<T> v(final int version, final T handle) {
            return this.v(version, 0, handle);
        }
        
        private boolean checkVersion(final int version, final int patch) {
            if (version == this.version && patch == this.patch) {
                throw new IllegalArgumentException("Cannot have duplicate version handles for version: " + version + '.' + patch);
            }
            return version > this.version && patch >= this.patch && ReflectionUtils.supports(version, patch);
        }
        
        public VersionHandler<T> v(final int version, final int patch, final Callable<T> handle) {
            if (!this.checkVersion(version, patch)) {
                return this;
            }
            try {
                this.handle = handle.call();
            }
            catch (final Exception ex) {}
            this.version = version;
            this.patch = patch;
            return this;
        }
        
        public VersionHandler<T> v(final int version, final int patch, final T handle) {
            if (this.checkVersion(version, patch)) {
                this.version = version;
                this.patch = patch;
                this.handle = handle;
            }
            return this;
        }
        
        public T orElse(final T handle) {
            return (this.version == 0) ? handle : this.handle;
        }
        
        public T orElse(final Callable<T> handle) {
            if (this.version == 0) {
                try {
                    return handle.call();
                }
                catch (final Exception e) {
                    throw new RuntimeException(e);
                }
            }
            return this.handle;
        }
    }
}
