// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageId;

public class MessageIdResponse extends BaseResponse
{
    private MessageId result;
    
    public MessageId result() {
        return this.result;
    }
    
    public Integer messageId() {
        return this.result.messageId();
    }
    
    @Override
    public String toString() {
        return "MessageIdResponse{result=" + this.result + '}';
    }
}
