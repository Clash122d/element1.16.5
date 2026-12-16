// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.Keyboard;
import ru.elementcraft.commons.__libraries__.telegrambot.response.PollResponse;

public class StopPoll extends BaseRequest<StopPoll, PollResponse>
{
    public StopPoll(final Object chatId, final int messageId) {
        super(PollResponse.class);
        ((BaseRequest<StopPoll, R>)this).add("chat_id", chatId).add("message_id", messageId);
    }
    
    public StopPoll replyMarkup(final Keyboard replyMarkup) {
        return ((BaseRequest<StopPoll, R>)this).add("reply_markup", replyMarkup);
    }
    
    public StopPoll businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<StopPoll, R>)this).add("business_connection_id", businessConnectionId);
    }
}
