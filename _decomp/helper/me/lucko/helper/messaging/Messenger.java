// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging;

import java.util.Objects;
import me.lucko.helper.messaging.reqresp.SimpleReqRespChannel;
import me.lucko.helper.messaging.reqresp.ReqRespChannel;
import me.lucko.helper.messaging.conversation.SimpleConversationChannel;
import me.lucko.helper.messaging.conversation.ConversationChannel;
import me.lucko.helper.messaging.conversation.ConversationMessage;
import com.google.common.reflect.TypeToken;
import javax.annotation.Nonnull;

public interface Messenger
{
    @Nonnull
     <T> Channel<T> getChannel(@Nonnull final String p0, @Nonnull final TypeToken<T> p1);
    
    @Nonnull
    default <T extends ConversationMessage, R extends ConversationMessage> ConversationChannel<T, R> getConversationChannel(@Nonnull final String name, @Nonnull final TypeToken<T> type, @Nonnull final TypeToken<R> replyType) {
        return new SimpleConversationChannel<T, R>(this, name, type, replyType);
    }
    
    @Nonnull
    default <Req, Resp> ReqRespChannel<Req, Resp> getReqRespChannel(@Nonnull final String name, @Nonnull final TypeToken<Req> reqType, @Nonnull final TypeToken<Resp> respType) {
        return new SimpleReqRespChannel<Req, Resp>(this, name, reqType, respType);
    }
    
    @Nonnull
    default <T> Channel<T> getChannel(@Nonnull final String name, @Nonnull final Class<T> clazz) {
        return this.getChannel(name, (com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)Objects.requireNonNull(clazz)));
    }
    
    @Nonnull
    default <T extends ConversationMessage, R extends ConversationMessage> ConversationChannel<T, R> getConversationChannel(@Nonnull final String name, @Nonnull final Class<T> clazz, @Nonnull final Class<R> replyClazz) {
        return this.getConversationChannel(name, (com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)Objects.requireNonNull(clazz)), (com.google.common.reflect.TypeToken<R>)TypeToken.of((Class)Objects.requireNonNull(replyClazz)));
    }
    
    @Nonnull
    default <Req, Resp> ReqRespChannel<Req, Resp> getReqRespChannel(@Nonnull final String name, @Nonnull final Class<Req> reqClass, @Nonnull final Class<Resp> respClass) {
        return this.getReqRespChannel(name, (com.google.common.reflect.TypeToken<Req>)TypeToken.of((Class)Objects.requireNonNull(reqClass)), (com.google.common.reflect.TypeToken<Resp>)TypeToken.of((Class)Objects.requireNonNull(respClass)));
    }
}
