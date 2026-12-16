// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.BotDescription;

public class GetMyDescriptionResponse extends BaseResponse
{
    private BotDescription result;
    
    public BotDescription botDescription() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetMyDescriptionResponse{result=" + Objects.toString(this.result) + '}';
    }
}
