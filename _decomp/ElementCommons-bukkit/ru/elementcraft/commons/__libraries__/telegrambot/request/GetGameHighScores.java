// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetGameHighScoresResponse;

public class GetGameHighScores extends BaseRequest<GetGameHighScores, GetGameHighScoresResponse>
{
    public GetGameHighScores(final long userId, final Object chatId, final int messageId) {
        super(GetGameHighScoresResponse.class);
        ((BaseRequest<GetGameHighScores, R>)((BaseRequest<GetGameHighScores, R>)this).add("user_id", userId)).add("chat_id", chatId).add("message_id", messageId);
    }
    
    public GetGameHighScores(final long userId, final String inlineMessageId) {
        super(GetGameHighScoresResponse.class);
        ((BaseRequest<GetGameHighScores, R>)this).add("user_id", userId).add("inline_message_id", inlineMessageId);
    }
}
