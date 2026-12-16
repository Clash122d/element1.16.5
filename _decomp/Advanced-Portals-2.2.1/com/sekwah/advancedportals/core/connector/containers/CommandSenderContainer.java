// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.connector.containers;

public interface CommandSenderContainer extends HasPermission
{
    void sendMessage(final String p0);
    
    PlayerContainer getPlayerContainer();
}
