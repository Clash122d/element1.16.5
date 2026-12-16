// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.reqresp;

import me.lucko.helper.messaging.conversation.ConversationChannelAgent;
import me.lucko.helper.messaging.conversation.ConversationReply;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.messaging.conversation.ConversationMessage;
import java.util.concurrent.TimeoutException;
import java.util.List;
import javax.annotation.Nonnull;
import me.lucko.helper.messaging.conversation.ConversationReplyListener;
import java.util.UUID;
import me.lucko.helper.promise.Promise;
import com.google.common.reflect.TypeParameter;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.messaging.Messenger;
import me.lucko.helper.messaging.conversation.ConversationChannel;

public class SimpleReqRespChannel<Req, Resp> implements ReqRespChannel<Req, Resp>
{
    private final ConversationChannel<ReqResMessage<Req>, ReqResMessage<Resp>> channel;
    
    public SimpleReqRespChannel(final Messenger messenger, final String name, final TypeToken<Req> reqType, final TypeToken<Resp> respType) {
        final TypeToken<ReqResMessage<Req>> reqMsgType = (TypeToken<ReqResMessage<Req>>)new TypeToken<ReqResMessage<Req>>() {}.where((TypeParameter)new TypeParameter<Req>() {}, (TypeToken)reqType);
        final TypeToken<ReqResMessage<Resp>> respMsgType = (TypeToken<ReqResMessage<Resp>>)new TypeToken<ReqResMessage<Resp>>() {}.where((TypeParameter)new TypeParameter<Resp>() {}, (TypeToken)respType);
        this.channel = messenger.getConversationChannel(name, reqMsgType, respMsgType);
    }
    
    @Override
    public Promise<Resp> request(final Req req) {
        final ReqResMessage<Req> msg = new ReqResMessage<Req>(UUID.randomUUID(), req);
        final Promise<Resp> promise = Promise.empty();
        this.channel.sendMessage(msg, new ConversationReplyListener<ReqResMessage<Resp>>() {
            @Nonnull
            @Override
            public RegistrationAction onReply(@Nonnull final ReqResMessage<Resp> reply) {
                promise.supply(reply.getBody());
                return RegistrationAction.STOP_LISTENING;
            }
            
            @Override
            public void onTimeout(@Nonnull final List<ReqResMessage<Resp>> replies) {
                promise.supplyException(new TimeoutException("Request timed out"));
            }
        }, 5L, TimeUnit.SECONDS);
        return promise;
    }
    
    @Override
    public void responseHandler(final ResponseHandler<Req, Resp> handler) {
        this.channel.newAgent((agent, message) -> {
            final UUID id = message.getConversationId();
            final Req req = message.getBody();
            final Resp resp = handler.response(req);
            if (resp != null) {
                return (ConversationReply<ReqResMessage<Resp>>)ConversationReply.of(new ReqResMessage(id, resp));
            }
            else {
                return (ConversationReply<ReqResMessage<Resp>>)ConversationReply.noReply();
            }
        });
    }
    
    @Override
    public void asyncResponseHandler(final AsyncResponseHandler<Req, Resp> handler) {
        this.channel.newAgent((agent, message) -> {
            final UUID id = message.getConversationId();
            final Req req = message.getBody();
            final Promise<Resp> promise = handler.response(req);
            if (promise != null) {
                final Promise<ReqResMessage<Resp>> composedPromise = promise.thenApplyAsync(resp -> {
                    ConversationReply<ConversationMessage> conversationReply = null;
                    if (resp == null) {
                        conversationReply = null;
                    }
                    else {
                        new(me.lucko.helper.messaging.reqresp.ReqResMessage.class)();
                        new ReqResMessage(id, resp);
                    }
                    return (ConversationReply<ReqResMessage<Resp>>)conversationReply;
                });
                return ConversationReply.ofPromise(composedPromise);
            }
            else {
                return (ConversationReply<ReqResMessage<Resp>>)ConversationReply.noReply();
            }
        });
    }
    
    @Override
    public void close() {
        this.channel.close();
    }
}
