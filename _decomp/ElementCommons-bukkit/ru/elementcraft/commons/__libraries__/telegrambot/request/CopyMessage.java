// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.Keyboard;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ReplyParameters;
import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import ru.elementcraft.commons.__libraries__.telegrambot.response.MessageIdResponse;

public class CopyMessage extends BaseRequest<CopyMessage, MessageIdResponse>
{
    public CopyMessage(final Object chatId, final Object fromChatId, final int messageId) {
        super(MessageIdResponse.class);
        ((BaseRequest<CopyMessage, R>)((BaseRequest<CopyMessage, R>)this).add("chat_id", chatId)).add("from_chat_id", fromChatId).add("message_id", messageId);
    }
    
    public CopyMessage messageThreadId(final Integer messageThreadId) {
        return ((BaseRequest<CopyMessage, R>)this).add("message_thread_id", messageThreadId);
    }
    
    public CopyMessage caption(final String caption) {
        return ((BaseRequest<CopyMessage, R>)this).add("caption", caption);
    }
    
    public CopyMessage parseMode(final ParseMode parseMode) {
        return ((BaseRequest<CopyMessage, R>)this).add("parse_mode", parseMode.name());
    }
    
    public CopyMessage captionEntities(final MessageEntity... entities) {
        return ((BaseRequest<CopyMessage, R>)this).add("caption_entities", entities);
    }
    
    public CopyMessage replyParameters(final ReplyParameters replyParameters) {
        return ((BaseRequest<CopyMessage, R>)this).add("reply_parameters", replyParameters);
    }
    
    public CopyMessage allowSendingWithoutReply(final boolean allowSendingWithoutReply) {
        return ((BaseRequest<CopyMessage, R>)this).add("allow_sending_without_reply", allowSendingWithoutReply);
    }
    
    public CopyMessage replyToMessageId(final int replyToMessageId) {
        return ((BaseRequest<CopyMessage, R>)this).add("reply_to_message_id", replyToMessageId);
    }
    
    public CopyMessage replyMarkup(final Keyboard replyMarkup) {
        return ((BaseRequest<CopyMessage, R>)this).add("reply_markup", replyMarkup);
    }
    
    public CopyMessage showCaptionAboveMedia(final boolean showCaptionAboveMedia) {
        return ((BaseRequest<CopyMessage, R>)this).add("show_caption_above_media", showCaptionAboveMedia);
    }
    
    public CopyMessage disableNotification(final boolean disableNotification) {
        return ((BaseRequest<CopyMessage, R>)this).add("disable_notification", disableNotification);
    }
    
    public CopyMessage protectContent(final boolean protectContent) {
        return ((BaseRequest<CopyMessage, R>)this).add("protect_content", protectContent);
    }
    
    public CopyMessage allowPaidBroadcast(final boolean allowPaidBroadcast) {
        return ((BaseRequest<CopyMessage, R>)this).add("allow_paid_broadcast", allowPaidBroadcast);
    }
}
