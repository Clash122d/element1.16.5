// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.sevenz;

public class SevenZFileOptions
{
    private static final int DEFAUL_MEMORY_LIMIT_IN_KB = Integer.MAX_VALUE;
    private static final boolean DEFAULT_USE_DEFAULTNAME_FOR_UNNAMED_ENTRIES = false;
    private final int maxMemoryLimitInKb;
    private final boolean useDefaultNameForUnnamedEntries;
    public static final SevenZFileOptions DEFAULT;
    
    private SevenZFileOptions(final int maxMemoryLimitInKb, final boolean useDefaultNameForUnnamedEntries) {
        this.maxMemoryLimitInKb = maxMemoryLimitInKb;
        this.useDefaultNameForUnnamedEntries = useDefaultNameForUnnamedEntries;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public int getMaxMemoryLimitInKb() {
        return this.maxMemoryLimitInKb;
    }
    
    public boolean getUseDefaultNameForUnnamedEntries() {
        return this.useDefaultNameForUnnamedEntries;
    }
    
    static {
        DEFAULT = new SevenZFileOptions(Integer.MAX_VALUE, false);
    }
    
    public static class Builder
    {
        private int maxMemoryLimitInKb;
        private boolean useDefaultNameForUnnamedEntries;
        
        public Builder() {
            this.maxMemoryLimitInKb = Integer.MAX_VALUE;
            this.useDefaultNameForUnnamedEntries = false;
        }
        
        public Builder withMaxMemoryLimitInKb(final int maxMemoryLimitInKb) {
            this.maxMemoryLimitInKb = maxMemoryLimitInKb;
            return this;
        }
        
        public Builder withUseDefaultNameForUnnamedEntries(final boolean useDefaultNameForUnnamedEntries) {
            this.useDefaultNameForUnnamedEntries = useDefaultNameForUnnamedEntries;
            return this;
        }
        
        public SevenZFileOptions build() {
            return new SevenZFileOptions(this.maxMemoryLimitInKb, this.useDefaultNameForUnnamedEntries, null);
        }
    }
}
