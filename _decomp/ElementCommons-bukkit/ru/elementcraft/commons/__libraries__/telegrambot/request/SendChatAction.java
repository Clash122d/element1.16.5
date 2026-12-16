// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ChatAction;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SendChatAction extends BaseRequest<SendChatAction, BaseResponse>
{
    public SendChatAction(final Object chatId, final String action) {
        super(BaseResponse.class);
        ((BaseRequest<SendChatAction, R>)this).add("chat_id", chatId).add("action", action);
    }
    
    public SendChatAction(final Object chatId, final ChatAction action) {
        super(BaseResponse.class);
        ((BaseRequest<SendChatAction, R>)this).add("chat_id", chatId).add("action", action.name());
    }
    
    public SendChatAction messageThreadId(final int message_thread_id) {
        this.add("message_thread_id", message_thread_id);
        return this;
    }
    
    public SendChatAction businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<SendChatAction, R>)this).add("business_connection_id", businessConnectionId);
    }
}
