// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MenuButton;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetChatMenuButton extends BaseRequest<SetChatMenuButton, BaseResponse>
{
    public SetChatMenuButton() {
        super(BaseResponse.class);
    }
    
    public SetChatMenuButton chatId(final long chatId) {
        return ((BaseRequest<SetChatMenuButton, R>)this).add("chat_id", chatId);
    }
    
    public SetChatMenuButton menuButton(final MenuButton menuButton) {
        return ((BaseRequest<SetChatMenuButton, R>)this).add("menu_button", menuButton);
    }
}
