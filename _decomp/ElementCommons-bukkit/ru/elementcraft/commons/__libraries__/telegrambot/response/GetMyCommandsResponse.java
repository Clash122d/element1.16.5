// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.telegrambot.model.BotCommand;

public class GetMyCommandsResponse extends BaseResponse
{
    private BotCommand[] result;
    
    public BotCommand[] commands() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetMyCommandsResponse{result=" + Arrays.toString(this.result) + '}';
    }
}
