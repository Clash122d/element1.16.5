// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.Keyboard;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ReplyParameters;
import ru.elementcraft.commons.__libraries__.telegrambot.response.SendResponse;

public abstract class AbstractSendRequest<T extends AbstractSendRequest<T>> extends BaseRequest<T, SendResponse>
{
    public AbstractSendRequest(final Object chatId) {
        super(SendResponse.class);
        this.add("chat_id", chatId);
    }
    
    public T messageEffectId(final String messageEffectId) {
        return this.add("message_effect_id", messageEffectId);
    }
    
    public T businessConnectionId(final String businessConnectionId) {
        return this.add("business_connection_id", businessConnectionId);
    }
    
    public T messageThreadId(final Integer messageThreadId) {
        return this.add("message_thread_id", messageThreadId);
    }
    
    public T disableNotification(final boolean disableNotification) {
        return this.add("disable_notification", disableNotification);
    }
    
    public T replyParameters(final ReplyParameters replyParameters) {
        return this.add("reply_parameters", replyParameters);
    }
    
    public T replyToMessageId(final int replyToMessageId) {
        return this.add("reply_to_message_id", replyToMessageId);
    }
    
    public T allowSendingWithoutReply(final boolean allowSendingWithoutReply) {
        return this.add("allow_sending_without_reply", allowSendingWithoutReply);
    }
    
    public T replyMarkup(final Keyboard replyMarkup) {
        return this.add("reply_markup", replyMarkup);
    }
    
    public T protectContent(final boolean protectContent) {
        return this.add("protect_content", protectContent);
    }
    
    public T allowPaidBroadcast(final boolean allowPaidBroadcast) {
        return this.add("allow_paid_broadcast", allowPaidBroadcast);
    }
}
