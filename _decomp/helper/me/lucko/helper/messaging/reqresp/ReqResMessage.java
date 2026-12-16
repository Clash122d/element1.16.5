// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.reqresp;

import javax.annotation.Nonnull;
import java.util.UUID;
import me.lucko.helper.messaging.conversation.ConversationMessage;

class ReqResMessage<T> implements ConversationMessage
{
    private final UUID id;
    private final T body;
    
    ReqResMessage(final UUID id, final T body) {
        this.id = id;
        this.body = body;
    }
    
    @Nonnull
    @Override
    public UUID getConversationId() {
        return this.id;
    }
    
    public T getBody() {
        return this.body;
    }
}
