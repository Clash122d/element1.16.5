// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetChatMemberCountResponse;

public class GetChatMemberCount extends BaseRequest<GetChatMemberCount, GetChatMemberCountResponse>
{
    public GetChatMemberCount(final Object chatId) {
        super(GetChatMemberCountResponse.class);
        this.add("chat_id", chatId);
    }
}
