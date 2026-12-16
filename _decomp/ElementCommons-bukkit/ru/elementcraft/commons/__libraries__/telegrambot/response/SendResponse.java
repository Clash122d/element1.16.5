// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.Message;

public class SendResponse extends BaseResponse
{
    private Message result;
    
    SendResponse() {
    }
    
    public Message message() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "SendResponse{result=" + this.result + '}';
    }
}
