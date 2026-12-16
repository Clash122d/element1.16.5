// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.messenger;

import net.luckperms.api.messenger.message.OutgoingMessage;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.OverrideOnly
public interface Messenger extends AutoCloseable
{
    void sendOutgoingMessage(final OutgoingMessage p0);
    
    default void close() {
    }
}
