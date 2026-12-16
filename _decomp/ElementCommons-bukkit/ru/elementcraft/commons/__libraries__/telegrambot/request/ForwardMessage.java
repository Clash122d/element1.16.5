// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.SendResponse;

public class ForwardMessage extends BaseRequest<ForwardMessage, SendResponse>
{
    public ForwardMessage(final Object chatId, final Object fromChatId, final int messageId) {
        super(SendResponse.class);
        ((BaseRequest<ForwardMessage, R>)((BaseRequest<ForwardMessage, R>)this).add("chat_id", chatId)).add("from_chat_id", fromChatId).add("message_id", messageId);
    }
    
    public ForwardMessage messageThreadId(final Integer messageThreadId) {
        return ((BaseRequest<ForwardMessage, R>)this).add("message_thread_id", messageThreadId);
    }
    
    public ForwardMessage disableNotification(final boolean disableNotification) {
        return ((BaseRequest<ForwardMessage, R>)this).add("disable_notification", disableNotification);
    }
    
    public ForwardMessage protectContent(final boolean protectContent) {
        return ((BaseRequest<ForwardMessage, R>)this).add("protect_content", protectContent);
    }
}
