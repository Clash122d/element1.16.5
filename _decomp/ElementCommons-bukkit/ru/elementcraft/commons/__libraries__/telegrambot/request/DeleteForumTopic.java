// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class DeleteForumTopic extends BaseRequest<DeleteForumTopic, BaseResponse>
{
    @Deprecated
    public DeleteForumTopic(final Integer chatId, final Integer messageThreadId) {
        this(chatId.toString(), messageThreadId);
    }
    
    public DeleteForumTopic(final Long chatId, final Integer messageThreadId) {
        this(chatId.toString(), messageThreadId);
    }
    
    public DeleteForumTopic(final String chatId, final Integer messageThreadId) {
        super(BaseResponse.class);
        this.add("chat_id", chatId);
        this.add("message_thread_id", messageThreadId);
    }
}
