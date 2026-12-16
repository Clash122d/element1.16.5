// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc.responsable;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CompletableFuture;
import java.util.Map;
import ru.cwcode.tkach.ipmc.PacketManager;
import ru.cwcode.tkach.ipmc.OutgoingPacketHandler;
import ru.cwcode.tkach.ipmc.IncomingPacketHandler;
import ru.cwcode.tkach.ipmc.Packet;

public class ResponseListener<C, P extends Packet, IS, OS, I extends IncomingPacketHandler<C, P, IS>, O extends OutgoingPacketHandler<C, P, OS>>
{
    private final PacketManager<C, P, IS, OS, I, O> packetManager;
    Map<Long, CompletableFuture<P>> awaitingResponses;
    
    public ResponseListener(final PacketManager<C, P, IS, OS, I, O> packetManager) {
        this.awaitingResponses = new ConcurrentHashMap<Long, CompletableFuture<P>>();
        this.packetManager = packetManager;
    }
    
    public void process(final C connection, final ResponsePacketWrapper responsePacketWrapper) {
        final P parsed = ((IncomingPacketHandler<P, P, S>)this.packetManager.getIncoming()).parse(responsePacketWrapper.targetChannel, responsePacketWrapper.responseBytes);
        if (parsed == null) {
            return;
        }
        final CompletableFuture<P> awaiting = this.awaitingResponses.remove(responsePacketWrapper.uid);
        if (awaiting != null && !awaiting.isDone()) {
            awaiting.complete(parsed);
        }
    }
    
    public void waitForResponse(final long uid, final CompletableFuture<P> completable) {
        this.awaitingResponses.put(uid, completable);
        completable.whenComplete((object, throwable) -> this.awaitingResponses.remove(uid));
    }
}
