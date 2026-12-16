// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.conversation;

import java.util.List;
import javax.annotation.Nonnull;
import java.util.function.Function;

public interface ConversationReplyListener<R extends ConversationMessage>
{
    default <R extends ConversationMessage> ConversationReplyListener<R> of(final Function<? super R, RegistrationAction> onReply) {
        return new ConversationReplyListener<R>() {
            @Nonnull
            @Override
            public RegistrationAction onReply(@Nonnull final R reply) {
                return onReply.apply(reply);
            }
            
            @Override
            public void onTimeout(@Nonnull final List<R> replies) {
            }
        };
    }
    
    @Nonnull
    RegistrationAction onReply(@Nonnull final R p0);
    
    void onTimeout(@Nonnull final List<R> p0);
    
    public enum RegistrationAction
    {
        CONTINUE_LISTENING, 
        STOP_LISTENING;
    }
}
