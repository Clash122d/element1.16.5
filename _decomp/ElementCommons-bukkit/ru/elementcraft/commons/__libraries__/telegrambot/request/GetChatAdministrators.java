// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetChatAdministratorsResponse;

public class GetChatAdministrators extends BaseRequest<GetChatAdministrators, GetChatAdministratorsResponse>
{
    public GetChatAdministrators(final Object chatId) {
        super(GetChatAdministratorsResponse.class);
        this.add("chat_id", chatId);
    }
}
