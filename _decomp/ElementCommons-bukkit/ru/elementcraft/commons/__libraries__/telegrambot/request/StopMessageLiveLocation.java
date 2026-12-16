// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineKeyboardMarkup;
import ru.elementcraft.commons.__libraries__.telegrambot.response.SendResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class StopMessageLiveLocation extends BaseRequest<StopMessageLiveLocation, BaseResponse>
{
    public StopMessageLiveLocation(final Object chatId, final int messageId) {
        super(SendResponse.class);
        ((BaseRequest<StopMessageLiveLocation, R>)this).add("chat_id", chatId).add("message_id", messageId);
    }
    
    public StopMessageLiveLocation(final String inlineMessageId) {
        super(BaseResponse.class);
        this.add("inline_message_id", inlineMessageId);
    }
    
    public StopMessageLiveLocation replyMarkup(final InlineKeyboardMarkup replyMarkup) {
        return ((BaseRequest<StopMessageLiveLocation, R>)this).add("reply_markup", replyMarkup);
    }
    
    public StopMessageLiveLocation businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<StopMessageLiveLocation, R>)this).add("business_connection_id", businessConnectionId);
    }
}
