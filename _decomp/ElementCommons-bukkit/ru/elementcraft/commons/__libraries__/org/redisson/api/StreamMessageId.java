// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Objects;

public class StreamMessageId
{
    public static final StreamMessageId NEVER_DELIVERED;
    public static final StreamMessageId AUTO_GENERATED;
    public static final StreamMessageId MIN;
    public static final StreamMessageId MAX;
    public static final StreamMessageId NEWEST;
    public static final StreamMessageId LAST;
    public static final StreamMessageId ALL;
    private final long id0;
    private long id1;
    private boolean autogenerateSequenceId;
    
    public StreamMessageId(final long id0) {
        this.id0 = id0;
    }
    
    public StreamMessageId(final long id0, final long id1) {
        this.id0 = id0;
        this.id1 = id1;
    }
    
    public StreamMessageId autogenerateSequenceId() {
        this.autogenerateSequenceId = true;
        return this;
    }
    
    public long getId0() {
        return this.id0;
    }
    
    public long getId1() {
        return this.id1;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StreamMessageId that = (StreamMessageId)o;
        return this.id0 == that.id0 && this.id1 == that.id1 && this.autogenerateSequenceId == that.autogenerateSequenceId;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id0, this.id1, this.autogenerateSequenceId);
    }
    
    @Override
    public String toString() {
        if (this == StreamMessageId.NEVER_DELIVERED) {
            return ">";
        }
        if (this == StreamMessageId.LAST) {
            return "+";
        }
        if (this == StreamMessageId.NEWEST) {
            return "$";
        }
        if (this == StreamMessageId.MIN) {
            return "-";
        }
        if (this == StreamMessageId.MAX) {
            return "+";
        }
        if (this == StreamMessageId.ALL) {
            return "0";
        }
        if (this == StreamMessageId.AUTO_GENERATED) {
            return "*";
        }
        return this.id0 + "-" + (this.autogenerateSequenceId ? "*" : Long.valueOf(this.id1));
    }
    
    static {
        NEVER_DELIVERED = new StreamMessageId(-1L);
        AUTO_GENERATED = new StreamMessageId(-1L);
        MIN = new StreamMessageId(-1L);
        MAX = new StreamMessageId(-1L);
        NEWEST = new StreamMessageId(-1L);
        LAST = new StreamMessageId(-1L);
        ALL = new StreamMessageId(-1L);
    }
}
