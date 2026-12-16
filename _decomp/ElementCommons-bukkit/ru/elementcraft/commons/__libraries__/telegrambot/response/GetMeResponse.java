// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.User;

public class GetMeResponse extends BaseResponse
{
    private User result;
    
    GetMeResponse() {
    }
    
    public User user() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetMeResponse{result=" + this.result + '}';
    }
}
