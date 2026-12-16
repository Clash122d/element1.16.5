// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.Sticker;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InputSticker;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class CreateNewStickerSet extends BaseRequest<CreateNewStickerSet, BaseResponse>
{
    public CreateNewStickerSet(final Long userId, final String name, final String title, final InputSticker[] stickers) {
        super(BaseResponse.class);
        this.add("user_id", userId);
        this.add("name", name);
        this.add("title", title);
        this.add("stickers", stickers);
        for (final InputSticker sticker : stickers) {
            if (sticker.getAttachment() != null) {
                this.add(sticker.getAttachName(), sticker.getAttachment());
            }
        }
    }
    
    @Deprecated
    public CreateNewStickerSet(final Long userId, final String name, final String title, final InputSticker[] stickers, final Sticker.Format stickerFormat) {
        this(userId, name, title, stickers);
    }
    
    @Override
    public boolean isMultipart() {
        return true;
    }
    
    public CreateNewStickerSet stickerType(final Sticker.Type stickerType) {
        return ((BaseRequest<CreateNewStickerSet, R>)this).add("sticker_type", stickerType.name());
    }
    
    public CreateNewStickerSet needsRepainting(final boolean needsRepainting) {
        return ((BaseRequest<CreateNewStickerSet, R>)this).add("needs_repainting", needsRepainting);
    }
}
