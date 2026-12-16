// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import com.google.common.annotations.Beta;
import com.google.common.base.Preconditions;

public abstract class NumberFlag<T extends Number> extends Flag<T>
{
    private static final Number[] EMPTY_NUMBER_ARRAY;
    private Number[] suggestions;
    
    protected NumberFlag(final String name, final RegionGroup defaultGroup) {
        super(name, defaultGroup);
        this.suggestions = NumberFlag.EMPTY_NUMBER_ARRAY;
    }
    
    protected NumberFlag(final String name) {
        super(name);
        this.suggestions = NumberFlag.EMPTY_NUMBER_ARRAY;
    }
    
    @Beta
    public void setSuggestedValues(final Number[] values) {
        this.suggestions = (Number[])Preconditions.checkNotNull((Object)values);
    }
    
    @Beta
    public Number[] getSuggestedValues() {
        return this.suggestions;
    }
    
    static {
        EMPTY_NUMBER_ARRAY = new Number[0];
    }
}
