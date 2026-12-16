// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ForceReply;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ReplyKeyboardRemove;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ReplyKeyboardMarkup;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineKeyboardMarkup;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ReplyParameters;
import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InputPaidMedia;
import ru.elementcraft.commons.__libraries__.telegrambot.response.SendResponse;

public class SendPaidMedia extends BaseRequest<SendPaidMedia, SendResponse>
{
    private boolean isMultipart;
    
    public SendPaidMedia(final Object chatId, final Integer starCount, final InputPaidMedia... media) {
        super(SendResponse.class);
        this.isMultipart = false;
        ((BaseRequest<SendPaidMedia, R>)((BaseRequest<SendPaidMedia, R>)this).add("chat_id", chatId)).add("star_count", starCount).add("media", media);
        for (final InputPaidMedia m : media) {
            final Map<String, Object> attachments = m.getAttachments();
            if (attachments != null && !attachments.isEmpty()) {
                this.addAll(attachments);
                this.isMultipart = true;
            }
            if (m.inputFile() != null) {
                this.add(m.getInputFileId(), m.inputFile());
                this.isMultipart = true;
            }
        }
    }
    
    @Override
    public boolean isMultipart() {
        return this.isMultipart;
    }
    
    public SendPaidMedia caption(final String caption) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("caption", caption);
    }
    
    public SendPaidMedia parseMode(final ParseMode parseMode) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("parse_mode", parseMode.name());
    }
    
    public SendPaidMedia captionEntities(final MessageEntity... entities) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("caption_entities", entities);
    }
    
    public SendPaidMedia showCaptionAboveMedia(final boolean showCaptionAboveMedia) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("show_caption_above_media", showCaptionAboveMedia);
    }
    
    public SendPaidMedia disableNotification(final boolean disableNotification) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("disable_notification", disableNotification);
    }
    
    public SendPaidMedia protectContent(final boolean protectContent) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("protect_content", protectContent);
    }
    
    public SendPaidMedia replyParameters(final ReplyParameters replyParameters) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("reply_parameters", replyParameters);
    }
    
    public SendPaidMedia businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("business_connection_id", businessConnectionId);
    }
    
    public SendPaidMedia replyMarkup(final InlineKeyboardMarkup replyMarkup) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("reply_markup", replyMarkup);
    }
    
    public SendPaidMedia replyMarkup(final ReplyKeyboardMarkup replyMarkup) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("reply_markup", replyMarkup);
    }
    
    public SendPaidMedia replyMarkup(final ReplyKeyboardRemove replyMarkup) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("reply_markup", replyMarkup);
    }
    
    public SendPaidMedia replyMarkup(final ForceReply replyMarkup) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("reply_markup", replyMarkup);
    }
    
    public SendPaidMedia payload(final String payload) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("payload", payload);
    }
    
    public SendPaidMedia allowPaidBroadcast(final boolean allowPaidBroadcast) {
        return ((BaseRequest<SendPaidMedia, R>)this).add("allow_paid_broadcast", allowPaidBroadcast);
    }
}
