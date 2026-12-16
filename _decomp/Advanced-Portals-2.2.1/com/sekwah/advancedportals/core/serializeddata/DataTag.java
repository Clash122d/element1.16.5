// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.serializeddata;

public class DataTag
{
    public final String NAME;
    public final String[] VALUES;
    
    public DataTag(final String argName, final String... values) {
        this.NAME = argName;
        this.VALUES = values;
    }
}
