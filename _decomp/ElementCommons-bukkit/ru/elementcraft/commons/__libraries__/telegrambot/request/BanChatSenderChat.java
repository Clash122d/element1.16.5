// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class BanChatSenderChat extends BaseRequest<BanChatSenderChat, BaseResponse>
{
    public BanChatSenderChat(final Object chatId, final long sender_chat_id) {
        super(BaseResponse.class);
        ((BaseRequest<BanChatSenderChat, R>)this).add("chat_id", chatId).add("sender_chat_id", sender_chat_id);
    }
}
