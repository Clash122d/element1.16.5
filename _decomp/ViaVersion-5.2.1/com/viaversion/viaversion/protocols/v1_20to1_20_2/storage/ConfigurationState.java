// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20to1_20_2.storage;

import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.packet.ServerboundPackets1_19_4;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.Protocol1_20To1_20_2;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.Iterator;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import java.util.Objects;
import java.util.ArrayList;
import com.viaversion.nbt.tag.CompoundTag;
import java.util.List;
import com.viaversion.viaversion.api.connection.StorableObject;

public class ConfigurationState implements StorableObject
{
    private static final QueuedPacket[] EMPTY_PACKET_ARRAY;
    private final List<QueuedPacket> packetQueue;
    private BridgePhase bridgePhase;
    private QueuedPacket joinGamePacket;
    private boolean queuedJoinGame;
    private CompoundTag lastDimensionRegistry;
    private ClientInformation clientInformation;
    
    public ConfigurationState() {
        this.packetQueue = new ArrayList<QueuedPacket>();
        this.bridgePhase = BridgePhase.NONE;
    }
    
    public BridgePhase bridgePhase() {
        return this.bridgePhase;
    }
    
    public void setBridgePhase(final BridgePhase bridgePhase) {
        this.bridgePhase = bridgePhase;
    }
    
    public CompoundTag lastDimensionRegistry() {
        return this.lastDimensionRegistry;
    }
    
    public boolean setLastDimensionRegistry(final CompoundTag dimensionRegistry) {
        final boolean equals = Objects.equals(this.lastDimensionRegistry, dimensionRegistry);
        this.lastDimensionRegistry = dimensionRegistry;
        return !equals;
    }
    
    public void setClientInformation(final ClientInformation clientInformation) {
        this.clientInformation = clientInformation;
    }
    
    public void addPacketToQueue(final PacketWrapper wrapper, final boolean clientbound) {
        this.packetQueue.add(this.toQueuedPacket(wrapper, clientbound, false));
    }
    
    private QueuedPacket toQueuedPacket(final PacketWrapper wrapper, final boolean clientbound, final boolean skipCurrentPipeline) {
        final ByteBuf copy = Unpooled.buffer();
        final PacketType packetType = wrapper.getPacketType();
        final int packetId = wrapper.getId();
        wrapper.setId(-1);
        wrapper.writeToBuffer(copy);
        return new QueuedPacket(copy, clientbound, packetType, packetId, skipCurrentPipeline);
    }
    
    public void setJoinGamePacket(final PacketWrapper wrapper) {
        this.joinGamePacket = this.toQueuedPacket(wrapper, true, true);
        this.queuedJoinGame = true;
    }
    
    @Override
    public boolean clearOnServerSwitch() {
        return false;
    }
    
    @Override
    public void onRemove() {
        for (final QueuedPacket packet : this.packetQueue) {
            packet.buf().release();
        }
        if (this.joinGamePacket != null) {
            this.joinGamePacket.buf().release();
        }
    }
    
    public void sendQueuedPackets(final UserConnection connection) {
        final boolean hasJoinGamePacket = this.joinGamePacket != null;
        if (hasJoinGamePacket) {
            this.packetQueue.add(0, this.joinGamePacket);
            this.joinGamePacket = null;
        }
        final PacketWrapper clientInformationPacket = this.clientInformationPacket(connection);
        if (clientInformationPacket != null) {
            this.packetQueue.add(hasJoinGamePacket ? 1 : 0, this.toQueuedPacket(clientInformationPacket, false, true));
        }
        final QueuedPacket[] queuedPackets = this.packetQueue.toArray(ConfigurationState.EMPTY_PACKET_ARRAY);
        this.packetQueue.clear();
        for (final QueuedPacket packet : queuedPackets) {
            try {
                PacketWrapper queuedWrapper;
                if (packet.packetType() != null) {
                    queuedWrapper = PacketWrapper.create(packet.packetType(), packet.buf(), connection);
                }
                else {
                    queuedWrapper = PacketWrapper.create(packet.packetId(), packet.buf(), connection);
                }
                if (packet.clientbound()) {
                    queuedWrapper.send(Protocol1_20To1_20_2.class, packet.skipCurrentPipeline());
                }
                else {
                    queuedWrapper.sendToServer(Protocol1_20To1_20_2.class, packet.skipCurrentPipeline());
                }
            }
            finally {
                packet.buf().release();
            }
        }
    }
    
    public void clear() {
        this.packetQueue.clear();
        this.bridgePhase = BridgePhase.NONE;
        this.queuedJoinGame = false;
    }
    
    public boolean queuedOrSentJoinGame() {
        return this.queuedJoinGame;
    }
    
    public PacketWrapper clientInformationPacket(final UserConnection connection) {
        if (this.clientInformation == null) {
            return null;
        }
        final PacketWrapper settingsPacket = PacketWrapper.create(ServerboundPackets1_19_4.CLIENT_INFORMATION, connection);
        settingsPacket.write(Types.STRING, this.clientInformation.language);
        settingsPacket.write(Types.BYTE, this.clientInformation.viewDistance);
        settingsPacket.write(Types.VAR_INT, this.clientInformation.chatVisibility);
        settingsPacket.write(Types.BOOLEAN, this.clientInformation.showChatColors);
        settingsPacket.write(Types.UNSIGNED_BYTE, this.clientInformation.modelCustomization);
        settingsPacket.write(Types.VAR_INT, this.clientInformation.mainHand);
        settingsPacket.write(Types.BOOLEAN, this.clientInformation.textFiltering);
        settingsPacket.write(Types.BOOLEAN, this.clientInformation.allowListing);
        return settingsPacket;
    }
    
    static {
        EMPTY_PACKET_ARRAY = new QueuedPacket[0];
    }
    
    public enum BridgePhase
    {
        NONE, 
        PROFILE_SENT, 
        CONFIGURATION, 
        REENTERING_CONFIGURATION;
    }
    
    public static final class QueuedPacket
    {
        private final ByteBuf buf;
        private final boolean clientbound;
        private final PacketType packetType;
        private final int packetId;
        private final boolean skipCurrentPipeline;
        
        private QueuedPacket(final ByteBuf buf, final boolean clientbound, final PacketType packetType, final int packetId, final boolean skipCurrentPipeline) {
            this.buf = buf;
            this.clientbound = clientbound;
            this.packetType = packetType;
            this.packetId = packetId;
            this.skipCurrentPipeline = skipCurrentPipeline;
        }
        
        public ByteBuf buf() {
            return this.buf;
        }
        
        public boolean clientbound() {
            return this.clientbound;
        }
        
        public int packetId() {
            return this.packetId;
        }
        
        public PacketType packetType() {
            return this.packetType;
        }
        
        public boolean skipCurrentPipeline() {
            return this.skipCurrentPipeline;
        }
    }
    
    public static final class ClientInformation
    {
        private final String language;
        private final byte viewDistance;
        private final int chatVisibility;
        private final boolean showChatColors;
        private final short modelCustomization;
        private final int mainHand;
        private final boolean textFiltering;
        private final boolean allowListing;
        
        public ClientInformation(final String language, final byte viewDistance, final int chatVisibility, final boolean showChatColors, final short modelCustomization, final int mainHand, final boolean textFiltering, final boolean allowListing) {
            this.language = language;
            this.viewDistance = viewDistance;
            this.chatVisibility = chatVisibility;
            this.showChatColors = showChatColors;
            this.modelCustomization = modelCustomization;
            this.mainHand = mainHand;
            this.textFiltering = textFiltering;
            this.allowListing = allowListing;
        }
    }
}
