// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocol;

import java.util.Collections;
import java.util.NoSuchElementException;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import com.viaversion.viaversion.util.ProtocolUtil;
import java.util.logging.Level;
import com.viaversion.viaversion.exception.CancelException;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.debug.DebugHandler;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import java.util.Iterator;
import java.util.Collection;
import com.viaversion.viaversion.api.Via;
import java.util.HashSet;
import java.util.ArrayList;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.Set;
import com.viaversion.viaversion.api.protocol.Protocol;
import java.util.List;
import com.viaversion.viaversion.api.protocol.ProtocolPipeline;
import com.viaversion.viaversion.api.protocol.AbstractSimpleProtocol;

public class ProtocolPipelineImpl extends AbstractSimpleProtocol implements ProtocolPipeline
{
    private final List<Protocol> protocolList;
    private final Set<Class<? extends Protocol>> protocolSet;
    private final UserConnection userConnection;
    private List<Protocol> reversedProtocolList;
    private int baseProtocols;
    
    public ProtocolPipelineImpl(final UserConnection userConnection) {
        this.protocolList = new ArrayList<Protocol>();
        this.protocolSet = new HashSet<Class<? extends Protocol>>();
        this.reversedProtocolList = new ArrayList<Protocol>();
        this.userConnection = userConnection;
        userConnection.getProtocolInfo().setPipeline(this);
        this.registerPackets();
    }
    
    @Override
    protected void registerPackets() {
        this.add(Via.getManager().getProtocolManager().getBaseProtocol());
    }
    
    @Override
    public void init(final UserConnection userConnection) {
        throw new UnsupportedOperationException("ProtocolPipeline can only be initialized once");
    }
    
    @Override
    public void add(final Protocol protocol) {
        this.reversedProtocolList.add(this.baseProtocols, protocol);
        if (protocol.isBaseProtocol()) {
            this.protocolList.add(this.baseProtocols, protocol);
            ++this.baseProtocols;
        }
        else {
            this.protocolList.add(protocol);
        }
        this.protocolSet.add(protocol.getClass());
        protocol.init(this.userConnection);
    }
    
    @Override
    public void add(final Collection<Protocol> protocols) {
        for (final Protocol protocol : protocols) {
            if (protocol.isBaseProtocol()) {
                throw new UnsupportedOperationException("Base protocols cannot be added in bulk");
            }
            protocol.init(this.userConnection);
            this.protocolSet.add(protocol.getClass());
        }
        this.protocolList.addAll(protocols);
        this.refreshReversedList();
    }
    
    private void refreshReversedList() {
        final List<Protocol> reversedProtocols = new ArrayList<Protocol>(this.protocolList.size());
        for (int i = 0; i < this.baseProtocols; ++i) {
            reversedProtocols.add(this.protocolList.get(i));
        }
        for (int i = this.protocolList.size() - 1; i >= this.baseProtocols; --i) {
            reversedProtocols.add(this.protocolList.get(i));
        }
        this.reversedProtocolList = reversedProtocols;
    }
    
    @Override
    public void transform(final Direction direction, final State state, final PacketWrapper packetWrapper) throws InformativeException, CancelException {
        final int originalID = packetWrapper.getId();
        final DebugHandler debugHandler = Via.getManager().debugHandler();
        final boolean debug = debugHandler.enabled();
        if (debug && !debugHandler.logPostPacketTransform() && debugHandler.shouldLog(packetWrapper, direction)) {
            this.logPacket(direction, state, packetWrapper, originalID);
        }
        packetWrapper.apply(direction, state, this.protocolListFor(direction));
        super.transform(direction, state, packetWrapper);
        if (debug && debugHandler.logPostPacketTransform() && debugHandler.shouldLog(packetWrapper, direction)) {
            this.logPacket(direction, state, packetWrapper, originalID);
        }
    }
    
    private List<Protocol> protocolListFor(final Direction direction) {
        return (direction == Direction.SERVERBOUND) ? this.protocolList : this.reversedProtocolList;
    }
    
    private void logPacket(final Direction direction, final State state, final PacketWrapper packetWrapper, final int originalID) {
        final ProtocolInfo protocolInfo = this.userConnection.getProtocolInfo();
        final String actualUsername = protocolInfo.getUsername();
        final String username = (actualUsername != null) ? actualUsername : "";
        Via.getPlatform().getLogger().log(Level.INFO, "{0}{1} {2}: {3} ({4}) -> {5} ({6}) [{7}] {8}", new Object[] { username, direction, state, originalID, ProtocolUtil.toNiceHex(originalID), packetWrapper.getId(), ProtocolUtil.toNiceHex(packetWrapper.getId()), protocolInfo.protocolVersion().getName(), packetWrapper });
    }
    
    @Override
    public boolean contains(final Class<? extends Protocol> protocolClass) {
        return this.protocolSet.contains(protocolClass);
    }
    
    @Override
    public <P extends Protocol> P getProtocol(final Class<P> pipeClass) {
        for (final Protocol protocol : this.protocolList) {
            if (protocol.getClass() == pipeClass) {
                return (P)protocol;
            }
        }
        return null;
    }
    
    @Override
    public List<Protocol> pipes(final Class<? extends Protocol> protocolClass, final boolean skipCurrentPipeline, final Direction direction) {
        final List<Protocol> protocolList = this.protocolListFor(direction);
        final int index = this.indexOf(protocolClass, skipCurrentPipeline, protocolList);
        final List<Protocol> pipes = new ArrayList<Protocol>(this.baseProtocols + protocolList.size() - index);
        for (int i = 0, size = Math.min(index, this.baseProtocols); i < size; ++i) {
            pipes.add(protocolList.get(i));
        }
        for (int i = index, size = protocolList.size(); i < size; ++i) {
            pipes.add(protocolList.get(i));
        }
        return pipes;
    }
    
    private int indexOf(final Class<? extends Protocol> protocolClass, final boolean skipCurrentPipeline, final List<Protocol> protocolList) {
        if (protocolClass == null) {
            return 0;
        }
        int index = -1;
        for (int i = 0; i < protocolList.size(); ++i) {
            if (protocolList.get(i).getClass() == protocolClass) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            throw new NoSuchElementException(protocolClass.getCanonicalName());
        }
        if (skipCurrentPipeline) {
            index = Math.min(index + 1, protocolList.size());
        }
        return index;
    }
    
    @Override
    public List<Protocol> pipes() {
        return (List<Protocol>)Collections.unmodifiableList((List<? extends Protocol>)this.protocolList);
    }
    
    @Override
    public List<Protocol> reversedPipes() {
        return (List<Protocol>)Collections.unmodifiableList((List<? extends Protocol>)this.reversedProtocolList);
    }
    
    @Override
    public int baseProtocolCount() {
        return this.baseProtocols;
    }
    
    @Override
    public boolean hasNonBaseProtocols() {
        return this.protocolList.size() > this.baseProtocols;
    }
    
    @Override
    public void cleanPipes() {
        this.protocolList.clear();
        this.reversedProtocolList.clear();
        this.protocolSet.clear();
        this.baseProtocols = 0;
        this.registerPackets();
    }
    
    @Override
    public String toString() {
        return "ProtocolPipelineImpl{protocolList=" + this.protocolList;
    }
}
