// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class EditGeneralForumTopic extends BaseRequest<EditGeneralForumTopic, BaseResponse>
{
    public EditGeneralForumTopic(final Long chatId, final String name) {
        this(chatId.toString(), name);
    }
    
    public EditGeneralForumTopic(final String chatId, final String name) {
        super(BaseResponse.class);
        this.add("chat_id", chatId);
        this.add("name", name);
    }
}
