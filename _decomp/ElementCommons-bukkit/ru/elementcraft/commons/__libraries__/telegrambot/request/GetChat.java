// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetChatResponse;

public class GetChat extends BaseRequest<GetChat, GetChatResponse>
{
    public GetChat(final Object chatId) {
        super(GetChatResponse.class);
        this.add("chat_id", chatId);
    }
}
