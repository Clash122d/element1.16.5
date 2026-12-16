// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.StickerSet;

public class GetStickerSetResponse extends BaseResponse
{
    private StickerSet result;
    
    public StickerSet stickerSet() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetStickerSetResponse{result=" + this.result + '}';
    }
}
