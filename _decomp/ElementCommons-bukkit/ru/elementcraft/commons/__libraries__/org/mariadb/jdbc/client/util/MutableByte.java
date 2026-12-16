// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util;

public class MutableByte
{
    private byte value;
    
    public MutableByte() {
        this.value = -1;
    }
    
    public void set(final byte value) {
        this.value = value;
    }
    
    public byte get() {
        return this.value;
    }
    
    public byte incrementAndGet() {
        return (byte)(++this.value);
    }
}
