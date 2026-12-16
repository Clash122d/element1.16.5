// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.netty.channel;

import java.util.Iterator;
import io.netty.channel.ChannelHandler;
import java.util.Map;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.injector.temporary.TemporaryPlayerFactory;
import javax.annotation.Nonnull;
import com.comphenix.protocol.reflect.FuzzyReflection;
import io.netty.channel.Channel;
import com.comphenix.protocol.utility.MinecraftFields;
import com.google.common.collect.MapMaker;
import com.comphenix.protocol.injector.ListenerManager;
import com.comphenix.protocol.error.ErrorReporter;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import com.comphenix.protocol.injector.netty.Injector;
import java.util.concurrent.ConcurrentMap;

public class InjectionFactory
{
    private final ConcurrentMap<String, Injector> nameLookup;
    private final ConcurrentMap<Player, Injector> playerLookup;
    private final Plugin plugin;
    private final ErrorReporter errorReporter;
    private final ListenerManager listenerManager;
    private boolean closed;
    
    public InjectionFactory(final Plugin plugin, final ErrorReporter errorReporter, final ListenerManager listenerManager) {
        this.nameLookup = new MapMaker().weakValues().makeMap();
        this.playerLookup = new MapMaker().weakKeys().weakValues().makeMap();
        this.plugin = plugin;
        this.errorReporter = errorReporter;
        this.listenerManager = listenerManager;
    }
    
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    @Nonnull
    public Injector fromPlayer(final Player player) {
        if (this.closed) {
            return new EmptyInjector(player);
        }
        Injector injector = this.playerLookup.get(player);
        if (injector == null) {
            injector = this.getTemporaryInjector(player);
        }
        if (injector != null && !injector.isClosed()) {
            return injector;
        }
        final Object networkManager = MinecraftFields.getNetworkManager(player);
        if (networkManager == null) {
            return this.fromName(player.getName(), player);
        }
        final Channel channel = FuzzyReflection.getFieldValue(networkManager, Channel.class, true);
        injector = NettyChannelInjector.findInjector(channel);
        if (injector != null) {
            if (injector.getPlayer() != player || !this.playerLookup.containsKey(player)) {
                this.playerLookup.remove(injector.getPlayer());
                this.cacheInjector(player, injector);
                injector.setPlayer(player);
            }
        }
        else {
            injector = new NettyChannelInjector(player, networkManager, channel, this.listenerManager, this, this.errorReporter);
            this.cacheInjector(player, injector);
        }
        return injector;
    }
    
    public Injector fromName(final String name, final Player player) {
        if (this.closed) {
            return new EmptyInjector(player);
        }
        final Injector injector = this.nameLookup.get(name);
        if (injector != null) {
            injector.setPlayer(player);
            return injector;
        }
        return new EmptyInjector(player);
    }
    
    @Nonnull
    public Injector fromChannel(final Channel channel) {
        if (this.closed) {
            return EmptyInjector.WITHOUT_PLAYER;
        }
        final Object networkManager = this.findNetworkManager(channel);
        final Player temporaryPlayer = TemporaryPlayerFactory.createTemporaryPlayer();
        final NettyChannelInjector injector = new NettyChannelInjector(temporaryPlayer, networkManager, channel, this.listenerManager, this, this.errorReporter);
        TemporaryPlayerFactory.setInjectorForPlayer(temporaryPlayer, injector);
        return injector;
    }
    
    public Injector invalidate(final Player player, final String name) {
        Injector injector = null;
        if (name != null) {
            injector = this.nameLookup.remove(name);
        }
        if (player != null) {
            injector = this.playerLookup.remove(player);
        }
        return injector;
    }
    
    public Injector cacheInjector(final Player player, final Injector injector) {
        this.nameLookup.put(player.getName(), injector);
        return this.playerLookup.put(player, injector);
    }
    
    public Injector cacheInjector(final String name, final Injector injector) {
        return this.nameLookup.put(name, injector);
    }
    
    private NettyChannelInjector getTemporaryInjector(final Player player) {
        final Injector injector = TemporaryPlayerFactory.getInjectorFromPlayer(player);
        if (injector instanceof NettyChannelInjector) {
            return (NettyChannelInjector)injector;
        }
        return null;
    }
    
    private Object findNetworkManager(final Channel channel) {
        final Class<?> networkManagerClass = MinecraftReflection.getNetworkManagerClass();
        for (final Map.Entry<String, ChannelHandler> entry : channel.pipeline()) {
            if (networkManagerClass.isAssignableFrom(entry.getValue().getClass())) {
                return entry.getValue();
            }
        }
        throw new IllegalArgumentException("Unable to find NetworkManager in " + channel);
    }
    
    public boolean isClosed() {
        return this.closed;
    }
    
    public void close() {
        if (!this.closed) {
            this.closed = true;
            for (final Injector injector : this.playerLookup.values()) {
                injector.close();
            }
            for (final Injector injector : this.nameLookup.values()) {
                injector.close();
            }
        }
    }
}
