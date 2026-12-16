// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.async;

import java.util.ArrayList;
import com.comphenix.protocol.PacketType;
import java.util.List;
import java.util.Iterator;
import com.comphenix.protocol.events.PacketEvent;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.Executors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.comphenix.protocol.concurrency.ConcurrentPlayerMap;
import java.util.concurrent.Executor;
import com.comphenix.protocol.injector.collection.InboundPacketListenerSet;
import com.comphenix.protocol.injector.collection.OutboundPacketListenerSet;
import org.bukkit.entity.Player;
import java.util.concurrent.ConcurrentMap;

class PlayerSendingHandler
{
    private final ConcurrentMap<Player, QueueContainer> playerSendingQueues;
    private final OutboundPacketListenerSet outboundTimeoutListeners;
    private final InboundPacketListenerSet inboundTimeoutListeners;
    private Executor asynchronousSender;
    private volatile boolean cleaningUp;
    
    public PlayerSendingHandler(final OutboundPacketListenerSet serverTimeoutListeners, final InboundPacketListenerSet clientTimeoutListeners) {
        this.outboundTimeoutListeners = serverTimeoutListeners;
        this.inboundTimeoutListeners = clientTimeoutListeners;
        this.playerSendingQueues = (ConcurrentMap<Player, QueueContainer>)ConcurrentPlayerMap.usingAddress();
    }
    
    public synchronized void initializeScheduler() {
        if (this.asynchronousSender == null) {
            final ThreadFactory factory = new ThreadFactoryBuilder().setDaemon(true).setNameFormat("ProtocolLib-AsyncSender %s").build();
            this.asynchronousSender = Executors.newSingleThreadExecutor(factory);
        }
    }
    
    public PacketSendingQueue getSendingQueue(final PacketEvent packet) {
        return this.getSendingQueue(packet, true);
    }
    
    public PacketSendingQueue getSendingQueue(final PacketEvent packet, final boolean createNew) {
        QueueContainer queues = this.playerSendingQueues.get(packet.getPlayer());
        if (queues == null && createNew) {
            final QueueContainer newContainer = new QueueContainer();
            queues = this.playerSendingQueues.putIfAbsent(packet.getPlayer(), newContainer);
            if (queues == null) {
                queues = newContainer;
            }
        }
        if (queues != null) {
            return packet.isServerPacket() ? queues.getOutboundQueue() : queues.getInboundQueue();
        }
        return null;
    }
    
    public void sendAllPackets() {
        if (!this.cleaningUp) {
            for (final QueueContainer queues : this.playerSendingQueues.values()) {
                queues.getInboundQueue().cleanupAll();
                queues.getOutboundQueue().cleanupAll();
            }
        }
    }
    
    public void sendServerPackets(final List<PacketType> types, final boolean synchronusOK) {
        if (!this.cleaningUp) {
            for (final QueueContainer queue : this.playerSendingQueues.values()) {
                queue.getOutboundQueue().signalPacketUpdate(types, synchronusOK);
            }
        }
    }
    
    public void sendClientPackets(final List<PacketType> types, final boolean synchronusOK) {
        if (!this.cleaningUp) {
            for (final QueueContainer queue : this.playerSendingQueues.values()) {
                queue.getInboundQueue().signalPacketUpdate(types, synchronusOK);
            }
        }
    }
    
    public void trySendServerPackets(final boolean onMainThread) {
        for (final QueueContainer queue : this.playerSendingQueues.values()) {
            queue.getOutboundQueue().trySendPackets(onMainThread);
        }
    }
    
    public void trySendClientPackets(final boolean onMainThread) {
        for (final QueueContainer queue : this.playerSendingQueues.values()) {
            queue.getInboundQueue().trySendPackets(onMainThread);
        }
    }
    
    public List<PacketSendingQueue> getServerQueues() {
        final List<PacketSendingQueue> result = new ArrayList<PacketSendingQueue>();
        for (final QueueContainer queue : this.playerSendingQueues.values()) {
            result.add(queue.getOutboundQueue());
        }
        return result;
    }
    
    public List<PacketSendingQueue> getClientQueues() {
        final List<PacketSendingQueue> result = new ArrayList<PacketSendingQueue>();
        for (final QueueContainer queue : this.playerSendingQueues.values()) {
            result.add(queue.getInboundQueue());
        }
        return result;
    }
    
    public void cleanupAll() {
        if (!this.cleaningUp) {
            this.cleaningUp = true;
            this.sendAllPackets();
            this.playerSendingQueues.clear();
        }
    }
    
    public void removePlayer(final Player player) {
        this.playerSendingQueues.remove(player);
    }
    
    private class QueueContainer
    {
        private final PacketSendingQueue outboundQueue;
        private final PacketSendingQueue inboundQueue;
        
        public QueueContainer() {
            this.outboundQueue = new PacketSendingQueue(false, PlayerSendingHandler.this.asynchronousSender) {
                @Override
                protected void onPacketTimeout(final PacketEvent event) {
                    if (!PlayerSendingHandler.this.cleaningUp) {
                        PlayerSendingHandler.this.outboundTimeoutListeners.invoke(event);
                    }
                }
            };
            this.inboundQueue = new PacketSendingQueue(true, PlayerSendingHandler.this.asynchronousSender) {
                @Override
                protected void onPacketTimeout(final PacketEvent event) {
                    if (!PlayerSendingHandler.this.cleaningUp) {
                        PlayerSendingHandler.this.inboundTimeoutListeners.invoke(event);
                    }
                }
            };
        }
        
        public PacketSendingQueue getOutboundQueue() {
            return this.outboundQueue;
        }
        
        public PacketSendingQueue getInboundQueue() {
            return this.inboundQueue;
        }
    }
}
