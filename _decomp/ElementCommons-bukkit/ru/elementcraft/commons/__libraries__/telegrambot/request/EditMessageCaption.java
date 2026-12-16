// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineKeyboardMarkup;
import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import ru.elementcraft.commons.__libraries__.telegrambot.response.SendResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class EditMessageCaption extends BaseRequest<EditMessageCaption, BaseResponse>
{
    public EditMessageCaption(final Object chatId, final int messageId) {
        super(SendResponse.class);
        ((BaseRequest<EditMessageCaption, R>)this).add("chat_id", chatId).add("message_id", messageId);
    }
    
    public EditMessageCaption(final String inlineMessageId) {
        super(BaseResponse.class);
        this.add("inline_message_id", inlineMessageId);
    }
    
    public EditMessageCaption caption(final String caption) {
        return ((BaseRequest<EditMessageCaption, R>)this).add("caption", caption);
    }
    
    public EditMessageCaption parseMode(final ParseMode parseMode) {
        return ((BaseRequest<EditMessageCaption, R>)this).add("parse_mode", parseMode.name());
    }
    
    public EditMessageCaption captionEntities(final MessageEntity... entities) {
        return ((BaseRequest<EditMessageCaption, R>)this).add("caption_entities", entities);
    }
    
    public EditMessageCaption replyMarkup(final InlineKeyboardMarkup replyMarkup) {
        return ((BaseRequest<EditMessageCaption, R>)this).add("reply_markup", replyMarkup);
    }
    
    public EditMessageCaption showCaptionAboveMedia(final Boolean showCaptionAboveMedia) {
        return ((BaseRequest<EditMessageCaption, R>)this).add("show_caption_above_media", showCaptionAboveMedia);
    }
    
    public EditMessageCaption businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<EditMessageCaption, R>)this).add("business_connection_id", businessConnectionId);
    }
}
