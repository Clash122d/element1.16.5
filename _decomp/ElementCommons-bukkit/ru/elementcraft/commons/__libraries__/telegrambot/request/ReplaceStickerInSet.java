// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InputSticker;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class ReplaceStickerInSet extends BaseRequest<ReplaceStickerInSet, BaseResponse>
{
    public ReplaceStickerInSet(final Long userId, final String name, final String oldSticker, final InputSticker sticker) {
        super(BaseResponse.class);
        this.add("user_id", userId);
        this.add("name", name);
        this.add("old_sticker", oldSticker);
        this.add("sticker", sticker);
    }
}
