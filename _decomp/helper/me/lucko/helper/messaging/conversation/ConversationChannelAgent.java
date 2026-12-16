// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.conversation;

import java.util.Set;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.Terminable;

public interface ConversationChannelAgent<T extends ConversationMessage, R extends ConversationMessage> extends Terminable
{
    @Nonnull
    ConversationChannel<T, R> getChannel();
    
    @Nonnull
    Set<ConversationChannelListener<T, R>> getListeners();
    
    boolean hasListeners();
    
    boolean addListener(@Nonnull final ConversationChannelListener<T, R> p0);
    
    boolean removeListener(@Nonnull final ConversationChannelListener<T, R> p0);
    
    void close();
}
