// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetStickerEmojiList extends BaseRequest<SetStickerEmojiList, BaseResponse>
{
    public SetStickerEmojiList(final String sticker, final String[] emojiList) {
        super(BaseResponse.class);
        this.add("sticker", sticker);
        this.add("emoji_list", emojiList);
    }
}
