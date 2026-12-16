// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

@Deprecated
public class GetChatMembersCountResponse extends BaseResponse
{
    private int result;
    
    public int count() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetChatMembersCountResponse{result=" + this.result + '}';
    }
}
