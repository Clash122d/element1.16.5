// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetStickerSetThumb extends AbstractUploadRequest<AddStickerToSet, BaseResponse>
{
    @Deprecated
    public SetStickerSetThumb(final String name, final Long userId, final Object thumb) {
        super(BaseResponse.class, "thumb", thumb);
        this.add("name", name);
        this.add("user_id", userId);
    }
    
    public SetStickerSetThumb(final String name, final Long userId) {
        super(BaseResponse.class, "name", name);
        this.add("user_id", userId);
    }
}
