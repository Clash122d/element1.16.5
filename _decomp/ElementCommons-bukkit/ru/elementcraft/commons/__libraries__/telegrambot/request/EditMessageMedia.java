// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineKeyboardMarkup;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.telegrambot.response.SendResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InputMedia;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class EditMessageMedia extends BaseRequest<EditMessageMedia, BaseResponse>
{
    private boolean isMultipart;
    private InputMedia<?> media;
    
    public EditMessageMedia(final Object chatId, final int messageId, final InputMedia<?> media) {
        super(SendResponse.class);
        ((BaseRequest<EditMessageMedia, R>)this).add("chat_id", chatId).add("message_id", messageId);
        this.addMedia(media);
    }
    
    public EditMessageMedia(final String inlineMessageId, final InputMedia<?> media) {
        super(BaseResponse.class);
        this.add("inline_message_id", inlineMessageId);
        this.addMedia(media);
    }
    
    private void addMedia(final InputMedia<?> media) {
        this.add("media", this.media = media);
        final Map<String, Object> attachments = media.getAttachments();
        if (attachments != null && attachments.size() > 0) {
            this.addAll(attachments);
            this.isMultipart = true;
        }
        if (media.inputFile() != null) {
            this.add(media.getInputFileId(), media.inputFile());
            this.isMultipart = true;
        }
    }
    
    public EditMessageMedia replyMarkup(final InlineKeyboardMarkup replyMarkup) {
        return ((BaseRequest<EditMessageMedia, R>)this).add("reply_markup", replyMarkup);
    }
    
    public EditMessageMedia businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<EditMessageMedia, R>)this).add("business_connection_id", businessConnectionId);
    }
    
    @Override
    public boolean isMultipart() {
        return this.isMultipart;
    }
    
    @Override
    public String getFileName() {
        return this.media.getFileName();
    }
    
    @Override
    public String getContentType() {
        return this.media.getContentType();
    }
}
