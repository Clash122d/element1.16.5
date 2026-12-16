// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg;

public enum EnumFeature implements DatatypeFeature
{
    READ_ENUM_KEYS_USING_INDEX(false), 
    WRITE_ENUMS_TO_LOWERCASE(false);
    
    private static final int FEATURE_INDEX = 0;
    private final boolean _enabledByDefault;
    private final int _mask;
    
    private EnumFeature(final boolean enabledByDefault) {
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
        return 0;
    }
}
