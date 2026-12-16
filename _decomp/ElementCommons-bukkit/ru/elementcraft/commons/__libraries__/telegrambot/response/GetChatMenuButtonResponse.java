// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MenuButton;

public class GetChatMenuButtonResponse extends BaseResponse
{
    private MenuButton result;
    
    public MenuButton result() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetChatMenuButtonResponse{result=" + this.result + '}';
    }
}
