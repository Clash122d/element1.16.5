// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.StreamEntryID;
import java.io.Serializable;

public class StreamEntry implements Serializable
{
    private static final long serialVersionUID = 1L;
    private StreamEntryID id;
    private Map<String, String> fields;
    
    public StreamEntry(final StreamEntryID id, final Map<String, String> fields) {
        this.id = id;
        this.fields = fields;
    }
    
    public StreamEntryID getID() {
        return this.id;
    }
    
    public Map<String, String> getFields() {
        return this.fields;
    }
    
    @Override
    public String toString() {
        return this.id + " " + this.fields;
    }
    
    private void writeObject(final ObjectOutputStream out) throws IOException {
        out.writeUnshared(this.id);
        out.writeUnshared(this.fields);
    }
    
    private void readObject(final ObjectInputStream in) throws IOException, ClassNotFoundException {
        this.id = (StreamEntryID)in.readUnshared();
        this.fields = (Map)in.readUnshared();
    }
}
