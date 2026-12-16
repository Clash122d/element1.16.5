// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MaskPosition;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetStickerMaskPosition extends BaseRequest<SetStickerMaskPosition, BaseResponse>
{
    public SetStickerMaskPosition(final String sticker) {
        super(BaseResponse.class);
        this.add("sticker", sticker);
    }
    
    public SetStickerMaskPosition maskPosition(final MaskPosition maskPosition) {
        this.add("mask_position", maskPosition);
        return this;
    }
}
