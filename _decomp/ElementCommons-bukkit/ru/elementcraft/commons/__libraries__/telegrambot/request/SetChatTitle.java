// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetChatTitle extends BaseRequest<SetChatTitle, BaseResponse>
{
    public SetChatTitle(final Object chatId, final String title) {
        super(BaseResponse.class);
        ((BaseRequest<SetChatTitle, R>)this).add("chat_id", chatId).add("title", title);
    }
}
