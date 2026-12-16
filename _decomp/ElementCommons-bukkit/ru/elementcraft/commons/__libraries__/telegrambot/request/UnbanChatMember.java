// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class UnbanChatMember extends BaseRequest<UnbanChatMember, BaseResponse>
{
    public UnbanChatMember(final Object chatId, final long userId) {
        super(BaseResponse.class);
        ((BaseRequest<UnbanChatMember, R>)this).add("chat_id", chatId).add("user_id", userId);
    }
    
    public UnbanChatMember onlyIfBanned(final boolean onlyIfBanned) {
        return ((BaseRequest<UnbanChatMember, R>)this).add("only_if_banned", onlyIfBanned);
    }
}
