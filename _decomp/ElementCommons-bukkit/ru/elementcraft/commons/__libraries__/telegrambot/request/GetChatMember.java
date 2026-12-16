// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetChatMemberResponse;

public class GetChatMember extends BaseRequest<GetChatMember, GetChatMemberResponse>
{
    public GetChatMember(final Object chatId, final long userId) {
        super(GetChatMemberResponse.class);
        ((BaseRequest<GetChatMember, R>)this).add("chat_id", chatId).add("user_id", userId);
    }
}
