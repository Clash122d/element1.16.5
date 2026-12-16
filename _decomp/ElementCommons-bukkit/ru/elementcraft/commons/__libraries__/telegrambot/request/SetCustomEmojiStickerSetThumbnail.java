// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetCustomEmojiStickerSetThumbnail extends BaseRequest<SetCustomEmojiStickerSetThumbnail, BaseResponse>
{
    public SetCustomEmojiStickerSetThumbnail(final String name) {
        super(BaseResponse.class);
        this.add("name", name);
    }
    
    public SetCustomEmojiStickerSetThumbnail customEmojiId(final String customEmojiId) {
        this.add("custom_emoji_id", customEmojiId);
        return this;
    }
}
