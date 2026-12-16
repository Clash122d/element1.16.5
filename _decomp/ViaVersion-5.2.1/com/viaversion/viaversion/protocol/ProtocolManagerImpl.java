// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocol;

import com.viaversion.viaversion.protocols.base.InitialBaseProtocol;
import java.util.logging.Level;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import com.viaversion.viaversion.protocol.packet.PacketWrapperImpl;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.connection.UserConnection;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import java.util.function.Function;
import java.util.concurrent.Executor;
import java.util.TreeSet;
import java.util.SortedSet;
import java.util.Collection;
import com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator;
import com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl;
import com.viaversion.viaversion.api.protocol.packet.VersionedPacketTransformer;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.libs.fastutil.objects.ObjectBidirectionalIterator;
import java.util.ArrayList;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectSortedMap;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import com.viaversion.viaversion.api.protocol.version.VersionType;
import java.util.Iterator;
import java.util.Objects;
import com.google.common.base.Preconditions;
import java.util.Collections;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.Protocol1_21_2To1_21_4;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.Protocol1_21To1_21_2;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.Protocol1_20_5To1_21;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.Protocol1_20_3To1_20_5;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.Protocol1_20_2To1_20_3;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.Protocol1_20To1_20_2;
import com.viaversion.viaversion.protocols.v1_19_4to1_20.Protocol1_19_4To1_20;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.Protocol1_19_3To1_19_4;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.Protocol1_19_1To1_19_3;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.Protocol1_19To1_19_1;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.Protocol1_18_2To1_19;
import com.viaversion.viaversion.protocols.v1_18to1_18_2.Protocol1_18To1_18_2;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.Protocol1_17_1To1_18;
import com.viaversion.viaversion.protocols.v1_17to1_17_1.Protocol1_17To1_17_1;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.Protocol1_16_4To1_17;
import com.viaversion.viaversion.protocols.v1_16_3to1_16_4.Protocol1_16_3To1_16_4;
import com.viaversion.viaversion.protocols.v1_16_2to1_16_3.Protocol1_16_2To1_16_3;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.Protocol1_16_1To1_16_2;
import com.viaversion.viaversion.protocols.v1_16to1_16_1.Protocol1_16To1_16_1;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.Protocol1_15_2To1_16;
import com.viaversion.viaversion.protocols.v1_15_1to1_15_2.Protocol1_15_1To1_15_2;
import com.viaversion.viaversion.protocols.v1_15to1_15_1.Protocol1_15To1_15_1;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.Protocol1_14_4To1_15;
import com.viaversion.viaversion.protocols.v1_14_3to1_14_4.Protocol1_14_3To1_14_4;
import com.viaversion.viaversion.protocols.v1_14_2to1_14_3.Protocol1_14_2To1_14_3;
import com.viaversion.viaversion.protocols.v1_14_1to1_14_2.Protocol1_14_1To1_14_2;
import com.viaversion.viaversion.protocols.v1_14to1_14_1.Protocol1_14To1_14_1;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.Protocol1_13_2To1_14;
import com.viaversion.viaversion.protocols.v1_13_1to1_13_2.Protocol1_13_1To1_13_2;
import com.viaversion.viaversion.protocols.v1_13to1_13_1.Protocol1_13To1_13_1;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.protocols.v1_12_1to1_12_2.Protocol1_12_1To1_12_2;
import com.viaversion.viaversion.protocols.v1_12to1_12_1.Protocol1_12To1_12_1;
import com.viaversion.viaversion.protocols.v1_11_1to1_12.Protocol1_11_1To1_12;
import com.viaversion.viaversion.protocols.v1_11to1_11_1.Protocol1_11To1_11_1;
import com.viaversion.viaversion.protocols.v1_10to1_11.Protocol1_10To1_11;
import com.viaversion.viaversion.protocols.v1_9_3to1_10.Protocol1_9_3To1_10;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.Protocol1_9_1To1_9_3;
import java.util.Arrays;
import com.viaversion.viaversion.protocols.v1_9to1_9_1.Protocol1_9To1_9_1;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import com.viaversion.viaversion.protocols.base.v1_7.ServerboundBaseProtocol1_7;
import com.viaversion.viaversion.protocols.base.v1_7.ClientboundBaseProtocol1_7;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import com.viaversion.viaversion.api.Via;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import com.google.common.collect.Lists;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap;
import com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.locks.ReadWriteLock;
import com.google.common.collect.Range;
import com.viaversion.viaversion.util.Pair;
import java.util.Set;
import com.viaversion.viaversion.api.protocol.ProtocolPathEntry;
import java.util.List;
import com.viaversion.viaversion.api.protocol.ProtocolPathKey;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.ProtocolManager;

public class ProtocolManagerImpl implements ProtocolManager
{
    private static final Protocol BASE_PROTOCOL;
    private final Object2ObjectMap<ProtocolVersion, Object2ObjectMap<ProtocolVersion, Protocol>> registryMap;
    private final Map<Class<? extends Protocol>, Protocol<?, ?, ?, ?>> protocols;
    private final Map<ProtocolPathKey, List<ProtocolPathEntry>> pathCache;
    private final Set<ProtocolVersion> supportedVersions;
    private final List<Pair<Range<ProtocolVersion>, Protocol>> serverboundBaseProtocols;
    private final List<Pair<Range<ProtocolVersion>, Protocol>> clientboundBaseProtocols;
    private final ReadWriteLock mappingLoaderLock;
    private Map<Class<? extends Protocol>, CompletableFuture<Void>> mappingLoaderFutures;
    private ThreadPoolExecutor mappingLoaderExecutor;
    private boolean mappingsLoaded;
    private ServerProtocolVersion serverProtocolVersion;
    private int maxPathDeltaIncrease;
    private int maxProtocolPathSize;
    
    public ProtocolManagerImpl() {
        this.registryMap = new Object2ObjectOpenHashMap<ProtocolVersion, Object2ObjectMap<ProtocolVersion, Protocol>>(32);
        this.protocols = new HashMap<Class<? extends Protocol>, Protocol<?, ?, ?, ?>>(64);
        this.pathCache = new ConcurrentHashMap<ProtocolPathKey, List<ProtocolPathEntry>>();
        this.supportedVersions = new HashSet<ProtocolVersion>();
        this.serverboundBaseProtocols = Lists.newCopyOnWriteArrayList();
        this.clientboundBaseProtocols = Lists.newCopyOnWriteArrayList();
        this.mappingLoaderLock = new ReentrantReadWriteLock();
        this.mappingLoaderFutures = new HashMap<Class<? extends Protocol>, CompletableFuture<Void>>();
        this.serverProtocolVersion = new ServerProtocolVersionSingleton(ProtocolVersion.unknown);
        this.maxProtocolPathSize = 50;
        final ThreadFactory threadFactory = new ThreadFactoryBuilder().setNameFormat("Via-Mappingloader-%d").build();
        (this.mappingLoaderExecutor = new ThreadPoolExecutor(12, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue<Runnable>(), threadFactory)).allowCoreThreadTimeOut(true);
    }
    
    public void registerProtocols() {
        ProtocolManagerImpl.BASE_PROTOCOL.initialize();
        ProtocolManagerImpl.BASE_PROTOCOL.register(Via.getManager().getProviders());
        this.registerBaseProtocol(Direction.CLIENTBOUND, new ClientboundBaseProtocol1_7(), (Range<ProtocolVersion>)Range.atLeast((Comparable)ProtocolVersion.v1_7_2));
        this.registerBaseProtocol(Direction.SERVERBOUND, new ServerboundBaseProtocol1_7(), (Range<ProtocolVersion>)Range.atLeast((Comparable)ProtocolVersion.v1_7_2));
        this.registerProtocol(new Protocol1_8To1_9(), ProtocolVersion.v1_9, ProtocolVersion.v1_8);
        this.registerProtocol(new Protocol1_9To1_9_1(), Arrays.asList(ProtocolVersion.v1_9_1, ProtocolVersion.v1_9_2), ProtocolVersion.v1_9);
        this.registerProtocol(new Protocol1_9_1To1_9_3(), ProtocolVersion.v1_9_3, ProtocolVersion.v1_9_2);
        this.registerProtocol(new Protocol1_9_3To1_10(), ProtocolVersion.v1_10, ProtocolVersion.v1_9_3);
        this.registerProtocol(new Protocol1_10To1_11(), ProtocolVersion.v1_11, ProtocolVersion.v1_10);
        this.registerProtocol(new Protocol1_11To1_11_1(), ProtocolVersion.v1_11_1, ProtocolVersion.v1_11);
        this.registerProtocol(new Protocol1_11_1To1_12(), ProtocolVersion.v1_12, ProtocolVersion.v1_11_1);
        this.registerProtocol(new Protocol1_12To1_12_1(), ProtocolVersion.v1_12_1, ProtocolVersion.v1_12);
        this.registerProtocol(new Protocol1_12_1To1_12_2(), ProtocolVersion.v1_12_2, ProtocolVersion.v1_12_1);
        this.registerProtocol(new Protocol1_12_2To1_13(), ProtocolVersion.v1_13, ProtocolVersion.v1_12_2);
        this.registerProtocol(new Protocol1_13To1_13_1(), ProtocolVersion.v1_13_1, ProtocolVersion.v1_13);
        this.registerProtocol(new Protocol1_13_1To1_13_2(), ProtocolVersion.v1_13_2, ProtocolVersion.v1_13_1);
        this.registerProtocol(new Protocol1_13_2To1_14(), ProtocolVersion.v1_14, ProtocolVersion.v1_13_2);
        this.registerProtocol(new Protocol1_14To1_14_1(), ProtocolVersion.v1_14_1, ProtocolVersion.v1_14);
        this.registerProtocol(new Protocol1_14_1To1_14_2(), ProtocolVersion.v1_14_2, ProtocolVersion.v1_14_1);
        this.registerProtocol(new Protocol1_14_2To1_14_3(), ProtocolVersion.v1_14_3, ProtocolVersion.v1_14_2);
        this.registerProtocol(new Protocol1_14_3To1_14_4(), ProtocolVersion.v1_14_4, ProtocolVersion.v1_14_3);
        this.registerProtocol(new Protocol1_14_4To1_15(), ProtocolVersion.v1_15, ProtocolVersion.v1_14_4);
        this.registerProtocol(new Protocol1_15To1_15_1(), ProtocolVersion.v1_15_1, ProtocolVersion.v1_15);
        this.registerProtocol(new Protocol1_15_1To1_15_2(), ProtocolVersion.v1_15_2, ProtocolVersion.v1_15_1);
        this.registerProtocol(new Protocol1_15_2To1_16(), ProtocolVersion.v1_16, ProtocolVersion.v1_15_2);
        this.registerProtocol(new Protocol1_16To1_16_1(), ProtocolVersion.v1_16_1, ProtocolVersion.v1_16);
        this.registerProtocol(new Protocol1_16_1To1_16_2(), ProtocolVersion.v1_16_2, ProtocolVersion.v1_16_1);
        this.registerProtocol(new Protocol1_16_2To1_16_3(), ProtocolVersion.v1_16_3, ProtocolVersion.v1_16_2);
        this.registerProtocol(new Protocol1_16_3To1_16_4(), ProtocolVersion.v1_16_4, ProtocolVersion.v1_16_3);
        this.registerProtocol(new Protocol1_16_4To1_17(), ProtocolVersion.v1_17, ProtocolVersion.v1_16_4);
        this.registerProtocol(new Protocol1_17To1_17_1(), ProtocolVersion.v1_17_1, ProtocolVersion.v1_17);
        this.registerProtocol(new Protocol1_17_1To1_18(), ProtocolVersion.v1_18, ProtocolVersion.v1_17_1);
        this.registerProtocol(new Protocol1_18To1_18_2(), ProtocolVersion.v1_18_2, ProtocolVersion.v1_18);
        this.registerProtocol(new Protocol1_18_2To1_19(), ProtocolVersion.v1_19, ProtocolVersion.v1_18_2);
        this.registerProtocol(new Protocol1_19To1_19_1(), ProtocolVersion.v1_19_1, ProtocolVersion.v1_19);
        this.registerProtocol(new Protocol1_19_1To1_19_3(), ProtocolVersion.v1_19_3, ProtocolVersion.v1_19_1);
        this.registerProtocol(new Protocol1_19_3To1_19_4(), ProtocolVersion.v1_19_4, ProtocolVersion.v1_19_3);
        this.registerProtocol(new Protocol1_19_4To1_20(), ProtocolVersion.v1_20, ProtocolVersion.v1_19_4);
        this.registerProtocol(new Protocol1_20To1_20_2(), ProtocolVersion.v1_20_2, ProtocolVersion.v1_20);
        this.registerProtocol(new Protocol1_20_2To1_20_3(), ProtocolVersion.v1_20_3, ProtocolVersion.v1_20_2);
        this.registerProtocol(new Protocol1_20_3To1_20_5(), ProtocolVersion.v1_20_5, ProtocolVersion.v1_20_3);
        this.registerProtocol(new Protocol1_20_5To1_21(), ProtocolVersion.v1_21, ProtocolVersion.v1_20_5);
        this.registerProtocol(new Protocol1_21To1_21_2(), ProtocolVersion.v1_21_2, ProtocolVersion.v1_21);
        this.registerProtocol(new Protocol1_21_2To1_21_4(), ProtocolVersion.v1_21_4, ProtocolVersion.v1_21_2);
    }
    
    @Override
    public void registerProtocol(final Protocol protocol, final ProtocolVersion clientVersion, final ProtocolVersion serverVersion) {
        this.registerProtocol(protocol, Collections.singletonList(clientVersion), serverVersion);
    }
    
    @Override
    public void registerProtocol(final Protocol protocol, final List<ProtocolVersion> supportedClientVersion, final ProtocolVersion serverVersion) {
        protocol.initialize();
        if (!this.pathCache.isEmpty()) {
            this.pathCache.clear();
        }
        this.protocols.put(protocol.getClass(), protocol);
        for (final ProtocolVersion clientVersion : supportedClientVersion) {
            Preconditions.checkArgument(!clientVersion.equals(serverVersion));
            final Object2ObjectMap<ProtocolVersion, Protocol> protocolMap = this.registryMap.computeIfAbsent(clientVersion, s -> new Object2ObjectOpenHashMap(2));
            protocolMap.put(serverVersion, protocol);
        }
        protocol.register(Via.getManager().getProviders());
        if (Via.getManager().isInitialized()) {
            this.refreshVersions();
        }
        if (protocol.hasMappingDataToLoad()) {
            if (this.mappingLoaderExecutor != null) {
                final Class<? extends Protocol> class1 = protocol.getClass();
                Objects.requireNonNull(protocol);
                this.addMappingLoaderFuture(class1, protocol::loadMappingData);
            }
            else {
                protocol.loadMappingData();
            }
        }
    }
    
    @Override
    public void registerBaseProtocol(final Direction direction, final Protocol baseProtocol, final Range<ProtocolVersion> supportedProtocols) {
        Preconditions.checkArgument(baseProtocol.isBaseProtocol(), (Object)"Protocol is not a base protocol");
        final ProtocolVersion lower = supportedProtocols.hasLowerBound() ? ((ProtocolVersion)supportedProtocols.lowerEndpoint()) : null;
        final ProtocolVersion upper = supportedProtocols.hasUpperBound() ? ((ProtocolVersion)supportedProtocols.upperEndpoint()) : null;
        Preconditions.checkArgument(lower == null || lower.getVersionType() != VersionType.SPECIAL, (Object)"Base protocol versions cannot contain a special version");
        Preconditions.checkArgument(upper == null || upper.getVersionType() != VersionType.SPECIAL, (Object)"Base protocol versions cannot contain a special version");
        baseProtocol.initialize();
        if (direction == Direction.SERVERBOUND) {
            this.serverboundBaseProtocols.add(new Pair<Range<ProtocolVersion>, Protocol>(supportedProtocols, baseProtocol));
        }
        else {
            this.clientboundBaseProtocols.add(new Pair<Range<ProtocolVersion>, Protocol>(supportedProtocols, baseProtocol));
        }
        baseProtocol.register(Via.getManager().getProviders());
        if (Via.getManager().isInitialized()) {
            this.refreshVersions();
        }
    }
    
    public void refreshVersions() {
        this.supportedVersions.clear();
        this.supportedVersions.add(this.serverProtocolVersion.lowestSupportedProtocolVersion());
        for (final ProtocolVersion version : ProtocolVersion.getProtocols()) {
            final List<ProtocolPathEntry> protocolPath = this.getProtocolPath(version, this.serverProtocolVersion.lowestSupportedProtocolVersion());
            if (protocolPath == null) {
                continue;
            }
            this.supportedVersions.add(version);
            for (final ProtocolPathEntry pathEntry : protocolPath) {
                this.supportedVersions.add(pathEntry.outputProtocolVersion());
            }
        }
    }
    
    @Override
    public List<ProtocolPathEntry> getProtocolPath(final ProtocolVersion clientVersion, final ProtocolVersion serverVersion) {
        if (clientVersion == serverVersion) {
            return null;
        }
        final ProtocolPathKey protocolKey = new ProtocolPathKeyImpl(clientVersion, serverVersion);
        final List<ProtocolPathEntry> protocolList = this.pathCache.get(protocolKey);
        if (protocolList != null) {
            return protocolList.isEmpty() ? null : protocolList;
        }
        final Object2ObjectSortedMap<ProtocolVersion, Protocol> outputPath = this.getProtocolPath(new Object2ObjectLinkedOpenHashMap<ProtocolVersion, Protocol>(), clientVersion, serverVersion);
        if (outputPath == null) {
            this.pathCache.put(protocolKey, List.of());
            return null;
        }
        final List<ProtocolPathEntry> path = new ArrayList<ProtocolPathEntry>(outputPath.size());
        for (final Map.Entry<ProtocolVersion, Protocol> entry : outputPath.entrySet()) {
            path.add(new ProtocolPathEntryImpl(entry.getKey(), entry.getValue()));
        }
        this.pathCache.put(protocolKey, path);
        return path;
    }
    
    @Override
    public <C extends ClientboundPacketType, S extends ServerboundPacketType> VersionedPacketTransformer<C, S> createPacketTransformer(final ProtocolVersion inputVersion, final Class<C> clientboundPacketsClass, final Class<S> serverboundPacketsClass) {
        Preconditions.checkArgument(clientboundPacketsClass != ClientboundPacketType.class && serverboundPacketsClass != ServerboundPacketType.class);
        return new VersionedPacketTransformerImpl<C, S>(inputVersion, clientboundPacketsClass, serverboundPacketsClass);
    }
    
    private Object2ObjectSortedMap<ProtocolVersion, Protocol> getProtocolPath(final Object2ObjectSortedMap<ProtocolVersion, Protocol> current, final ProtocolVersion clientVersion, final ProtocolVersion serverVersion) {
        if (current.size() > this.maxProtocolPathSize) {
            return null;
        }
        final Object2ObjectMap<ProtocolVersion, Protocol> toServerProtocolMap = this.registryMap.get(clientVersion);
        if (toServerProtocolMap == null) {
            return null;
        }
        final Protocol protocol = toServerProtocolMap.get(serverVersion);
        if (protocol != null) {
            current.put(serverVersion, protocol);
            return current;
        }
        Object2ObjectSortedMap<ProtocolVersion, Protocol> shortest = null;
        for (final Map.Entry<ProtocolVersion, Protocol> entry : toServerProtocolMap.entrySet()) {
            final ProtocolVersion translatedToVersion = entry.getKey();
            if (current.containsKey(translatedToVersion)) {
                continue;
            }
            if (this.maxPathDeltaIncrease != -1 && translatedToVersion.getVersionType() == clientVersion.getVersionType()) {
                final int delta = Math.abs(serverVersion.getVersion() - translatedToVersion.getVersion()) - Math.abs(serverVersion.getVersion() - clientVersion.getVersion());
                if (delta > this.maxPathDeltaIncrease) {
                    continue;
                }
            }
            Object2ObjectSortedMap<ProtocolVersion, Protocol> newCurrent = new Object2ObjectLinkedOpenHashMap<ProtocolVersion, Protocol>(current);
            newCurrent.put(translatedToVersion, entry.getValue());
            newCurrent = this.getProtocolPath(newCurrent, translatedToVersion, serverVersion);
            if (newCurrent == null || (shortest != null && newCurrent.size() >= shortest.size())) {
                continue;
            }
            shortest = newCurrent;
        }
        return shortest;
    }
    
    @Override
    public <T extends Protocol> T getProtocol(final Class<T> protocolClass) {
        return (T)this.protocols.get(protocolClass);
    }
    
    @Override
    public Protocol getProtocol(final ProtocolVersion clientVersion, final ProtocolVersion serverVersion) {
        final Object2ObjectMap<ProtocolVersion, Protocol> map = this.registryMap.get(clientVersion);
        return (map != null) ? map.get(serverVersion) : null;
    }
    
    @Override
    public List<Protocol> getBaseProtocols(final ProtocolVersion clientVersion, final ProtocolVersion serverVersion) {
        final List<Protocol> list = new ArrayList<Protocol>();
        if (clientVersion != null) {
            for (final Pair<Range<ProtocolVersion>, Protocol> rangeProtocol : this.serverboundBaseProtocols) {
                if (rangeProtocol.key().contains((Comparable)clientVersion)) {
                    list.add(rangeProtocol.value());
                }
            }
        }
        if (serverVersion != null) {
            for (final Pair<Range<ProtocolVersion>, Protocol> rangeProtocol : this.clientboundBaseProtocols) {
                if (rangeProtocol.key().contains((Comparable)serverVersion)) {
                    list.add(rangeProtocol.value());
                }
            }
        }
        return list;
    }
    
    @Override
    public Collection<Protocol<?, ?, ?, ?>> getProtocols() {
        return Collections.unmodifiableCollection((Collection<? extends Protocol<?, ?, ?, ?>>)this.protocols.values());
    }
    
    @Override
    public ServerProtocolVersion getServerProtocolVersion() {
        return this.serverProtocolVersion;
    }
    
    public void setServerProtocol(final ServerProtocolVersion serverProtocolVersion) {
        this.serverProtocolVersion = serverProtocolVersion;
    }
    
    @Override
    public boolean isWorkingPipe() {
        for (final Object2ObjectMap<ProtocolVersion, Protocol> map : this.registryMap.values()) {
            for (final ProtocolVersion protocolVersion : this.serverProtocolVersion.supportedProtocolVersions()) {
                if (map.containsKey(protocolVersion)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public SortedSet<ProtocolVersion> getSupportedVersions() {
        return Collections.unmodifiableSortedSet(new TreeSet<ProtocolVersion>(this.supportedVersions));
    }
    
    @Override
    public void setMaxPathDeltaIncrease(final int maxPathDeltaIncrease) {
        this.maxPathDeltaIncrease = Math.max(-1, maxPathDeltaIncrease);
    }
    
    @Override
    public int getMaxPathDeltaIncrease() {
        return this.maxPathDeltaIncrease;
    }
    
    @Override
    public int getMaxProtocolPathSize() {
        return this.maxProtocolPathSize;
    }
    
    @Override
    public void setMaxProtocolPathSize(final int maxProtocolPathSize) {
        this.maxProtocolPathSize = maxProtocolPathSize;
    }
    
    @Override
    public Protocol getBaseProtocol() {
        return ProtocolManagerImpl.BASE_PROTOCOL;
    }
    
    @Override
    public void completeMappingDataLoading(final Class<? extends Protocol> protocolClass) {
        if (this.mappingsLoaded) {
            return;
        }
        final CompletableFuture<Void> future = this.getMappingLoaderFuture(protocolClass);
        if (future != null) {
            future.join();
        }
    }
    
    @Override
    public boolean checkForMappingCompletion() {
        this.mappingLoaderLock.readLock().lock();
        try {
            if (this.mappingsLoaded) {
                return false;
            }
            for (final CompletableFuture<Void> future : this.mappingLoaderFutures.values()) {
                if (!future.isDone()) {
                    return false;
                }
            }
            this.shutdownLoaderExecutor();
            return true;
        }
        finally {
            this.mappingLoaderLock.readLock().unlock();
        }
    }
    
    @Override
    public void addMappingLoaderFuture(final Class<? extends Protocol> protocolClass, final Runnable runnable) {
        final CompletableFuture<Void> future = CompletableFuture.runAsync(runnable, this.mappingLoaderExecutor).exceptionally((Function<Throwable, ? extends Void>)this.mappingLoaderThrowable(protocolClass));
        this.mappingLoaderLock.writeLock().lock();
        try {
            this.mappingLoaderFutures.put(protocolClass, future);
        }
        finally {
            this.mappingLoaderLock.writeLock().unlock();
        }
    }
    
    @Override
    public void addMappingLoaderFuture(final Class<? extends Protocol> protocolClass, final Class<? extends Protocol> dependsOn, final Runnable runnable) {
        final CompletableFuture<Void> future = this.getMappingLoaderFuture(dependsOn).whenCompleteAsync((v, throwable) -> runnable.run(), (Executor)this.mappingLoaderExecutor).exceptionally((Function<Throwable, ? extends Void>)this.mappingLoaderThrowable(protocolClass));
        this.mappingLoaderLock.writeLock().lock();
        try {
            this.mappingLoaderFutures.put(protocolClass, future);
        }
        finally {
            this.mappingLoaderLock.writeLock().unlock();
        }
    }
    
    @Override
    public CompletableFuture<Void> getMappingLoaderFuture(final Class<? extends Protocol> protocolClass) {
        this.mappingLoaderLock.readLock().lock();
        try {
            return this.mappingsLoaded ? null : this.mappingLoaderFutures.get(protocolClass);
        }
        finally {
            this.mappingLoaderLock.readLock().unlock();
        }
    }
    
    @Override
    public PacketWrapper createPacketWrapper(final PacketType packetType, final ByteBuf buf, final UserConnection connection) {
        return new PacketWrapperImpl(packetType, buf, connection);
    }
    
    @Deprecated
    @Override
    public PacketWrapper createPacketWrapper(final int packetId, final ByteBuf buf, final UserConnection connection) {
        return new PacketWrapperImpl(packetId, buf, connection);
    }
    
    @Override
    public boolean hasLoadedMappings() {
        return this.mappingsLoaded;
    }
    
    public void shutdownLoaderExecutor() {
        Preconditions.checkArgument(!this.mappingsLoaded);
        Via.getPlatform().getLogger().info("Finished mapping loading, shutting down loader executor.");
        this.mappingsLoaded = true;
        this.mappingLoaderExecutor.shutdown();
        this.mappingLoaderExecutor = null;
        this.mappingLoaderFutures.clear();
        this.mappingLoaderFutures = null;
        MappingDataLoader.INSTANCE.clearCache();
    }
    
    private Function<Throwable, Void> mappingLoaderThrowable(final Class<? extends Protocol> protocolClass) {
        return (Function<Throwable, Void>)(throwable -> {
            Via.getPlatform().getLogger().log(Level.SEVERE, "Error during mapping loading of " + protocolClass.getSimpleName(), throwable);
            return null;
        });
    }
    
    static {
        BASE_PROTOCOL = new InitialBaseProtocol();
    }
}
