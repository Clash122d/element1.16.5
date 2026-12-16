// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.Update;
import java.util.List;

public class GetUpdatesResponse extends BaseResponse
{
    private List<Update> result;
    
    GetUpdatesResponse() {
    }
    
    public List<Update> updates() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetUpdatesResponse{result=" + this.result + '}';
    }
}
