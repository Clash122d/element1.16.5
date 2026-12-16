// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ChatMember;
import java.util.List;

public class GetChatAdministratorsResponse extends BaseResponse
{
    private List<ChatMember> result;
    
    public List<ChatMember> administrators() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetChatAdministratorsResponse{result=" + this.result + '}';
    }
}
