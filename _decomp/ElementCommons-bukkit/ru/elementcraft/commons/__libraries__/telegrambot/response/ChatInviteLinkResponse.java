// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ChatInviteLink;

public class ChatInviteLinkResponse extends BaseResponse
{
    private ChatInviteLink result;
    
    public ChatInviteLink chatInviteLink() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "ChatInviteLinkResponse{result=" + this.result + '}';
    }
}
