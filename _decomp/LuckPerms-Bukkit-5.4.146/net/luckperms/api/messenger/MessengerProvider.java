// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.messenger;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.OverrideOnly
public interface MessengerProvider
{
    String getName();
    
    Messenger obtain(final IncomingMessageConsumer p0);
}
