// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.Poll;

public class PollResponse extends BaseResponse
{
    private Poll result;
    
    public Poll poll() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "PollResponse{result=" + this.result + '}';
    }
}
