// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata;

public interface Entry
{
    Object getIdentifier();
    
    String getFieldName();
    
    Object getValue();
    
    String getValueAsString();
    
    String getTypeName();
    
    int valueCount();
}
