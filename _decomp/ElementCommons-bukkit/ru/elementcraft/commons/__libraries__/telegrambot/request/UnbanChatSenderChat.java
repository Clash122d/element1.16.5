// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class UnbanChatSenderChat extends BaseRequest<UnbanChatSenderChat, BaseResponse>
{
    public UnbanChatSenderChat(final Object chatId, final long sender_chat_id) {
        super(BaseResponse.class);
        ((BaseRequest<UnbanChatSenderChat, R>)this).add("chat_id", chatId).add("sender_chat_id", sender_chat_id);
    }
}
