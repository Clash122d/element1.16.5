// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class DeleteMessage extends BaseRequest<DeleteMessage, BaseResponse>
{
    public DeleteMessage(final Object chatId, final int messageId) {
        super(BaseResponse.class);
        ((BaseRequest<DeleteMessage, R>)this).add("chat_id", chatId).add("message_id", messageId);
    }
}
