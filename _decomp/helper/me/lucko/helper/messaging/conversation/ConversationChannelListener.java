// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.conversation;

import javax.annotation.Nonnull;

@FunctionalInterface
public interface ConversationChannelListener<T extends ConversationMessage, R extends ConversationMessage>
{
    ConversationReply<R> onMessage(@Nonnull final ConversationChannelAgent<T, R> p0, @Nonnull final T p1);
}
