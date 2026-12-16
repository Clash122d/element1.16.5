// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol;

import com.viaversion.viaversion.exception.CancelException;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.packet.provider.SimplePacketTypesProvider;
import com.viaversion.viaversion.util.ProtocolUtil;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.rewriter.MappingDataListener;
import com.viaversion.viaversion.api.rewriter.Rewriter;
import java.util.Iterator;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import com.viaversion.viaversion.api.protocol.packet.mapping.PacketMapping;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypeMap;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import com.viaversion.viaversion.util.ProtocolLogger;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.packet.mapping.PacketMappings;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypesProvider;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public abstract class AbstractProtocol<CU extends ClientboundPacketType, CM extends ClientboundPacketType, SM extends ServerboundPacketType, SU extends ServerboundPacketType> implements Protocol<CU, CM, SM, SU>
{
    protected final Class<CU> unmappedClientboundPacketType;
    protected final Class<CM> mappedClientboundPacketType;
    protected final Class<SM> mappedServerboundPacketType;
    protected final Class<SU> unmappedServerboundPacketType;
    protected final PacketTypesProvider<CU, CM, SM, SU> packetTypesProvider;
    protected final PacketMappings clientboundMappings;
    protected final PacketMappings serverboundMappings;
    private final Map<Class<?>, Object> storedObjects;
    private boolean initialized;
    private ProtocolLogger logger;
    
    @Deprecated
    protected AbstractProtocol() {
        this(null, null, null, null);
    }
    
    protected AbstractProtocol(final Class<CU> unmappedClientboundPacketType, final Class<CM> mappedClientboundPacketType, final Class<SM> mappedServerboundPacketType, final Class<SU> unmappedServerboundPacketType) {
        this.storedObjects = new HashMap<Class<?>, Object>();
        this.unmappedClientboundPacketType = unmappedClientboundPacketType;
        this.mappedClientboundPacketType = mappedClientboundPacketType;
        this.mappedServerboundPacketType = mappedServerboundPacketType;
        this.unmappedServerboundPacketType = unmappedServerboundPacketType;
        this.packetTypesProvider = this.createPacketTypesProvider();
        this.clientboundMappings = this.createClientboundPacketMappings();
        this.serverboundMappings = this.createServerboundPacketMappings();
    }
    
    @Override
    public final void initialize() {
        Preconditions.checkArgument(!this.initialized, (Object)"Protocol has already been initialized");
        this.initialized = true;
        if (this.getLogger() == null) {
            this.logger = new ProtocolLogger(this.getClass());
        }
        this.registerPackets();
        this.registerConfigurationChangeHandlers();
        if (this.unmappedClientboundPacketType != null && this.mappedClientboundPacketType != null && this.unmappedClientboundPacketType != this.mappedClientboundPacketType) {
            this.registerPacketIdChanges((Map<State, PacketTypeMap<ClientboundPacketType>>)this.packetTypesProvider.unmappedClientboundPacketTypes(), (Map<State, PacketTypeMap<ClientboundPacketType>>)this.packetTypesProvider.mappedClientboundPacketTypes(), this::hasRegisteredClientbound, this::registerClientbound);
        }
        if (this.mappedServerboundPacketType != null && this.unmappedServerboundPacketType != null && this.mappedServerboundPacketType != this.unmappedServerboundPacketType) {
            this.registerPacketIdChanges((Map<State, PacketTypeMap<ServerboundPacketType>>)this.packetTypesProvider.unmappedServerboundPacketTypes(), (Map<State, PacketTypeMap<ServerboundPacketType>>)this.packetTypesProvider.mappedServerboundPacketTypes(), this::hasRegisteredServerbound, this::registerServerbound);
        }
    }
    
    protected void registerConfigurationChangeHandlers() {
        final SU configurationAcknowledgedPacket = this.configurationAcknowledgedPacket();
        if (configurationAcknowledgedPacket != null) {
            this.appendServerbound(configurationAcknowledgedPacket, this.setClientStateHandler(State.CONFIGURATION));
        }
        final CU startConfigurationPacket = this.startConfigurationPacket();
        if (startConfigurationPacket != null) {
            this.appendClientbound(startConfigurationPacket, this.setServerStateHandler(State.CONFIGURATION));
        }
        final SU finishConfigurationPacket = this.serverboundFinishConfigurationPacket();
        if (finishConfigurationPacket != null) {
            this.appendServerbound(finishConfigurationPacket, this.setClientStateHandler(State.PLAY));
        }
        final CU clientboundFinishConfigurationPacket = this.clientboundFinishConfigurationPacket();
        if (clientboundFinishConfigurationPacket != null) {
            this.appendClientbound(clientboundFinishConfigurationPacket, this.setServerStateHandler(State.PLAY));
        }
    }
    
    @Override
    public void appendClientbound(final CU type, final PacketHandler handler) {
        final PacketMapping mapping = this.clientboundMappings.mappedPacket(type.state(), type.getId());
        if (mapping != null) {
            mapping.appendHandler(handler);
        }
        else {
            this.registerClientbound(type, handler);
        }
    }
    
    @Override
    public void appendServerbound(final SU type, final PacketHandler handler) {
        final PacketMapping mapping = this.serverboundMappings.mappedPacket(type.state(), type.getId());
        if (mapping != null) {
            mapping.appendHandler(handler);
        }
        else {
            this.registerServerbound(type, handler);
        }
    }
    
    private <U extends PacketType, M extends PacketType> void registerPacketIdChanges(final Map<State, PacketTypeMap<U>> unmappedPacketTypes, final Map<State, PacketTypeMap<M>> mappedPacketTypes, final Predicate<U> registeredPredicate, final BiConsumer<U, M> registerConsumer) {
        for (final Map.Entry<State, PacketTypeMap<M>> entry : mappedPacketTypes.entrySet()) {
            final PacketTypeMap<M> mappedTypes = entry.getValue();
            final PacketTypeMap<U> unmappedTypes = unmappedPacketTypes.get(entry.getKey());
            for (final U unmappedType : unmappedTypes.types()) {
                final M mappedType = mappedTypes.typeByName(unmappedType.getName());
                if (mappedType == null) {
                    Preconditions.checkArgument(registeredPredicate.test(unmappedType), "Packet %s in %s has no mapping - it needs to be manually cancelled or remapped", new Object[] { unmappedType, this.getClass() });
                }
                else {
                    if (unmappedType.getId() == mappedType.getId() || registeredPredicate.test(unmappedType)) {
                        continue;
                    }
                    registerConsumer.accept(unmappedType, mappedType);
                }
            }
        }
    }
    
    public void registerFinishConfiguration(final CU packetType, final PacketHandler handler) {
        this.registerClientbound(packetType, wrapper -> {
            wrapper.user().getProtocolInfo().setServerState(State.CONFIGURATION);
            handler.handle(wrapper);
        });
    }
    
    @Override
    public final void loadMappingData() {
        this.getMappingData().load();
        this.onMappingDataLoaded();
    }
    
    protected void registerPackets() {
        this.callRegister(this.getEntityRewriter());
        this.callRegister(this.getItemRewriter());
    }
    
    protected void onMappingDataLoaded() {
        this.callOnMappingDataLoaded(this.getEntityRewriter());
        this.callOnMappingDataLoaded(this.getItemRewriter());
        this.callOnMappingDataLoaded(this.getTagRewriter());
    }
    
    private void callRegister(final Rewriter<?> rewriter) {
        if (rewriter != null) {
            rewriter.register();
        }
    }
    
    private void callOnMappingDataLoaded(final MappingDataListener rewriter) {
        if (rewriter != null) {
            rewriter.onMappingDataLoaded();
        }
    }
    
    protected void addEntityTracker(final UserConnection connection, final EntityTracker tracker) {
        connection.addEntityTracker(this.getClass(), tracker);
    }
    
    protected PacketTypesProvider<CU, CM, SM, SU> createPacketTypesProvider() {
        return new SimplePacketTypesProvider<CU, CM, SM, SU>(ProtocolUtil.packetTypeMap(this.unmappedClientboundPacketType, this.unmappedClientboundPacketType), ProtocolUtil.packetTypeMap(this.mappedClientboundPacketType, this.mappedClientboundPacketType), ProtocolUtil.packetTypeMap(this.mappedServerboundPacketType, this.mappedServerboundPacketType), (Map<State, PacketTypeMap<SU>>)ProtocolUtil.packetTypeMap((Class<SU>)this.unmappedServerboundPacketType, this.unmappedServerboundPacketType));
    }
    
    protected PacketMappings createClientboundPacketMappings() {
        return PacketMappings.arrayMappings();
    }
    
    protected PacketMappings createServerboundPacketMappings() {
        return PacketMappings.arrayMappings();
    }
    
    protected SU configurationAcknowledgedPacket() {
        return this.packetTypesProvider.unmappedServerboundType(State.PLAY, "CONFIGURATION_ACKNOWLEDGED");
    }
    
    protected CU startConfigurationPacket() {
        return this.packetTypesProvider.unmappedClientboundType(State.PLAY, "START_CONFIGURATION");
    }
    
    protected SU serverboundFinishConfigurationPacket() {
        return this.packetTypesProvider.unmappedServerboundType(State.CONFIGURATION, "FINISH_CONFIGURATION");
    }
    
    protected CU clientboundFinishConfigurationPacket() {
        return this.packetTypesProvider.unmappedClientboundType(State.CONFIGURATION, "FINISH_CONFIGURATION");
    }
    
    @Override
    public void registerServerbound(final State state, final int unmappedPacketId, final int mappedPacketId, final PacketHandler handler, final boolean override) {
        Preconditions.checkArgument(unmappedPacketId != -1, (Object)"Unmapped packet id cannot be -1");
        final PacketMapping packetMapping = PacketMapping.of(mappedPacketId, handler);
        if (!override && this.serverboundMappings.hasMapping(state, unmappedPacketId)) {
            Via.getPlatform().getLogger().log(Level.WARNING, unmappedPacketId + " already registered! If this override is intentional, set override to true. Stacktrace: ", (Throwable)new Exception());
        }
        this.serverboundMappings.addMapping(state, unmappedPacketId, packetMapping);
    }
    
    @Override
    public void cancelServerbound(final State state, final int unmappedPacketId) {
        this.registerServerbound(state, unmappedPacketId, unmappedPacketId, PacketWrapper::cancel);
    }
    
    @Override
    public void registerClientbound(final State state, final int unmappedPacketId, final int mappedPacketId, final PacketHandler handler, final boolean override) {
        Preconditions.checkArgument(unmappedPacketId != -1, (Object)"Unmapped packet id cannot be -1");
        final PacketMapping packetMapping = PacketMapping.of(mappedPacketId, handler);
        if (!override && this.clientboundMappings.hasMapping(state, unmappedPacketId)) {
            Via.getPlatform().getLogger().log(Level.WARNING, unmappedPacketId + " already registered! If override is intentional, set override to true. Stacktrace: ", (Throwable)new Exception());
        }
        this.clientboundMappings.addMapping(state, unmappedPacketId, packetMapping);
    }
    
    @Override
    public void cancelClientbound(final State state, final int unmappedPacketId) {
        this.registerClientbound(state, unmappedPacketId, unmappedPacketId, PacketWrapper::cancel);
    }
    
    @Override
    public void registerClientbound(final CU packetType, final PacketHandler handler) {
        final PacketTypeMap<CM> mappedPacketTypes = this.packetTypesProvider.mappedClientboundPacketTypes().get(packetType.state());
        final CM mappedPacketType = mappedPacketType(packetType, mappedPacketTypes, this.unmappedClientboundPacketType, this.mappedClientboundPacketType);
        this.registerClientbound(packetType, mappedPacketType, handler);
    }
    
    @Override
    public void registerClientbound(final CU packetType, final CM mappedPacketType, final PacketHandler handler, final boolean override) {
        this.register(this.clientboundMappings, packetType, mappedPacketType, this.unmappedClientboundPacketType, this.mappedClientboundPacketType, handler, override);
    }
    
    @Override
    public void cancelClientbound(final CU packetType) {
        this.registerClientbound(packetType, null, PacketWrapper::cancel);
    }
    
    @Override
    public void registerServerbound(final SU packetType, final PacketHandler handler) {
        final PacketTypeMap<SM> mappedPacketTypes = this.packetTypesProvider.mappedServerboundPacketTypes().get(packetType.state());
        final SM mappedPacketType = mappedPacketType(packetType, mappedPacketTypes, this.unmappedServerboundPacketType, this.mappedServerboundPacketType);
        this.registerServerbound(packetType, mappedPacketType, handler);
    }
    
    @Override
    public void registerServerbound(final SU packetType, final SM mappedPacketType, final PacketHandler handler, final boolean override) {
        this.register(this.serverboundMappings, packetType, mappedPacketType, this.unmappedServerboundPacketType, this.mappedServerboundPacketType, handler, override);
    }
    
    @Override
    public void cancelServerbound(final SU packetType) {
        this.registerServerbound(packetType, null, PacketWrapper::cancel);
    }
    
    private void register(final PacketMappings packetMappings, final PacketType packetType, final PacketType mappedPacketType, final Class<? extends PacketType> unmappedPacketClass, final Class<? extends PacketType> mappedPacketClass, final PacketHandler handler, final boolean override) {
        checkPacketType(packetType, unmappedPacketClass == null || unmappedPacketClass.isInstance(packetType));
        if (mappedPacketType != null) {
            checkPacketType(mappedPacketType, mappedPacketClass == null || mappedPacketClass.isInstance(mappedPacketType));
            Preconditions.checkArgument(packetType.state() == mappedPacketType.state(), (Object)"Packet type state does not match mapped packet type state");
            Preconditions.checkArgument(packetType.direction() == mappedPacketType.direction(), (Object)"Packet type direction does not match mapped packet type state");
        }
        final PacketMapping packetMapping = PacketMapping.of(mappedPacketType, handler);
        if (!override && packetMappings.hasMapping(packetType)) {
            this.getLogger().log(Level.WARNING, packetType + " already registered! If override is intentional, set override to true. Stacktrace: ", (Throwable)new Exception());
        }
        packetMappings.addMapping(packetType, packetMapping);
    }
    
    private static <U extends PacketType, M extends PacketType> M mappedPacketType(final U packetType, final PacketTypeMap<M> mappedTypes, final Class<U> unmappedPacketTypeClass, final Class<M> mappedPacketTypeClass) {
        Preconditions.checkNotNull((Object)packetType);
        checkPacketType(packetType, unmappedPacketTypeClass == null || unmappedPacketTypeClass.isInstance(packetType));
        if (unmappedPacketTypeClass == mappedPacketTypeClass) {
            return (M)packetType;
        }
        Preconditions.checkNotNull((Object)mappedTypes, "Mapped packet types not provided for state %s of type class %s", new Object[] { packetType.state(), mappedPacketTypeClass });
        final M mappedType = mappedTypes.typeByName(packetType.getName());
        if (mappedType != null) {
            return mappedType;
        }
        throw new IllegalArgumentException("Packet type " + packetType + " in " + packetType.getClass().getSimpleName() + " could not be automatically mapped!");
    }
    
    @Override
    public boolean hasRegisteredClientbound(final State state, final int unmappedPacketId) {
        return this.clientboundMappings.hasMapping(state, unmappedPacketId);
    }
    
    @Override
    public boolean hasRegisteredServerbound(final State state, final int unmappedPacketId) {
        return this.serverboundMappings.hasMapping(state, unmappedPacketId);
    }
    
    @Override
    public void transform(final Direction direction, final State state, final PacketWrapper packetWrapper) throws InformativeException, CancelException {
        final PacketMappings mappings = (direction == Direction.CLIENTBOUND) ? this.clientboundMappings : this.serverboundMappings;
        final int unmappedId = packetWrapper.getId();
        final PacketMapping packetMapping = mappings.mappedPacket(state, unmappedId);
        if (packetMapping == null) {
            return;
        }
        packetMapping.applyType(packetWrapper);
        final PacketHandler handler = packetMapping.handler();
        if (handler != null) {
            try {
                handler.handle(packetWrapper);
            }
            catch (final InformativeException e) {
                e.addSource(handler.getClass());
                this.printRemapError(direction, state, unmappedId, packetWrapper.getId(), e);
                throw e;
            }
            catch (final Exception e2) {
                final InformativeException ex = new InformativeException(e2);
                ex.addSource(handler.getClass());
                this.printRemapError(direction, state, unmappedId, packetWrapper.getId(), ex);
                throw ex;
            }
            if (packetWrapper.isCancelled()) {
                throw CancelException.generate();
            }
        }
    }
    
    @Override
    public ProtocolLogger getLogger() {
        return this.logger;
    }
    
    private void printRemapError(final Direction direction, final State state, final int unmappedPacketId, final int mappedPacketId, final InformativeException e) {
        if (state != State.PLAY && direction == Direction.SERVERBOUND && !Via.getManager().debugHandler().enabled()) {
            e.setShouldBePrinted(false);
            return;
        }
        final PacketType packetType = (PacketType)((direction == Direction.CLIENTBOUND) ? this.packetTypesProvider.unmappedClientboundType(state, unmappedPacketId) : this.packetTypesProvider.unmappedServerboundType(state, unmappedPacketId));
        if (packetType != null) {
            Via.getPlatform().getLogger().warning("ERROR IN " + this.getClass().getSimpleName() + " IN REMAP OF " + packetType + " (" + ProtocolUtil.toNiceHex(unmappedPacketId));
        }
        else {
            Via.getPlatform().getLogger().warning("ERROR IN " + this.getClass().getSimpleName() + " IN REMAP OF " + state + " " + ProtocolUtil.toNiceHex(unmappedPacketId) + "->" + ProtocolUtil.toNiceHex(mappedPacketId));
        }
    }
    
    private static void checkPacketType(final PacketType packetType, final boolean isValid) {
        if (!isValid) {
            throw new IllegalArgumentException("Packet type " + packetType + " in " + packetType.getClass().getSimpleName() + " is taken from the wrong packet types class");
        }
    }
    
    private PacketHandler setClientStateHandler(final State state) {
        return wrapper -> wrapper.user().getProtocolInfo().setClientState(state);
    }
    
    private PacketHandler setServerStateHandler(final State state) {
        return wrapper -> wrapper.user().getProtocolInfo().setServerState(state);
    }
    
    @Override
    public final PacketTypesProvider<CU, CM, SM, SU> getPacketTypesProvider() {
        return this.packetTypesProvider;
    }
    
    @Override
    public <T> T get(final Class<T> objectClass) {
        return (T)this.storedObjects.get(objectClass);
    }
    
    @Override
    public void put(final Object object) {
        this.storedObjects.put(object.getClass(), object);
    }
    
    @Override
    public String toString() {
        return "Protocol:" + this.getClass().getSimpleName();
    }
}
