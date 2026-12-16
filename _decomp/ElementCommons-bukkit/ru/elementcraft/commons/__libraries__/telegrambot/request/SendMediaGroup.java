// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ReplyParameters;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InputMedia;
import ru.elementcraft.commons.__libraries__.telegrambot.response.MessagesResponse;

public class SendMediaGroup extends BaseRequest<SendMediaGroup, MessagesResponse>
{
    private boolean isMultipart;
    
    public SendMediaGroup(final Object chatId, final InputMedia<?>... media) {
        super(MessagesResponse.class);
        this.isMultipart = false;
        ((BaseRequest<SendMediaGroup, R>)this).add("chat_id", chatId).add("media", media);
        for (final InputMedia<?> m : media) {
            final Map<String, Object> attachments = m.getAttachments();
            if (attachments != null && attachments.size() > 0) {
                this.addAll(attachments);
                this.isMultipart = true;
            }
            if (m.inputFile() != null) {
                this.add(m.getInputFileId(), m.inputFile());
                this.isMultipart = true;
            }
        }
    }
    
    public SendMediaGroup businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<SendMediaGroup, R>)this).add("business_connection_id", businessConnectionId);
    }
    
    public SendMediaGroup messageThreadId(final Integer messageThreadId) {
        return ((BaseRequest<SendMediaGroup, R>)this).add("message_thread_id", messageThreadId);
    }
    
    public SendMediaGroup replyParameters(final ReplyParameters replyParameters) {
        return ((BaseRequest<SendMediaGroup, R>)this).add("reply_parameters", replyParameters);
    }
    
    public SendMediaGroup replyToMessageId(final int replyToMessageId) {
        return ((BaseRequest<SendMediaGroup, R>)this).add("reply_to_message_id", replyToMessageId);
    }
    
    public SendMediaGroup allowSendingWithoutReply(final boolean allowSendingWithoutReply) {
        return ((BaseRequest<SendMediaGroup, R>)this).add("allow_sending_without_reply", allowSendingWithoutReply);
    }
    
    public SendMediaGroup disableNotification(final boolean disableNotification) {
        return ((BaseRequest<SendMediaGroup, R>)this).add("disable_notification", disableNotification);
    }
    
    public SendMediaGroup protectContent(final boolean protectContent) {
        return ((BaseRequest<SendMediaGroup, R>)this).add("protect_content", protectContent);
    }
    
    @Override
    public boolean isMultipart() {
        return this.isMultipart;
    }
}
