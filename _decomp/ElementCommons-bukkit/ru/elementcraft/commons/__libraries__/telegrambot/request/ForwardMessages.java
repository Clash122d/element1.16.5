// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.MessageIdsResponse;

public class ForwardMessages extends BaseRequest<ForwardMessages, MessageIdsResponse>
{
    public ForwardMessages(final Object chatId, final Object fromChatId, final int[] messageIds) {
        super(MessageIdsResponse.class);
        ((BaseRequest<ForwardMessages, R>)((BaseRequest<ForwardMessages, R>)this).add("chat_id", chatId)).add("from_chat_id", fromChatId).add("message_ids", messageIds);
    }
    
    public ForwardMessages messageThreadId(final Integer messageThreadId) {
        return ((BaseRequest<ForwardMessages, R>)this).add("message_thread_id", messageThreadId);
    }
    
    public ForwardMessages disableNotification(final boolean disableNotification) {
        return ((BaseRequest<ForwardMessages, R>)this).add("disable_notification", disableNotification);
    }
    
    public ForwardMessages protectContent(final boolean protectContent) {
        return ((BaseRequest<ForwardMessages, R>)this).add("protect_content", protectContent);
    }
}
