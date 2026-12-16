// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class UnhideGeneralForumTopic extends BaseRequest<UnhideGeneralForumTopic, BaseResponse>
{
    public UnhideGeneralForumTopic(final Long chatId) {
        this(chatId.toString());
    }
    
    public UnhideGeneralForumTopic(final String chatId) {
        super(BaseResponse.class);
        this.add("chat_id", chatId);
    }
}
