// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.Sticker;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetStickerSetThumbnail extends AbstractUploadRequest<AddStickerToSet, BaseResponse>
{
    @Deprecated
    public SetStickerSetThumbnail(final String name, final Long userId, final Object thumbnail) {
        super(BaseResponse.class, "thumbnail", thumbnail);
        this.add("name", name);
        this.add("user_id", userId);
    }
    
    @Deprecated
    public SetStickerSetThumbnail(final String name, final Long userId) {
        super(BaseResponse.class, "name", name);
        this.add("user_id", userId);
    }
    
    public SetStickerSetThumbnail(final String name, final Long userId, final Object thumbnail, final Sticker.Format format) {
        super(BaseResponse.class, "thumbnail", thumbnail);
        this.add("name", name);
        this.add("user_id", userId);
        this.add("format", format);
    }
    
    public SetStickerSetThumbnail(final String name, final Long userId, final Sticker.Format format) {
        super(BaseResponse.class, "name", name);
        this.add("user_id", userId);
        this.add("format", format);
    }
}
