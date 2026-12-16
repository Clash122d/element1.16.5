// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.CompletableFuture;
import ru.cwcode.tkach.ipmc.responsable.ResponsePacketWrapper;
import java.util.function.BiConsumer;
import java.util.Objects;
import ru.cwcode.tkach.ipmc.responsable.CallPacketWrapper;
import ru.cwcode.tkach.ipmc.responsable.CallListener;
import ru.cwcode.tkach.ipmc.responsable.ResponseListener;

public class PacketManager<C, P extends Packet, IS, OS, I extends IncomingPacketHandler<C, P, IS>, O extends OutgoingPacketHandler<C, P, OS>>
{
    protected I incoming;
    protected O outgoing;
    protected ResponseListener<C, P, IS, OS, I, O> responseListener;
    protected CallListener<C, P, IS, OS, I, O> callListener;
    
    public PacketManager(final I incoming, final O outgoing) {
        this.responseListener = new ResponseListener<C, P, IS, OS, I, O>(this);
        this.callListener = new CallListener<C, P, IS, OS, I, O>(this);
        this.incoming = incoming;
        this.outgoing = outgoing;
        final Class<CallPacketWrapper> packetClass = CallPacketWrapper.class;
        final CallListener<C, P, IS, OS, I, O> callListener = this.callListener;
        Objects.requireNonNull(callListener);
        this.registerIncomingPacket(packetClass, (BiConsumer<C, CallPacketWrapper>)callListener::process);
        final Class<ResponsePacketWrapper> packetClass2 = ResponsePacketWrapper.class;
        final ResponseListener<C, P, IS, OS, I, O> responseListener = this.responseListener;
        Objects.requireNonNull(responseListener);
        this.registerIncomingPacket(packetClass2, (BiConsumer<C, ResponsePacketWrapper>)responseListener::process);
    }
    
    public <X extends Packet> void registerIncomingPacket(final Class<X> packetClass, final BiConsumer<C, X> onReceive) {
        ((IncomingPacketHandler<C, P, S>)this.incoming).register(PacketUtils.extractChannel(packetClass), (Class<P>)packetClass, (BiConsumer<C, P>)onReceive);
    }
    
    public void registerOutgoingPacket(final Class<? extends Packet> packetClass) {
        this.outgoing.register(PacketUtils.extractChannel(packetClass), packetClass);
    }
    
    public void onShutdown() {
        this.incoming.onShutdown();
        this.outgoing.onShutdown();
    }
    
    public void send(final P packet, final C connection) {
        this.outgoing.register(packet.channel(), packet.getClass());
        ((OutgoingPacketHandler<C, P, S>)this.outgoing).send(packet, connection);
    }
    
    public <R extends P> CompletableFuture<R> call(final P packet, final Class<R> responsePacket, final C connection) {
        this.incoming.registerWrapper(PacketUtils.extractChannel(responsePacket), (Class<P>)responsePacket);
        final CompletableFuture<R> completable = new CompletableFuture<R>();
        final CallPacketWrapper callPacketWrapper = new CallPacketWrapper(packet);
        this.responseListener.waitForResponse(callPacketWrapper.getUid(), (CompletableFuture<P>)completable);
        this.send(callPacketWrapper, connection);
        return completable.orTimeout(5L, TimeUnit.SECONDS).exceptionally(throwable -> {
            throwable.printStackTrace();
            return null;
        });
    }
    
    public void sendResponse(final P callPacket, final P responsePacket) {
        this.callListener.onResponse(callPacket, responsePacket);
    }
    
    public boolean isAwaitingResponse(final P callPacket) {
        return this.callListener.isAwaitingResponse(callPacket);
    }
    
    public I getIncoming() {
        return this.incoming;
    }
    
    public O getOutgoing() {
        return this.outgoing;
    }
    
    public ResponseListener<C, P, IS, OS, I, O> getResponseListener() {
        return this.responseListener;
    }
    
    public CallListener<C, P, IS, OS, I, O> getCallListener() {
        return this.callListener;
    }
}
