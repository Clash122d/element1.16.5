// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class DeclineChatJoinRequest extends BaseRequest<DeclineChatJoinRequest, BaseResponse>
{
    public DeclineChatJoinRequest(final Object chatId, final Long userId) {
        super(BaseResponse.class);
        this.add("chat_id", chatId);
        this.add("user_id", userId);
    }
}
