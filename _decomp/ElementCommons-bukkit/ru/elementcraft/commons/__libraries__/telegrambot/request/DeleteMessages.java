// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class DeleteMessages extends BaseRequest<DeleteMessages, BaseResponse>
{
    public DeleteMessages(final Object chatId, final int[] messageIds) {
        super(BaseResponse.class);
        ((BaseRequest<DeleteMessages, R>)this).add("chat_id", chatId).add("message_ids", messageIds);
    }
}
