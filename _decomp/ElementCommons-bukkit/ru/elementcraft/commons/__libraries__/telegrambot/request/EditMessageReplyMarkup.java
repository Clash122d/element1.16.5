// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineKeyboardMarkup;
import ru.elementcraft.commons.__libraries__.telegrambot.response.SendResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class EditMessageReplyMarkup extends BaseRequest<EditMessageReplyMarkup, BaseResponse>
{
    public EditMessageReplyMarkup(final Object chatId, final int messageId) {
        super(SendResponse.class);
        ((BaseRequest<EditMessageReplyMarkup, R>)this).add("chat_id", chatId).add("message_id", messageId);
    }
    
    public EditMessageReplyMarkup(final String inlineMessageId) {
        super(BaseResponse.class);
        this.add("inline_message_id", inlineMessageId);
    }
    
    public EditMessageReplyMarkup replyMarkup(final InlineKeyboardMarkup replyMarkup) {
        return ((BaseRequest<EditMessageReplyMarkup, R>)this).add("reply_markup", replyMarkup);
    }
    
    public EditMessageReplyMarkup businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<EditMessageReplyMarkup, R>)this).add("business_connection_id", businessConnectionId);
    }
}
