// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetCustomEmojiStickersResponse;

public class GetCustomEmojiStickers extends BaseRequest<GetCustomEmojiStickers, GetCustomEmojiStickersResponse>
{
    public GetCustomEmojiStickers(final String... custom_emoji_ids) {
        super(GetCustomEmojiStickersResponse.class);
        this.add("custom_emoji_ids", custom_emoji_ids);
    }
}
