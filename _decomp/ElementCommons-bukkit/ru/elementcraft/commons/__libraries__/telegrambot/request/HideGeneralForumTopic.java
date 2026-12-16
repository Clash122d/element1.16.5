// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class HideGeneralForumTopic extends BaseRequest<HideGeneralForumTopic, BaseResponse>
{
    public HideGeneralForumTopic(final Long chatId) {
        this(chatId.toString());
    }
    
    public HideGeneralForumTopic(final String chatId) {
        super(BaseResponse.class);
        this.add("chat_id", chatId);
    }
}
