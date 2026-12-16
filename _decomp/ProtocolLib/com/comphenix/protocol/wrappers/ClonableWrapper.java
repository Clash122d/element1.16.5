// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

public interface ClonableWrapper
{
    Object getHandle();
    
    ClonableWrapper deepClone();
}
