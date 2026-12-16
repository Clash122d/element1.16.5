// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.info;

public enum SyncChannalType
{
    OFF("Off"), 
    BUNGEECORD("BungeeCord"), 
    REDIS("Redis");
    
    final String value;
    
    private SyncChannalType(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
    
    public boolean equals(final SyncChannalType Other) {
        return this.value.equals(Other.value);
    }
}
