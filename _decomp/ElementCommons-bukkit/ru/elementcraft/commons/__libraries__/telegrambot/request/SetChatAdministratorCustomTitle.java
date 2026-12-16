// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetChatAdministratorCustomTitle extends BaseRequest<SetChatAdministratorCustomTitle, BaseResponse>
{
    public SetChatAdministratorCustomTitle(final Object chatId, final long userId, final String customTitle) {
        super(BaseResponse.class);
        ((BaseRequest<SetChatAdministratorCustomTitle, R>)((BaseRequest<SetChatAdministratorCustomTitle, R>)this).add("chat_id", chatId)).add("user_id", userId).add("custom_title", customTitle);
    }
}
