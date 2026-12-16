// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class DeleteStickerSet extends BaseRequest<DeleteStickerSet, BaseResponse>
{
    public DeleteStickerSet(final String name) {
        super(BaseResponse.class);
        this.add("name", name);
    }
}
