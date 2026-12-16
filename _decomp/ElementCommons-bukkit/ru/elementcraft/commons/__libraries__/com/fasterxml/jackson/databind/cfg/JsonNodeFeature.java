// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg;

public enum JsonNodeFeature implements DatatypeFeature
{
    READ_NULL_PROPERTIES(true), 
    WRITE_NULL_PROPERTIES(true), 
    WRITE_PROPERTIES_SORTED(false), 
    STRIP_TRAILING_BIGDECIMAL_ZEROES(true), 
    FAIL_ON_NAN_TO_BIG_DECIMAL_COERCION(false);
    
    private static final int FEATURE_INDEX = 1;
    private final boolean _enabledByDefault;
    private final int _mask;
    
    private JsonNodeFeature(final boolean enabledByDefault) {
        this._enabledByDefault = enabledByDefault;
        this._mask = 1 << this.ordinal();
    }
    
    @Override
    public boolean enabledByDefault() {
        return this._enabledByDefault;
    }
    
    @Override
    public boolean enabledIn(final int flags) {
        return (flags & this._mask) != 0x0;
    }
    
    @Override
    public int getMask() {
        return this._mask;
    }
    
    @Override
    public int featureIndex() {
        return 1;
    }
}
