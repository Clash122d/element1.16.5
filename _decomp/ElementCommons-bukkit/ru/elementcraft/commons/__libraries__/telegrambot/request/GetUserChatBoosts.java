// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.UserChatBoostsResponse;

public class GetUserChatBoosts extends BaseRequest<GetUserChatBoosts, UserChatBoostsResponse>
{
    public GetUserChatBoosts(final Object chatId, final Long userId) {
        super(UserChatBoostsResponse.class);
        ((BaseRequest<GetUserChatBoosts, R>)this).add("chat_id", chatId).add("user_id", userId);
    }
}
