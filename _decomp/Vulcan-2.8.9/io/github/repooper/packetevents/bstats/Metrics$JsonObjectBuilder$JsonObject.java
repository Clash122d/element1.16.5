// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.bstats;

public class Metrics$JsonObjectBuilder$JsonObject
{
    private final String value;
    
    private Metrics$JsonObjectBuilder$JsonObject(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
    
    Metrics$JsonObjectBuilder$JsonObject(final String s, final Metrics$1 metrics$1) {
        this(s);
    }
}
