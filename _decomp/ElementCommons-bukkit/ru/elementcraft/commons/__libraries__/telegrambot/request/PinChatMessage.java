// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class PinChatMessage extends BaseRequest<PinChatMessage, BaseResponse>
{
    public PinChatMessage(final Object chatId, final int messageId) {
        super(BaseResponse.class);
        ((BaseRequest<PinChatMessage, R>)this).add("chat_id", chatId).add("message_id", messageId);
    }
    
    public PinChatMessage disableNotification(final boolean disableNotification) {
        return ((BaseRequest<PinChatMessage, R>)this).add("disable_notification", disableNotification);
    }
    
    public PinChatMessage businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<PinChatMessage, R>)this).add("business_connection_id", businessConnectionId);
    }
}
