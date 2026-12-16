// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network;

public enum ProtocolVersion
{
    V107, 
    V108, 
    V109, 
    V110;
    
    public static final ProtocolVersion current;
    
    static {
        current = ProtocolVersion.V110;
    }
}
