// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public enum ObjectEncoding
{
    RAW("raw"), 
    INT("int"), 
    EMBSTR("embstr"), 
    LINKEDLIST("linkedlist"), 
    ZIPLIST("ziplist"), 
    LISTPACK("listpack"), 
    QUICKLIST("quicklist"), 
    HASHTABLE("hashtable"), 
    INTSET("intset"), 
    ZIPMAP("zipmap"), 
    SKIPLIST("skiplist"), 
    STREAM("stream"), 
    NULL("nonexistence"), 
    UNKNOWN("unknown");
    
    private final String type;
    
    private ObjectEncoding(final String type) {
        this.type = type;
    }
    
    public String getType() {
        return this.type;
    }
    
    public static ObjectEncoding valueOfEncoding(final Object object) {
        if (object == null) {
            return ObjectEncoding.NULL;
        }
        final String value = (String)object;
        for (final ObjectEncoding encoding : values()) {
            if (value.equals(encoding.getType())) {
                return encoding;
            }
        }
        return ObjectEncoding.UNKNOWN;
    }
}
