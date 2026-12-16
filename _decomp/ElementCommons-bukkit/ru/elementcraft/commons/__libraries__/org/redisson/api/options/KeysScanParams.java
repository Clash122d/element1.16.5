// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RType;

public class KeysScanParams implements KeysScanOptions
{
    private int limit;
    private String pattern;
    private int chunkSize;
    private RType type;
    
    @Override
    public KeysScanOptions limit(final int value) {
        this.limit = value;
        return this;
    }
    
    @Override
    public KeysScanOptions pattern(final String value) {
        this.pattern = value;
        return this;
    }
    
    @Override
    public KeysScanOptions chunkSize(final int value) {
        this.chunkSize = value;
        return this;
    }
    
    @Override
    public KeysScanOptions type(final RType value) {
        this.type = value;
        return this;
    }
    
    public int getLimit() {
        return this.limit;
    }
    
    public String getPattern() {
        return this.pattern;
    }
    
    public int getChunkSize() {
        return this.chunkSize;
    }
    
    public RType getType() {
        return this.type;
    }
}
