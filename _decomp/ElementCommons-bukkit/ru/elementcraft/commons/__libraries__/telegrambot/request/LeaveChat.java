// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class LeaveChat extends BaseRequest<LeaveChat, BaseResponse>
{
    public LeaveChat(final Object chatId) {
        super(BaseResponse.class);
        this.add("chat_id", chatId);
    }
}
