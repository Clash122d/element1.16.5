// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.util;

public class MutableInt
{
    private int value;
    
    public MutableInt() {
        this.value = -1;
    }
    
    public MutableInt(final int value) {
        this.value = value;
    }
    
    public void set(final int value) {
        this.value = value;
    }
    
    public int get() {
        return this.value;
    }
    
    public int incrementAndGet() {
        return ++this.value;
    }
}
