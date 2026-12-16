// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetStickerKeywords extends BaseRequest<SetStickerKeywords, BaseResponse>
{
    public SetStickerKeywords(final String sticker) {
        super(BaseResponse.class);
        this.add("sticker", sticker);
    }
    
    public SetStickerKeywords keywords(final String[] keywords) {
        this.add("keywords", keywords);
        return this;
    }
}
