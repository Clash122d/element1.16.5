// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.pubsub.Message;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;

public class PubSubEntry
{
    private final MultiDecoder<Object> decoder;
    private final Queue<Message> queue;
    private final AtomicBoolean sent;
    
    public PubSubEntry(final MultiDecoder<Object> decoder) {
        this.queue = new ConcurrentLinkedQueue<Message>();
        this.sent = new AtomicBoolean();
        this.decoder = decoder;
    }
    
    public MultiDecoder<Object> getDecoder() {
        return this.decoder;
    }
    
    public Queue<Message> getQueue() {
        return this.queue;
    }
    
    public AtomicBoolean getSent() {
        return this.sent;
    }
}
