// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.Sticker;
import ru.elementcraft.commons.__libraries__.telegrambot.response.GetFileResponse;

public class UploadStickerFile extends AbstractUploadRequest<UploadStickerFile, GetFileResponse>
{
    public UploadStickerFile(final Long userId, final Object sticker, final Sticker.Format stickerFormat) {
        super(GetFileResponse.class, "sticker", sticker);
        this.add("user_id", userId);
        this.add("sticker_format", stickerFormat.name().toLowerCase());
    }
}
