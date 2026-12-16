// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector;

import com.comphenix.protocol.events.ListenerOptions;
import java.util.logging.Level;
import com.comphenix.protocol.injector.collection.PacketListenerSet;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginManager;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.AsynchronousManager;
import java.util.Collections;
import java.util.List;
import com.comphenix.protocol.PacketType;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Objects;
import com.comphenix.protocol.events.ListeningWhitelist;
import com.google.common.collect.ImmutableSet;
import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import java.util.Collection;
import com.comphenix.protocol.injector.netty.WirePacket;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.NetworkMarker;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.error.Report;
import java.util.Iterator;
import org.bukkit.entity.Player;
import com.comphenix.protocol.injector.packet.PacketRegistry;
import java.util.HashSet;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.injector.netty.manager.NetworkManagerInjector;
import com.comphenix.protocol.events.PacketListener;
import java.util.Set;
import com.comphenix.protocol.injector.collection.OutboundPacketListenerSet;
import com.comphenix.protocol.injector.collection.InboundPacketListenerSet;
import com.comphenix.protocol.concurrent.PacketTypeListenerSet;
import com.comphenix.protocol.async.AsyncFilterManager;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.error.ErrorReporter;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.error.ReportType;

public class PacketFilterManager implements ListenerManager, InternalManager
{
    private static final ReportType PLUGIN_VERIFIER_ERROR;
    private static final ReportType INVALID_PLUGIN_VERIFY;
    private final Plugin plugin;
    private final Server server;
    private final ErrorReporter reporter;
    private final MinecraftVersion minecraftVersion;
    private final AsyncFilterManager asyncFilterManager;
    private final PluginVerifier pluginVerifier;
    private final PacketTypeListenerSet mainThreadPacketTypes;
    private final InboundPacketListenerSet inboundListeners;
    private final OutboundPacketListenerSet outboundListeners;
    private final Set<PacketListener> registeredListeners;
    private final NetworkManagerInjector networkManagerInjector;
    private boolean debug;
    private boolean closed;
    private boolean injected;
    
    public PacketFilterManager(final PacketFilterBuilder builder) {
        this.debug = false;
        this.closed = false;
        this.injected = false;
        this.plugin = builder.getLibrary();
        this.server = builder.getServer();
        this.reporter = builder.getReporter();
        this.minecraftVersion = builder.getMinecraftVersion();
        (this.asyncFilterManager = builder.getAsyncManager()).setManager(this);
        this.pluginVerifier = initializePluginVerifier(this, builder.getLibrary(), builder.getReporter());
        this.registeredListeners = new HashSet<PacketListener>();
        this.mainThreadPacketTypes = new PacketTypeListenerSet();
        this.inboundListeners = new InboundPacketListenerSet(this.mainThreadPacketTypes, this.reporter);
        this.outboundListeners = new OutboundPacketListenerSet(this.mainThreadPacketTypes, this.reporter);
        this.networkManagerInjector = new NetworkManagerInjector(builder.getLibrary(), this, builder.getReporter());
        PacketRegistry.getClientPacketTypes();
        PacketRegistry.getServerPacketTypes();
        for (final Player player : this.server.getOnlinePlayers()) {
            this.networkManagerInjector.getInjector(player).inject();
        }
    }
    
    public static PacketFilterBuilder newBuilder() {
        return new PacketFilterBuilder();
    }
    
    private static PluginVerifier initializePluginVerifier(final PacketFilterManager requester, final Plugin plugin, final ErrorReporter reporter) {
        try {
            return new PluginVerifier(plugin);
        }
        catch (final Exception exception) {
            reporter.reportWarning(requester, Report.newBuilder(PacketFilterManager.PLUGIN_VERIFIER_ERROR).error(exception).messageParam(exception.getMessage()).build());
            return null;
        }
    }
    
    @Override
    public void sendServerPacket(final Player receiver, final PacketContainer packet) {
        this.sendServerPacket(receiver, packet, true);
    }
    
    @Override
    public void sendServerPacket(final Player receiver, final PacketContainer packet, final boolean filters) {
        this.sendServerPacket(receiver, packet, null, filters);
    }
    
    @Override
    public void sendServerPacket(final Player receiver, final PacketContainer packet, NetworkMarker marker, final boolean filters) {
        if (!this.closed) {
            if (!filters) {
                if (this.hasMainThreadListener(packet.getType()) && !this.server.isPrimaryThread()) {
                    final NetworkMarker copy = marker;
                    ProtocolLibrary.getScheduler().scheduleSyncDelayedTask(() -> this.sendServerPacket(receiver, packet, copy, false), 1L);
                    return;
                }
                final PacketEvent event = PacketEvent.fromServer(this, packet, marker, receiver, false);
                this.outboundListeners.invoke(event, ListenerPriority.MONITOR);
                marker = NetworkMarker.getNetworkMarker(event);
            }
            this.networkManagerInjector.getInjector(receiver).sendClientboundPacket(packet.getHandle(), marker, filters);
        }
    }
    
    @Override
    public void sendWirePacket(final Player receiver, final int id, final byte[] bytes) {
        this.sendWirePacket(receiver, new WirePacket(id, bytes));
    }
    
    @Override
    public void sendWirePacket(final Player receiver, final WirePacket packet) {
        if (!this.closed) {
            this.networkManagerInjector.getInjector(receiver).sendWirePacket(packet);
        }
    }
    
    @Override
    public void receiveClientPacket(final Player sender, final PacketContainer packet) {
        this.receiveClientPacket(sender, packet, true);
    }
    
    @Override
    public void receiveClientPacket(final Player sender, final PacketContainer packet, final boolean filters) {
        this.receiveClientPacket(sender, packet, null, filters);
    }
    
    @Override
    public void receiveClientPacket(final Player sender, final PacketContainer packet, final NetworkMarker marker, final boolean filters) {
        if (!this.closed) {
            if (this.hasMainThreadListener(packet.getType()) && !this.server.isPrimaryThread()) {
                ProtocolLibrary.getScheduler().runTask(() -> this.receiveClientPacket(sender, packet, marker, filters));
                return;
            }
            Object nmsPacket = packet.getHandle();
            if (filters) {
                final PacketEvent event = PacketEvent.fromClient(this.networkManagerInjector, packet, null, sender);
                this.invokeInboundPacketListeners(event);
                if (event.isCancelled()) {
                    return;
                }
                nmsPacket = event.getPacket().getHandle();
            }
            else {
                final PacketEvent event = PacketEvent.fromClient(this, packet, marker, sender, false);
                this.inboundListeners.invoke(event, ListenerPriority.MONITOR);
            }
            this.networkManagerInjector.getInjector(sender).readServerboundPacket(nmsPacket);
        }
    }
    
    @Override
    public int getProtocolVersion(final Player player) {
        return this.networkManagerInjector.getInjector(player).getProtocolVersion();
    }
    
    @Override
    public void broadcastServerPacket(final PacketContainer packet) {
        this.broadcastServerPacket(packet, this.server.getOnlinePlayers());
    }
    
    @Override
    public void broadcastServerPacket(final PacketContainer packet, final Entity entity, final boolean includeTracker) {
        if (!this.closed) {
            final Collection<Player> trackers = this.getEntityTrackers(entity);
            if (includeTracker && entity instanceof Player) {
                trackers.add((Player)entity);
            }
            this.broadcastServerPacket(packet, trackers);
        }
    }
    
    @Override
    public void broadcastServerPacket(final PacketContainer packet, final Location origin, final int maxObserverDistance) {
        if (!this.closed) {
            final World world = origin.getWorld();
            if (world == null) {
                throw new IllegalArgumentException("The given location " + origin + " has no world associated!");
            }
            final Location copy = origin.clone();
            final int maxDistance = maxObserverDistance * maxObserverDistance;
            final Collection<Player> targetPlayers = new HashSet<Player>();
            for (final Player player : world.getPlayers()) {
                if (player.getLocation().distanceSquared(copy) <= maxDistance) {
                    targetPlayers.add(player);
                }
            }
            this.broadcastServerPacket(packet, targetPlayers);
        }
    }
    
    @Override
    public void broadcastServerPacket(final PacketContainer packet, final Collection<? extends Player> targetPlayers) {
        for (final Player player : targetPlayers) {
            this.sendServerPacket(player, packet);
        }
    }
    
    @Override
    public ImmutableSet<PacketListener> getPacketListeners() {
        return (ImmutableSet<PacketListener>)ImmutableSet.copyOf((Collection)this.registeredListeners);
    }
    
    @Override
    public void addPacketListener(final PacketListener listener) {
        if (!this.closed && !this.registeredListeners.contains(listener)) {
            final ListeningWhitelist outbound = listener.getSendingWhitelist();
            final ListeningWhitelist inbound = listener.getReceivingWhitelist();
            inbound.getTypes().removeIf(type -> !type.isClient());
            outbound.getTypes().removeIf(type -> !type.isServer());
            if (this.shouldVerifyPlugin(outbound, inbound)) {
                this.printPluginWarnings(listener.getPlugin());
            }
            if (outbound != null && outbound.isEnabled()) {
                this.verifyWhitelist(listener, outbound);
                this.registeredListeners.add(listener);
                this.outboundListeners.addListener(listener);
            }
            if (inbound != null && inbound.isEnabled()) {
                this.verifyWhitelist(listener, inbound);
                this.registeredListeners.add(listener);
                this.inboundListeners.addListener(listener);
            }
        }
    }
    
    @Override
    public void removePacketListener(final PacketListener listener) {
        if (!this.closed && this.registeredListeners.remove(listener)) {
            final ListeningWhitelist outbound = listener.getSendingWhitelist();
            final ListeningWhitelist inbound = listener.getReceivingWhitelist();
            if (outbound != null && outbound.isEnabled()) {
                this.outboundListeners.removeListener(listener);
            }
            if (inbound != null && inbound.isEnabled()) {
                this.inboundListeners.removeListener(listener);
            }
        }
    }
    
    @Override
    public void removePacketListeners(final Plugin plugin) {
        for (final PacketListener listener : this.getPacketListeners()) {
            if (Objects.equals(listener.getPlugin(), plugin)) {
                this.removePacketListener(listener);
            }
        }
    }
    
    @Override
    public PacketContainer createPacket(final PacketType type) {
        return this.createPacket(type, true);
    }
    
    @Override
    public PacketContainer createPacket(final PacketType type, final boolean forceDefaults) {
        final PacketContainer container = new PacketContainer(type);
        if (forceDefaults) {
            container.getModifier().writeDefaults();
        }
        return container;
    }
    
    @Override
    public PacketConstructor createPacketConstructor(final PacketType type, final Object... arguments) {
        return PacketConstructor.DEFAULT.withPacket(type, arguments);
    }
    
    @Override
    public void updateEntity(final Entity entity, final List<Player> observers) {
        EntityUtilities.getInstance().updateEntity(entity, observers);
    }
    
    @Override
    public Entity getEntityFromID(final World container, final int id) {
        return EntityUtilities.getInstance().getEntity(container, id);
    }
    
    @Override
    public List<Player> getEntityTrackers(final Entity entity) {
        return EntityUtilities.getInstance().getEntityTrackers(entity);
    }
    
    @Override
    public Set<PacketType> getSendingFilterTypes() {
        return Collections.unmodifiableSet((Set<? extends PacketType>)this.outboundListeners.getPacketTypes());
    }
    
    @Override
    public Set<PacketType> getReceivingFilterTypes() {
        return Collections.unmodifiableSet((Set<? extends PacketType>)this.inboundListeners.getPacketTypes());
    }
    
    @Override
    public MinecraftVersion getMinecraftVersion() {
        return this.minecraftVersion;
    }
    
    @Override
    public boolean isClosed() {
        return this.closed;
    }
    
    @Override
    public AsynchronousManager getAsynchronousManager() {
        return this.asyncFilterManager;
    }
    
    @Override
    public void verifyWhitelist(final PacketListener listener, final ListeningWhitelist whitelist) {
        for (final PacketType type : whitelist.getTypes()) {
            if (type == null) {
                throw new IllegalArgumentException("Null packet type in listener of " + PacketAdapter.getPluginName(listener));
            }
        }
    }
    
    @Override
    public void registerEvents(final PluginManager manager, final Plugin plugin) {
        if (!this.closed && !this.injected) {
            this.injected = true;
            this.networkManagerInjector.inject();
            manager.registerEvents((Listener)new Listener() {
                @EventHandler(priority = EventPriority.LOWEST)
                public void handleLogin(final PlayerLoginEvent event) {
                    PacketFilterManager.this.networkManagerInjector.getInjector(event.getPlayer()).inject();
                }
                
                @EventHandler(priority = EventPriority.LOWEST)
                public void handleJoin(final PlayerJoinEvent event) {
                    PacketFilterManager.this.networkManagerInjector.getInjector(event.getPlayer()).inject();
                }
                
                @EventHandler(priority = EventPriority.MONITOR)
                public void handleQuit(final PlayerQuitEvent event) {
                    PacketFilterManager.this.asyncFilterManager.removePlayer(event.getPlayer());
                }
                
                @EventHandler(priority = EventPriority.MONITOR)
                public void handlePluginUnload(final PluginDisableEvent event) {
                    if (event.getPlugin() != PacketFilterManager.this.plugin) {
                        PacketFilterManager.this.removePacketListeners(event.getPlugin());
                    }
                }
            }, plugin);
        }
    }
    
    @Override
    public void close() {
        if (!this.closed) {
            this.closed = true;
            this.injected = false;
            this.networkManagerInjector.close();
            this.mainThreadPacketTypes.clear();
            this.inboundListeners.clear();
            this.outboundListeners.clear();
            this.registeredListeners.clear();
            this.asyncFilterManager.cleanupAll();
        }
    }
    
    @Override
    public boolean isDebug() {
        return this.debug;
    }
    
    @Override
    public void setDebug(final boolean debug) {
        this.debug = debug;
    }
    
    @Override
    public boolean hasInboundListener(final PacketType packetType) {
        return this.inboundListeners.containsPacketType(packetType);
    }
    
    @Override
    public boolean hasOutboundListener(final PacketType packetType) {
        return this.outboundListeners.containsPacketType(packetType);
    }
    
    @Override
    public boolean hasMainThreadListener(final PacketType packetType) {
        return this.mainThreadPacketTypes.contains(packetType);
    }
    
    @Override
    public void invokeInboundPacketListeners(final PacketEvent event) {
        if (!this.closed) {
            this.postPacketToListeners(this.inboundListeners, event, false);
        }
    }
    
    @Override
    public void invokeOutboundPacketListeners(final PacketEvent event) {
        if (!this.closed) {
            this.postPacketToListeners(this.outboundListeners, event, true);
        }
    }
    
    private void postPacketToListeners(final PacketListenerSet listeners, final PacketEvent event, final boolean outbound) {
        try {
            if (this.asyncFilterManager.hasAsynchronousListeners(event)) {
                event.setAsyncMarker(this.asyncFilterManager.createAsyncMarker());
            }
            listeners.invoke(event);
            if (!event.isCancelled() && event.getAsyncMarker() != null && !event.getAsyncMarker().isAsyncCancelled()) {
                this.asyncFilterManager.enqueueSyncPacket(event, event.getAsyncMarker());
                event.setReadOnly(false);
                event.setCancelled(true);
            }
        }
        catch (final Throwable t) {
            this.plugin.getLogger().log(Level.WARNING, "Failed to process " + (outbound ? "outbound" : "inbound") + " packet event: " + event, t);
        }
    }
    
    private boolean shouldVerifyPlugin(final ListeningWhitelist out, final ListeningWhitelist in) {
        return (out != null && out.isEnabled() && !out.getOptions().contains(ListenerOptions.SKIP_PLUGIN_VERIFIER)) || (in != null && in.isEnabled() && !in.getOptions().contains(ListenerOptions.SKIP_PLUGIN_VERIFIER));
    }
    
    private void printPluginWarnings(final Plugin plugin) {
        if (this.pluginVerifier != null) {
            final PluginVerifier.VerificationResult result = this.pluginVerifier.verify(plugin);
            if (result != PluginVerifier.VerificationResult.VALID) {
                this.reporter.reportWarning(this, Report.newBuilder(PacketFilterManager.INVALID_PLUGIN_VERIFY).messageParam(plugin.getName(), result).build());
            }
        }
    }
    
    static {
        PLUGIN_VERIFIER_ERROR = new ReportType("Plugin verifier error: %s");
        INVALID_PLUGIN_VERIFY = new ReportType("Plugin %s does not %s on ProtocolLib");
    }
}
