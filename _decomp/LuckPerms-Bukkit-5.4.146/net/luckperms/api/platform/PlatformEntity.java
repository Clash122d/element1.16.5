// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.platform;

import java.util.UUID;

public interface PlatformEntity
{
    UUID getUniqueId();
    
    String getName();
    
    Type getType();
    
    public enum Type
    {
        PLAYER, 
        CONSOLE;
    }
}
