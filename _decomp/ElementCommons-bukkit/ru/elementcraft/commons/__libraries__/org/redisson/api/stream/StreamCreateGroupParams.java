// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;

public final class StreamCreateGroupParams implements StreamCreateGroupArgs
{
    private final String name;
    private boolean makeStream;
    private int entriesRead;
    private StreamMessageId id;
    
    public StreamCreateGroupParams(final String value) {
        this.id = StreamMessageId.NEWEST;
        this.name = value;
    }
    
    @Override
    public StreamCreateGroupArgs entriesRead(final int amount) {
        this.entriesRead = amount;
        return this;
    }
    
    @Override
    public StreamCreateGroupArgs makeStream() {
        this.makeStream = true;
        return this;
    }
    
    @Override
    public StreamCreateGroupArgs id(final StreamMessageId id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isMakeStream() {
        return this.makeStream;
    }
    
    public int getEntriesRead() {
        return this.entriesRead;
    }
    
    public StreamMessageId getId() {
        return this.id;
    }
}
