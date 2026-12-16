// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class UnpinChatMessage extends BaseRequest<UnpinChatMessage, BaseResponse>
{
    public UnpinChatMessage(final Object chatId) {
        super(BaseResponse.class);
        this.add("chat_id", chatId);
    }
    
    public UnpinChatMessage messageId(final Integer messageId) {
        return ((BaseRequest<UnpinChatMessage, R>)this).add("message_id", messageId);
    }
    
    public UnpinChatMessage businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<UnpinChatMessage, R>)this).add("business_connection_id", businessConnectionId);
    }
}
