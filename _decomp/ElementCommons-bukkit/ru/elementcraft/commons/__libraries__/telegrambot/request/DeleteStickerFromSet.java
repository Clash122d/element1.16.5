// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class DeleteStickerFromSet extends BaseRequest<DeleteStickerFromSet, BaseResponse>
{
    public DeleteStickerFromSet(final String sticker) {
        super(BaseResponse.class);
        this.add("sticker", sticker);
    }
}
