// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.Sticker;
import java.util.List;

public class GetForumTopicIconStickersResponse extends BaseResponse
{
    private List<Sticker> result;
    
    GetForumTopicIconStickersResponse() {
    }
    
    public List<Sticker> stickers() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetForumTopicIconStickersResponse{result=" + this.result + '}';
    }
}
