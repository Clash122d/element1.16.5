// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.responsable;

import java.util.Collections;
import java.util.WeakHashMap;
import java.util.Map;
import ru.cwcode.tkach.ipmc.PacketManager;
import ru.cwcode.tkach.ipmc.OutgoingPacketHandler;
import ru.cwcode.tkach.ipmc.IncomingPacketHandler;
import ru.cwcode.tkach.ipmc.Packet;

public class CallListener<C, P extends Packet, IS, OS, I extends IncomingPacketHandler<C, P, IS>, O extends OutgoingPacketHandler<C, P, OS>>
{
    private final PacketManager<C, P, IS, OS, I, O> packetManager;
    Map<P, AwaitingResponse<C>> awaitingResponses;
    
    public CallListener(final PacketManager<C, P, IS, OS, I, O> packetManager) {
        this.awaitingResponses = Collections.synchronizedMap(new WeakHashMap<P, AwaitingResponse<C>>());
        this.packetManager = packetManager;
    }
    
    public void process(final C connection, final CallPacketWrapper callPacketWrapper) {
        if (callPacketWrapper.callPacketBytes == null) {
            return;
        }
        final P parsed = ((IncomingPacketHandler<P, P, S>)this.packetManager.getIncoming()).parse(callPacketWrapper.targetChannel, callPacketWrapper.callPacketBytes);
        if (parsed == null) {
            return;
        }
        this.awaitingResponses.put(parsed, new AwaitingResponse<C>(callPacketWrapper.uid, connection));
        ((IncomingPacketHandler<C, P, S>)this.packetManager.getIncoming()).getPacketHandlersWrapper(callPacketWrapper.targetChannel).onReceive(connection, parsed);
    }
    
    public void onResponse(final P callPacket, final P responsePacket) {
        final AwaitingResponse<C> awaitingResponse = this.awaitingResponses.remove(callPacket);
        if (awaitingResponse != null) {
            this.packetManager.send((P)new ResponsePacketWrapper(responsePacket, awaitingResponse.callUid), awaitingResponse.connection);
        }
    }
    
    public boolean isAwaitingResponse(final P callPacket) {
        return this.awaitingResponses.containsKey(callPacket);
    }
    
    static class AwaitingResponse<C>
    {
        long callUid;
        C connection;
        
        public long getCallUid() {
            return this.callUid;
        }
        
        public C getConnection() {
            return this.connection;
        }
        
        public AwaitingResponse(final long callUid, final C connection) {
            this.callUid = callUid;
            this.connection = connection;
        }
    }
}
