// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetStickerPositionInSet extends BaseRequest<SetStickerPositionInSet, BaseResponse>
{
    public SetStickerPositionInSet(final String sticker, final int position) {
        super(BaseResponse.class);
        ((BaseRequest<SetStickerPositionInSet, R>)this).add("sticker", sticker).add("position", position);
    }
}
