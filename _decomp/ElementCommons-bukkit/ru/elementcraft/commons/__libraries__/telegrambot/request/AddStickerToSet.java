// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MaskPosition;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InputSticker;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class AddStickerToSet extends AbstractUploadRequest<AddStickerToSet, BaseResponse>
{
    public AddStickerToSet(final Long userId, final String name, final InputSticker sticker) {
        super(BaseResponse.class, attachName(sticker), attachment(sticker));
        this.add("user_id", userId);
        this.add("name", name);
        this.add("sticker", sticker);
    }
    
    private static String attachName(final InputSticker sticker) {
        return (sticker.getAttachment() != null) ? sticker.getAttachName() : "sticker_id";
    }
    
    private static Object attachment(final InputSticker sticker) {
        return (sticker.getAttachment() != null) ? sticker.getAttachment() : "sticker_id";
    }
    
    @Deprecated
    public AddStickerToSet maskPosition(final MaskPosition maskPosition) {
        return ((BaseRequest<AddStickerToSet, R>)this).add("mask_position", maskPosition);
    }
}
