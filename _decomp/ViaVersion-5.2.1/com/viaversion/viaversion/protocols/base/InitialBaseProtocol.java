// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.base;

import com.viaversion.viaversion.protocols.base.packet.BasePacketTypesProvider;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypesProvider;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocol.version.BaseVersionProvider;
import com.viaversion.viaversion.api.platform.providers.ViaProviders;
import java.util.Iterator;
import com.viaversion.viaversion.api.protocol.ProtocolPipeline;
import com.viaversion.viaversion.api.protocol.ProtocolManager;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import com.viaversion.viaversion.exception.CancelException;
import java.util.List;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import com.viaversion.viaversion.api.protocol.ProtocolPathEntry;
import com.viaversion.viaversion.protocol.RedirectProtocolVersion;
import com.viaversion.viaversion.api.protocol.version.VersionType;
import java.util.Collection;
import com.viaversion.viaversion.api.protocol.Protocol;
import java.util.ArrayList;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.version.VersionProvider;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.base.packet.BaseServerboundPacket;
import com.viaversion.viaversion.protocols.base.packet.BaseClientboundPacket;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class InitialBaseProtocol extends AbstractProtocol<BaseClientboundPacket, BaseClientboundPacket, BaseServerboundPacket, BaseServerboundPacket>
{
    private static final int STATUS_INTENT = 1;
    private static final int LOGIN_INTENT = 2;
    private static final int TRANSFER_INTENT = 3;
    
    public InitialBaseProtocol() {
        super(BaseClientboundPacket.class, BaseClientboundPacket.class, BaseServerboundPacket.class, BaseServerboundPacket.class);
    }
    
    @Override
    protected void registerPackets() {
        ((AbstractProtocol<CU, CM, SM, ServerboundHandshakePackets>)this).registerServerbound(ServerboundHandshakePackets.CLIENT_INTENTION, wrapper -> {
            final int protocolVersion = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            wrapper.passthrough(Types.STRING);
            wrapper.passthrough((Type<Object>)Types.UNSIGNED_SHORT);
            final int state = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            final VersionProvider versionProvider = Via.getManager().getProviders().get(VersionProvider.class);
            if (versionProvider == null) {
                wrapper.user().setActive(false);
            }
            else {
                final ProtocolInfo info = wrapper.user().getProtocolInfo();
                info.setProtocolVersion(ProtocolVersion.getProtocol(protocolVersion));
                final ProtocolVersion clientVersion = versionProvider.getClientProtocol(wrapper.user());
                if (clientVersion != null) {
                    info.setProtocolVersion(clientVersion);
                }
                ProtocolVersion serverProtocol;
                try {
                    serverProtocol = versionProvider.getClosestServerProtocol(wrapper.user());
                }
                catch (final Exception e) {
                    throw new RuntimeException("Error getting server protocol", e);
                }
                info.setServerProtocolVersion(serverProtocol);
                final ProtocolManager protocolManager = Via.getManager().getProtocolManager();
                final List<ProtocolPathEntry> protocolPath = protocolManager.getProtocolPath(info.protocolVersion(), serverProtocol);
                final ProtocolPipeline pipeline = info.getPipeline();
                final ArrayList<Protocol> alreadyAdded = new ArrayList<Protocol>(pipeline.pipes());
                ProtocolVersion clientboundBaseProtocolVersion = null;
                if (serverProtocol.getVersionType() != VersionType.SPECIAL) {
                    clientboundBaseProtocolVersion = serverProtocol;
                }
                else if (serverProtocol instanceof final RedirectProtocolVersion version) {
                    clientboundBaseProtocolVersion = version.getBaseProtocolVersion();
                }
                protocolManager.getBaseProtocols(info.protocolVersion(), clientboundBaseProtocolVersion).iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Protocol protocol = iterator.next();
                    pipeline.add(protocol);
                }
                if (protocolPath != null) {
                    final ArrayList protocols = new ArrayList<Protocol>(protocolPath.size());
                    protocolPath.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final ProtocolPathEntry entry = iterator2.next();
                        protocols.add(entry.protocol());
                        protocolManager.completeMappingDataLoading(entry.protocol().getClass());
                    }
                    pipeline.add((Collection<Protocol>)protocols);
                    wrapper.set(Types.VAR_INT, 0, serverProtocol.getOriginalVersion());
                }
                if (state == 3 && serverProtocol.olderThan(ProtocolVersion.v1_20_5)) {
                    wrapper.set(Types.VAR_INT, 1, 2);
                }
                try {
                    final ArrayList protocols2 = new ArrayList<Protocol>(pipeline.pipes());
                    protocols2.removeAll(alreadyAdded);
                    wrapper.resetReader();
                    wrapper.apply(Direction.SERVERBOUND, State.HANDSHAKE, protocols2);
                }
                catch (final CancelException e2) {
                    wrapper.cancel();
                }
                if (Via.getManager().isDebug()) {
                    Via.getPlatform().getLogger().info("User connected with protocol: " + info.protocolVersion() + " and serverProtocol: " + info.serverProtocolVersion());
                    Via.getPlatform().getLogger().info("Protocol pipeline: " + pipeline.pipes());
                }
                if (state == 1) {
                    info.setState(State.STATUS);
                }
                else if (state == 2 || state == 3) {
                    info.setState(State.LOGIN);
                }
            }
        });
    }
    
    @Override
    public boolean isBaseProtocol() {
        return true;
    }
    
    @Override
    public void register(final ViaProviders providers) {
        providers.register((Class<BaseVersionProvider>)VersionProvider.class, new BaseVersionProvider());
    }
    
    @Override
    public void transform(final Direction direction, final State state, final PacketWrapper packetWrapper) throws InformativeException, CancelException {
        super.transform(direction, state, packetWrapper);
        if (direction == Direction.SERVERBOUND && state == State.HANDSHAKE && packetWrapper.getId() != 0) {
            packetWrapper.user().setActive(false);
        }
    }
    
    @Override
    protected PacketTypesProvider<BaseClientboundPacket, BaseClientboundPacket, BaseServerboundPacket, BaseServerboundPacket> createPacketTypesProvider() {
        return BasePacketTypesProvider.INSTANCE;
    }
}
