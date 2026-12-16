// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetChatDescription extends BaseRequest<SetChatDescription, BaseResponse>
{
    public SetChatDescription(final Object chatId, final String description) {
        super(BaseResponse.class);
        ((BaseRequest<SetChatDescription, R>)this).add("chat_id", chatId).add("description", description);
    }
}
