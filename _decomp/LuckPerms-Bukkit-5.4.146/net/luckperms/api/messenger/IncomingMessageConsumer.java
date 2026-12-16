// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.messenger;

import net.luckperms.api.messenger.message.Message;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface IncomingMessageConsumer
{
    boolean consumeIncomingMessage(final Message p0);
    
    boolean consumeIncomingMessageAsString(final String p0);
}
