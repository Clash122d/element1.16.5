// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.reaction.ReactionType;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetMessageReaction extends BaseRequest<SetMessageReaction, BaseResponse>
{
    public SetMessageReaction(final Object chatId, final int messageId, final ReactionType... reactions) {
        super(BaseResponse.class);
        ((BaseRequest<SetMessageReaction, R>)((BaseRequest<SetMessageReaction, R>)this).add("chat_id", chatId)).add("message_id", messageId).add("reaction", reactions);
    }
    
    public SetMessageReaction(final Object chatId, final int messageId) {
        super(BaseResponse.class);
        ((BaseRequest<SetMessageReaction, R>)this).add("chat_id", chatId).add("message_id", messageId);
    }
    
    public SetMessageReaction isBig(final boolean isBig) {
        return ((BaseRequest<SetMessageReaction, R>)this).add("is_big", isBig);
    }
}
