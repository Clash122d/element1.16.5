// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ChatMember;

public class GetChatMemberResponse extends BaseResponse
{
    private ChatMember result;
    
    public ChatMember chatMember() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetChatMemberResponse{result=" + this.result + '}';
    }
}
