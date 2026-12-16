// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.io.Serializable;

public class StreamEntryID implements Comparable<StreamEntryID>, Serializable
{
    private static final long serialVersionUID = 1L;
    private long time;
    private long sequence;
    public static final StreamEntryID NEW_ENTRY;
    public static final StreamEntryID LAST_ENTRY;
    public static final StreamEntryID UNRECEIVED_ENTRY;
    public static final StreamEntryID MINIMUM_ID;
    public static final StreamEntryID MAXIMUM_ID;
    
    public StreamEntryID() {
        this(0L, 0L);
    }
    
    public StreamEntryID(final byte[] id) {
        this(SafeEncoder.encode(id));
    }
    
    public StreamEntryID(final String id) {
        final String[] split = id.split("-");
        this.time = Long.parseLong(split[0]);
        this.sequence = Long.parseLong(split[1]);
    }
    
    public StreamEntryID(final long time) {
        this(time, 0L);
    }
    
    public StreamEntryID(final long time, final long sequence) {
        this.time = time;
        this.sequence = sequence;
    }
    
    @Override
    public String toString() {
        return this.time + "-" + this.sequence;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final StreamEntryID other = (StreamEntryID)obj;
        return this.time == other.time && this.sequence == other.sequence;
    }
    
    @Override
    public int hashCode() {
        return this.toString().hashCode();
    }
    
    @Override
    public int compareTo(final StreamEntryID other) {
        final int timeComapre = Long.compare(this.time, other.time);
        return (timeComapre != 0) ? timeComapre : Long.compare(this.sequence, other.sequence);
    }
    
    public long getTime() {
        return this.time;
    }
    
    public long getSequence() {
        return this.sequence;
    }
    
    private void writeObject(final ObjectOutputStream out) throws IOException {
        out.writeLong(this.time);
        out.writeLong(this.sequence);
    }
    
    private void readObject(final ObjectInputStream in) throws IOException, ClassNotFoundException {
        this.time = in.readLong();
        this.sequence = in.readLong();
    }
    
    static {
        NEW_ENTRY = new StreamEntryID() {
            private static final long serialVersionUID = 1L;
            
            @Override
            public String toString() {
                return "*";
            }
        };
        LAST_ENTRY = new StreamEntryID() {
            private static final long serialVersionUID = 1L;
            
            @Override
            public String toString() {
                return "$";
            }
        };
        UNRECEIVED_ENTRY = new StreamEntryID() {
            private static final long serialVersionUID = 1L;
            
            @Override
            public String toString() {
                return ">";
            }
        };
        MINIMUM_ID = new StreamEntryID() {
            private static final long serialVersionUID = 1L;
            
            @Override
            public String toString() {
                return "-";
            }
        };
        MAXIMUM_ID = new StreamEntryID() {
            private static final long serialVersionUID = 1L;
            
            @Override
            public String toString() {
                return "+";
            }
        };
    }
}
