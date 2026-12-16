// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.util.JacksonFeature;

public enum JavaTimeFeature implements JacksonFeature
{
    NORMALIZE_DESERIALIZED_ZONE_ID(true), 
    ALWAYS_ALLOW_STRINGIFIED_DATE_TIMESTAMPS(false), 
    ONE_BASED_MONTHS(false);
    
    private final boolean _defaultState;
    private final int _mask;
    
    private JavaTimeFeature(final boolean enabledByDefault) {
        this._defaultState = enabledByDefault;
        this._mask = 1 << this.ordinal();
    }
    
    @Override
    public boolean enabledByDefault() {
        return this._defaultState;
    }
    
    @Override
    public boolean enabledIn(final int flags) {
        return (flags & this._mask) != 0x0;
    }
    
    @Override
    public int getMask() {
        return this._mask;
    }
}
