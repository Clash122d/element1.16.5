// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ChatFullInfo;

public class GetChatResponse extends BaseResponse
{
    private ChatFullInfo result;
    
    public ChatFullInfo chat() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetChatResponse{result=" + this.result + '}';
    }
}
