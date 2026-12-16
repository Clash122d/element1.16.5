// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.utils;

public enum UUIDMode
{
    DEFAULT("UUID-Mode: Default"), 
    ONLINE("UUID-Mode: Online"), 
    OFFLINE("UUID-Mode: Offline"), 
    SEMIONLINE("UUID-Mode: SemiOnline");
    
    final String value;
    
    private UUIDMode(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
    
    public boolean equals(final UUIDMode Other) {
        return this.value.equals(Other.value);
    }
}
