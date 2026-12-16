// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetChatMembersCountResponse;

@Deprecated
public class GetChatMembersCount extends BaseRequest<GetChatMembersCount, GetChatMembersCountResponse>
{
    public GetChatMembersCount(final Object chatId) {
        super(GetChatMembersCountResponse.class);
        this.add("chat_id", chatId);
    }
}
