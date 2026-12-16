// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.conversation;

import me.lucko.helper.promise.Promise;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.messaging.Channel;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.Terminable;

public interface ConversationChannel<T extends ConversationMessage, R extends ConversationMessage> extends Terminable
{
    @Nonnull
    String getName();
    
    @Nonnull
    Channel<T> getOutgoingChannel();
    
    @Nonnull
    Channel<R> getReplyChannel();
    
    @Nonnull
    ConversationChannelAgent<T, R> newAgent();
    
    @Nonnull
    default ConversationChannelAgent<T, R> newAgent(final ConversationChannelListener<T, R> listener) {
        final ConversationChannelAgent<T, R> agent = this.newAgent();
        agent.addListener(listener);
        return agent;
    }
    
    @Nonnull
    Promise<Void> sendMessage(@Nonnull final T p0, @Nonnull final ConversationReplyListener<R> p1, final long p2, @Nonnull final TimeUnit p3);
    
    void close();
}
