// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

@Deprecated
public class KickChatMember extends BaseRequest<KickChatMember, BaseResponse>
{
    public KickChatMember(final Object chatId, final long userId) {
        super(BaseResponse.class);
        ((BaseRequest<KickChatMember, R>)this).add("chat_id", chatId).add("user_id", userId);
    }
    
    public KickChatMember untilDate(final int untilDate) {
        return ((BaseRequest<KickChatMember, R>)this).add("until_date", untilDate);
    }
    
    public KickChatMember revokeMessages(final boolean revokeMessages) {
        return ((BaseRequest<KickChatMember, R>)this).add("revoke_messages", revokeMessages);
    }
}
