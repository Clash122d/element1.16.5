// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetChatMenuButtonResponse;

public class GetChatMenuButton extends BaseRequest<GetChatMenuButton, GetChatMenuButtonResponse>
{
    public GetChatMenuButton() {
        super(GetChatMenuButtonResponse.class);
    }
    
    public GetChatMenuButton chatId(final long chatId) {
        return ((BaseRequest<GetChatMenuButton, R>)this).add("chat_id", chatId);
    }
}
