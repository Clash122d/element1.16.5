// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

public class GetChatMemberCountResponse extends BaseResponse
{
    private int result;
    
    public int count() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetChatMemberCountResponse{result=" + this.result + '}';
    }
}
