// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.SendResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetGameScore extends BaseRequest<SetGameScore, BaseResponse>
{
    public SetGameScore(final long userId, final int score, final Object chatId, final int messageId) {
        super(SendResponse.class);
        ((BaseRequest<SetGameScore, R>)((BaseRequest<SetGameScore, R>)((BaseRequest<SetGameScore, R>)this).add("user_id", userId)).add("score", score)).add("chat_id", chatId).add("message_id", messageId);
    }
    
    public SetGameScore(final long userId, final int score, final String inlineMessageId) {
        super(BaseResponse.class);
        ((BaseRequest<SetGameScore, R>)((BaseRequest<SetGameScore, R>)this).add("user_id", userId)).add("score", score).add("inline_message_id", inlineMessageId);
    }
    
    public SetGameScore force(final boolean force) {
        return ((BaseRequest<SetGameScore, R>)this).add("force", force);
    }
    
    public SetGameScore disableEditMessage(final boolean disableEditMessage) {
        return ((BaseRequest<SetGameScore, R>)this).add("disable_edit_message", disableEditMessage);
    }
}
