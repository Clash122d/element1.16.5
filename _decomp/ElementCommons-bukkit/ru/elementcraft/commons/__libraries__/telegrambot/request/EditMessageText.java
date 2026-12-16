// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineKeyboardMarkup;
import ru.elementcraft.commons.__libraries__.telegrambot.model.LinkPreviewOptions;
import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import ru.elementcraft.commons.__libraries__.telegrambot.response.SendResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class EditMessageText extends BaseRequest<EditMessageText, BaseResponse>
{
    public EditMessageText(final Object chatId, final int messageId, final String text) {
        super(SendResponse.class);
        ((BaseRequest<EditMessageText, R>)((BaseRequest<EditMessageText, R>)this).add("chat_id", chatId)).add("message_id", messageId).add("text", text);
    }
    
    public EditMessageText(final String inlineMessageId, final String text) {
        super(BaseResponse.class);
        ((BaseRequest<EditMessageText, R>)this).add("inline_message_id", inlineMessageId).add("text", text);
    }
    
    public EditMessageText parseMode(final ParseMode parseMode) {
        return ((BaseRequest<EditMessageText, R>)this).add("parse_mode", parseMode.name());
    }
    
    public EditMessageText entities(final MessageEntity... entities) {
        return ((BaseRequest<EditMessageText, R>)this).add("entities", entities);
    }
    
    public EditMessageText linkPreviewOptions(final LinkPreviewOptions linkPreviewOptions) {
        return ((BaseRequest<EditMessageText, R>)this).add("link_preview_options", linkPreviewOptions);
    }
    
    @Deprecated
    public EditMessageText disableWebPagePreview(final boolean disableWebPagePreview) {
        return ((BaseRequest<EditMessageText, R>)this).add("disable_web_page_preview", disableWebPagePreview);
    }
    
    public EditMessageText replyMarkup(final InlineKeyboardMarkup replyMarkup) {
        return ((BaseRequest<EditMessageText, R>)this).add("reply_markup", replyMarkup);
    }
    
    public EditMessageText businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<EditMessageText, R>)this).add("business_connection_id", businessConnectionId);
    }
}
