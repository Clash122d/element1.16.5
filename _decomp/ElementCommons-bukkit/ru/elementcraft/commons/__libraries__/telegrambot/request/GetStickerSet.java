// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetStickerSetResponse;

public class GetStickerSet extends BaseRequest<GetStickerSet, GetStickerSetResponse>
{
    public GetStickerSet(final String name) {
        super(GetStickerSetResponse.class);
        this.add("name", name);
    }
}
