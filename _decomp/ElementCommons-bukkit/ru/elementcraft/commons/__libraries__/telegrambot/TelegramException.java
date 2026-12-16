// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class TelegramException extends Exception
{
    private BaseResponse response;
    
    public TelegramException(final String message, final BaseResponse response) {
        super(message);
        this.response = response;
    }
    
    public TelegramException(final Exception e) {
        super(e);
    }
    
    public BaseResponse response() {
        return this.response;
    }
}
