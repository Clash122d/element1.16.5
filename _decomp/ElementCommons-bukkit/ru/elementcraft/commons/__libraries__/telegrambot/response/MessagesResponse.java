// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Message;

public class MessagesResponse extends BaseResponse
{
    private Message[] result;
    
    MessagesResponse() {
    }
    
    public Message[] messages() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "MessagesResponse{result=" + Arrays.toString(this.result) + '}';
    }
}
