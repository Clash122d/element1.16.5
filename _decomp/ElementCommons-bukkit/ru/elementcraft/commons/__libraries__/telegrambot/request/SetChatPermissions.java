// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ChatPermissions;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetChatPermissions extends BaseRequest<SetChatPermissions, BaseResponse>
{
    public SetChatPermissions(final Object chatId, final ChatPermissions permissions) {
        super(BaseResponse.class);
        ((BaseRequest<SetChatPermissions, R>)this).add("chat_id", chatId).add("permissions", permissions);
    }
    
    public SetChatPermissions useIndependentChatPermissions(final boolean useIndependentChatPermissions) {
        return ((BaseRequest<SetChatPermissions, R>)this).add("use_independent_chat_permissions", useIndependentChatPermissions);
    }
}
