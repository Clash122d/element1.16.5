// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageId;

public class MessageIdsResponse extends BaseResponse
{
    private MessageId[] result;
    
    public MessageId[] result() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "MessageIdsResponse{result=" + Arrays.toString(this.result) + '}';
    }
}
