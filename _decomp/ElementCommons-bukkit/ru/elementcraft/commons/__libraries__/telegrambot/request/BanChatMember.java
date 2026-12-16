// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class BanChatMember extends BaseRequest<BanChatMember, BaseResponse>
{
    public BanChatMember(final Object chatId, final long userId) {
        super(BaseResponse.class);
        ((BaseRequest<BanChatMember, R>)this).add("chat_id", chatId).add("user_id", userId);
    }
    
    public BanChatMember untilDate(final int untilDate) {
        return ((BaseRequest<BanChatMember, R>)this).add("until_date", untilDate);
    }
    
    public BanChatMember revokeMessages(final boolean revokeMessages) {
        return ((BaseRequest<BanChatMember, R>)this).add("revoke_messages", revokeMessages);
    }
}
