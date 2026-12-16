// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.messaging;

import net.luckperms.api.model.user.User;

public interface MessagingService
{
    String getName();
    
    void pushUpdate();
    
    void pushUserUpdate(final User p0);
    
    void sendCustomMessage(final String p0, final String p1);
}
