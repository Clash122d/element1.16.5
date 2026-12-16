// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ChatPermissions;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class RestrictChatMember extends BaseRequest<RestrictChatMember, BaseResponse>
{
    public RestrictChatMember(final Object chatId, final long userId, final ChatPermissions permissions) {
        super(BaseResponse.class);
        ((BaseRequest<RestrictChatMember, R>)((BaseRequest<RestrictChatMember, R>)this).add("chat_id", chatId)).add("user_id", userId).add("permissions", permissions);
    }
    
    public RestrictChatMember untilDate(final int untilDate) {
        return ((BaseRequest<RestrictChatMember, R>)this).add("until_date", untilDate);
    }
    
    public RestrictChatMember useIndependentChatPermissions(final boolean useIndependentChatPermissions) {
        return ((BaseRequest<RestrictChatMember, R>)this).add("use_independent_chat_permissions", useIndependentChatPermissions);
    }
}
