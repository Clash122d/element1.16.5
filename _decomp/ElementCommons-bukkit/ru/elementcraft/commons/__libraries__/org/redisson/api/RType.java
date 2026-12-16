// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public enum RType
{
    OBJECT("string"), 
    MAP("hash"), 
    LIST("list"), 
    SET("set"), 
    ZSET("zset"), 
    STREAM("stream"), 
    JSON("ReJSON-RL");
    
    private final String value;
    
    private RType(final String value) {
        this.value = value;
    }
    
    public String getValue() {
        return this.value;
    }
}
