// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import me.yic.xc_libs.redis.jedis.StreamEntryID;
import java.io.Serializable;

public class StreamPendingEntry implements Serializable
{
    private static final long serialVersionUID = 1L;
    private StreamEntryID id;
    private String consumerName;
    private long idleTime;
    private long deliveredTimes;
    
    public StreamPendingEntry(final StreamEntryID id, final String consumerName, final long idleTime, final long deliveredTimes) {
        this.id = id;
        this.consumerName = consumerName;
        this.idleTime = idleTime;
        this.deliveredTimes = deliveredTimes;
    }
    
    public StreamEntryID getID() {
        return this.id;
    }
    
    public long getIdleTime() {
        return this.idleTime;
    }
    
    public long getDeliveredTimes() {
        return this.deliveredTimes;
    }
    
    public String getConsumerName() {
        return this.consumerName;
    }
    
    @Override
    public String toString() {
        return this.id + " " + this.consumerName + " idle:" + this.idleTime + " times:" + this.deliveredTimes;
    }
    
    private void writeObject(final ObjectOutputStream out) throws IOException {
        out.writeUnshared(this.id);
        out.writeUTF(this.consumerName);
        out.writeLong(this.idleTime);
        out.writeLong(this.deliveredTimes);
    }
    
    private void readObject(final ObjectInputStream in) throws IOException, ClassNotFoundException {
        this.id = (StreamEntryID)in.readUnshared();
        this.consumerName = in.readUTF();
        this.idleTime = in.readLong();
        this.deliveredTimes = in.readLong();
    }
}
