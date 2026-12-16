// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.BotName;

public class GetMyNameResponse extends BaseResponse
{
    private BotName result;
    
    public BotName botName() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetMyNameResponse{result=" + Objects.toString(this.result) + '}';
    }
}
