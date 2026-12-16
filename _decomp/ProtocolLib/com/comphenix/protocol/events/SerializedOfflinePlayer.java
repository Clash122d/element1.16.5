// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.events;

import com.comphenix.net.bytebuddy.description.ByteCodeElement;
import com.comphenix.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import com.comphenix.net.bytebuddy.description.method.MethodDescription;
import com.comphenix.net.bytebuddy.matcher.ElementMatcher;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.implementation.FieldAccessor;
import com.comphenix.net.bytebuddy.implementation.MethodCall;
import java.lang.reflect.Type;
import com.comphenix.net.bytebuddy.description.modifier.Visibility;
import com.comphenix.net.bytebuddy.description.modifier.ModifierContributor;
import com.comphenix.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import com.comphenix.protocol.utility.ByteBuddyFactory;
import com.comphenix.net.bytebuddy.implementation.InvocationHandlerAdapter;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.RuntimeType;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.FieldValue;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.AllArguments;
import com.comphenix.net.bytebuddy.implementation.bind.annotation.Origin;
import com.comphenix.net.bytebuddy.implementation.MethodDelegation;
import com.comphenix.net.bytebuddy.matcher.ElementMatchers;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.World;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.time.Duration;
import java.time.Instant;
import org.bukkit.BanEntry;
import java.util.Date;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.entity.EntityType;
import org.bukkit.Material;
import org.bukkit.Statistic;
import java.util.Map;
import com.comphenix.protocol.utility.Util;
import java.lang.reflect.Constructor;
import java.util.UUID;
import org.bukkit.Location;
import java.io.Serializable;
import org.bukkit.OfflinePlayer;

class SerializedOfflinePlayer implements OfflinePlayer, Serializable
{
    private static final long serialVersionUID = -2728976288470282810L;
    private transient Location bedSpawnLocation;
    private String name;
    private UUID uuid;
    private long firstPlayed;
    private long lastPlayed;
    private boolean operator;
    private boolean banned;
    private boolean playedBefore;
    private boolean online;
    private boolean whitelisted;
    private long lastLogin;
    private long lastSeen;
    private static final Constructor<?> proxyPlayerConstructor;
    
    public SerializedOfflinePlayer() {
    }
    
    public SerializedOfflinePlayer(final OfflinePlayer offline) {
        this.name = offline.getName();
        this.uuid = offline.getUniqueId();
        this.firstPlayed = offline.getFirstPlayed();
        this.lastPlayed = offline.getLastPlayed();
        this.operator = offline.isOp();
        this.banned = offline.isBanned();
        this.playedBefore = offline.hasPlayedBefore();
        this.online = offline.isOnline();
        this.whitelisted = offline.isWhitelisted();
        if (Util.isUsingFolia()) {}
    }
    
    public boolean isOp() {
        return this.operator;
    }
    
    public void setOp(final boolean operator) {
        this.operator = operator;
    }
    
    public Map<String, Object> serialize() {
        throw new UnsupportedOperationException();
    }
    
    public Location getBedSpawnLocation() {
        return this.bedSpawnLocation;
    }
    
    public long getLastLogin() {
        return this.lastLogin;
    }
    
    public long getLastSeen() {
        return this.lastSeen;
    }
    
    public Location getRespawnLocation() {
        return null;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void incrementStatistic(final Statistic statistic) throws IllegalArgumentException {
    }
    
    public void decrementStatistic(final Statistic statistic) throws IllegalArgumentException {
    }
    
    public void incrementStatistic(final Statistic statistic, final int i) throws IllegalArgumentException {
    }
    
    public void decrementStatistic(final Statistic statistic, final int i) throws IllegalArgumentException {
    }
    
    public void setStatistic(final Statistic statistic, final int i) throws IllegalArgumentException {
    }
    
    public int getStatistic(final Statistic statistic) throws IllegalArgumentException {
        return 0;
    }
    
    public void incrementStatistic(final Statistic statistic, final Material material) throws IllegalArgumentException {
    }
    
    public void decrementStatistic(final Statistic statistic, final Material material) throws IllegalArgumentException {
    }
    
    public int getStatistic(final Statistic statistic, final Material material) throws IllegalArgumentException {
        return 0;
    }
    
    public void incrementStatistic(final Statistic statistic, final Material material, final int i) throws IllegalArgumentException {
    }
    
    public void decrementStatistic(final Statistic statistic, final Material material, final int i) throws IllegalArgumentException {
    }
    
    public void setStatistic(final Statistic statistic, final Material material, final int i) throws IllegalArgumentException {
    }
    
    public void incrementStatistic(final Statistic statistic, final EntityType entityType) throws IllegalArgumentException {
    }
    
    public void decrementStatistic(final Statistic statistic, final EntityType entityType) throws IllegalArgumentException {
    }
    
    public int getStatistic(final Statistic statistic, final EntityType entityType) throws IllegalArgumentException {
        return 0;
    }
    
    public void incrementStatistic(final Statistic statistic, final EntityType entityType, final int i) throws IllegalArgumentException {
    }
    
    public void decrementStatistic(final Statistic statistic, final EntityType entityType, final int i) {
    }
    
    public void setStatistic(final Statistic statistic, final EntityType entityType, final int i) {
    }
    
    public Location getLastDeathLocation() {
        return null;
    }
    
    public long getFirstPlayed() {
        return this.firstPlayed;
    }
    
    public long getLastPlayed() {
        return this.lastPlayed;
    }
    
    public UUID getUniqueId() {
        return this.uuid;
    }
    
    @NotNull
    public PlayerProfile getPlayerProfile() {
        return null;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean hasPlayedBefore() {
        return this.playedBefore;
    }
    
    public boolean isBanned() {
        return this.banned;
    }
    
    @Nullable
    public BanEntry<PlayerProfile> ban(@Nullable final String s, @Nullable final Date date, @Nullable final String s1) {
        this.setBanned(true);
        return null;
    }
    
    @Nullable
    public BanEntry<PlayerProfile> ban(@Nullable final String s, @Nullable final Instant instant, @Nullable final String s1) {
        this.setBanned(true);
        return null;
    }
    
    @Nullable
    public BanEntry<PlayerProfile> ban(@Nullable final String s, @Nullable final Duration duration, @Nullable final String s1) {
        this.setBanned(true);
        return null;
    }
    
    public void setBanned(final boolean banned) {
        this.banned = banned;
    }
    
    public boolean isOnline() {
        return this.online;
    }
    
    public boolean isWhitelisted() {
        return this.whitelisted;
    }
    
    public void setWhitelisted(final boolean whitelisted) {
        this.whitelisted = whitelisted;
    }
    
    private void writeObject(final ObjectOutputStream output) throws IOException {
        output.defaultWriteObject();
        output.writeUTF(this.bedSpawnLocation.getWorld().getName());
        output.writeDouble(this.bedSpawnLocation.getX());
        output.writeDouble(this.bedSpawnLocation.getY());
        output.writeDouble(this.bedSpawnLocation.getZ());
    }
    
    private void readObject(final ObjectInputStream input) throws ClassNotFoundException, IOException {
        input.defaultReadObject();
        this.bedSpawnLocation = new Location(this.getWorld(input.readUTF()), input.readDouble(), input.readDouble(), input.readDouble());
    }
    
    private World getWorld(final String name) {
        try {
            return Bukkit.getServer().getWorld(name);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public Player getPlayer() {
        try {
            return Bukkit.getServer().getPlayerExact(this.name);
        }
        catch (final Exception e) {
            return this.getProxyPlayer();
        }
    }
    
    public Player getProxyPlayer() {
        try {
            return (Player)SerializedOfflinePlayer.proxyPlayerConstructor.newInstance(this);
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException("Cannot access reflection.", e);
        }
        catch (final InstantiationException e2) {
            throw new RuntimeException("Cannot instantiate object.", e2);
        }
        catch (final InvocationTargetException e3) {
            throw new RuntimeException("Error in invocation.", e3);
        }
    }
    
    private static Constructor<? extends Player> setupProxyPlayerConstructor() {
        final Method[] offlinePlayerMethods = OfflinePlayer.class.getMethods();
        final String[] methodNames = new String[offlinePlayerMethods.length];
        for (int idx = 0; idx < offlinePlayerMethods.length; ++idx) {
            methodNames[idx] = offlinePlayerMethods[idx].getName();
        }
        final Map<Method, MethodAccessor> accessorCache = new ConcurrentHashMap<Method, MethodAccessor>();
        final ElementMatcher.Junction<ByteCodeElement> forwardedMethods = ElementMatchers.namedOneOf(methodNames);
        try {
            final MethodDelegation forwarding = MethodDelegation.withDefaultConfiguration().to(new Object() {
                @RuntimeType
                public Object intercept(@Origin final Method calledMethod, @AllArguments final Object[] args, @FieldValue("offlinePlayer") final OfflinePlayer proxy) {
                    final MethodAccessor accessor = accessorCache.computeIfAbsent(calledMethod, method -> {
                        if (OfflinePlayer.class.isAssignableFrom(method.getDeclaringClass())) {
                            return Accessors.getMethodAccessor(OfflinePlayer.class, method.getName(), method.getParameterTypes());
                        }
                        else {
                            return Accessors.getMethodAccessor(method);
                        }
                    });
                    return accessor.invoke(proxy, args);
                }
            });
            final InvocationHandlerAdapter throwException = InvocationHandlerAdapter.of((obj, method, args) -> {
                new UnsupportedOperationException("The method " + method.getName() + " is not supported for offline players.");
                throw;
            });
            return (Constructor<? extends Player>)ByteBuddyFactory.getInstance().createSubclass(PlayerUnion.class, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(SerializedOfflinePlayer.class.getPackage().getName() + ".PlayerInvocationHandler").defineField("offlinePlayer", OfflinePlayer.class, Visibility.PRIVATE).defineConstructor(Visibility.PUBLIC).withParameters(OfflinePlayer.class).intercept(MethodCall.invoke(Object.class.getDeclaredConstructor((Class<?>[])new Class[0])).andThen(FieldAccessor.ofField("offlinePlayer").setsArgumentAt(0))).method(forwardedMethods).intercept(forwarding).method(ElementMatchers.not((ElementMatcher<? super Object>)forwardedMethods)).intercept(throwException).make().load(ByteBuddyFactory.getInstance().getClassLoader(), ClassLoadingStrategy.Default.INJECTION).getLoaded().getDeclaredConstructor(OfflinePlayer.class);
        }
        catch (final NoSuchMethodException e) {
            throw new RuntimeException("Failed to find Player constructor!", e);
        }
    }
    
    static {
        proxyPlayerConstructor = setupProxyPlayerConstructor();
    }
    
    private interface PlayerUnion extends OfflinePlayer, Player
    {
    }
}
