// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Sticker;

public class GetCustomEmojiStickersResponse extends BaseResponse
{
    private Sticker[] result;
    
    public Sticker[] result() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetCustomEmojiStickersResponse{result=" + Arrays.toString(this.result) + '}';
    }
}
