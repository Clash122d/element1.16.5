// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetChatStickerSet extends BaseRequest<SetChatStickerSet, BaseResponse>
{
    public SetChatStickerSet(final Object chatId, final String stickerSetName) {
        super(BaseResponse.class);
        ((BaseRequest<SetChatStickerSet, R>)this).add("chat_id", chatId).add("sticker_set_name", stickerSetName);
    }
}
