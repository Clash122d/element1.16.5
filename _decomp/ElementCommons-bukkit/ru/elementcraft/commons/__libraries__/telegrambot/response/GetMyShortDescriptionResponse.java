// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.BotShortDescription;

public class GetMyShortDescriptionResponse extends BaseResponse
{
    private BotShortDescription result;
    
    public BotShortDescription botShortDescription() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetMyShortDescriptionResponse{result=" + Objects.toString(this.result) + '}';
    }
}
