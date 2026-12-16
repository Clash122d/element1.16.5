// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.SentWebAppMessage;

public class SentWebAppMessageResponse extends BaseResponse
{
    private SentWebAppMessage result;
    
    public SentWebAppMessage sentWebAppMessage() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "SentWebAppMessageResponse{result=" + this.result + '}';
    }
}
