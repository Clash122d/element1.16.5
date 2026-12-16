// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class UnpinAllGeneralForumTopicMessages extends BaseRequest<UnpinAllGeneralForumTopicMessages, BaseResponse>
{
    public UnpinAllGeneralForumTopicMessages(final Long chatId) {
        this(chatId.toString());
    }
    
    public UnpinAllGeneralForumTopicMessages(final String chatId) {
        super(BaseResponse.class);
        this.add("chat_id", chatId);
    }
}
