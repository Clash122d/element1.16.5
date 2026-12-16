// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage;

import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.Protocol1_20_3To1_20_5;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ServerboundPackets1_20_3;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.ProfileKey;
import java.util.UUID;
import java.util.BitSet;
import com.viaversion.viaversion.api.connection.StorableObject;

public final class AcknowledgedMessagesStorage implements StorableObject
{
    private static final int MAX_HISTORY = 20;
    private static final int MINIMUM_DELAYED_ACK_COUNT = 20;
    private static final BitSet DUMMY_LAST_SEEN_MESSAGES;
    private Boolean secureChatEnforced;
    private ChatSession chatSession;
    private BitSet lastSeenMessages;
    private int delayedAckCount;
    
    public AcknowledgedMessagesStorage() {
        this.lastSeenMessages = new BitSet();
    }
    
    public int updateFromMessage(final int ackCount, final BitSet lastSeenMessages) {
        final int delayedAckCount = this.delayedAckCount;
        this.delayedAckCount = 0;
        this.lastSeenMessages = lastSeenMessages;
        return ackCount + delayedAckCount;
    }
    
    public int accumulateAckCount(final int ackCount) {
        this.delayedAckCount += ackCount;
        final int ackCountToForward = this.delayedAckCount - 20;
        if (ackCountToForward >= 20) {
            this.lastSeenMessages = AcknowledgedMessagesStorage.DUMMY_LAST_SEEN_MESSAGES;
            this.delayedAckCount = 20;
            return ackCountToForward;
        }
        return 0;
    }
    
    public BitSet createSpoofedAck() {
        return this.lastSeenMessages;
    }
    
    public void setSecureChatEnforced(final boolean secureChatEnforced) {
        this.secureChatEnforced = secureChatEnforced;
    }
    
    public Boolean secureChatEnforced() {
        return this.secureChatEnforced;
    }
    
    public boolean isSecureChatEnforced() {
        return this.secureChatEnforced == null || this.secureChatEnforced;
    }
    
    public void queueChatSession(final UUID sessionId, final ProfileKey profileKey) {
        this.chatSession = new ChatSession(sessionId, profileKey);
    }
    
    public void sendQueuedChatSession(final PacketWrapper wrapper) {
        if (this.chatSession == null) {
            return;
        }
        final PacketWrapper chatSessionUpdate = wrapper.create(ServerboundPackets1_20_3.CHAT_SESSION_UPDATE);
        chatSessionUpdate.write(Types.UUID, this.chatSession.sessionId());
        chatSessionUpdate.write(Types.PROFILE_KEY, this.chatSession.profileKey());
        chatSessionUpdate.sendToServer(Protocol1_20_3To1_20_5.class);
        this.chatSession = null;
    }
    
    public void clear() {
        this.lastSeenMessages = new BitSet();
        this.delayedAckCount = 0;
    }
    
    @Override
    public boolean clearOnServerSwitch() {
        return false;
    }
    
    static {
        DUMMY_LAST_SEEN_MESSAGES = new BitSet();
    }
    
    record ChatSession(UUID sessionId, ProfileKey profileKey) {}
}
