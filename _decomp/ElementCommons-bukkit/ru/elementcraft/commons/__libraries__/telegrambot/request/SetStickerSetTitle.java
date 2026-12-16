// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetStickerSetTitle extends BaseRequest<SetStickerSetTitle, BaseResponse>
{
    public SetStickerSetTitle(final String name, final String title) {
        super(BaseResponse.class);
        this.add("name", name);
        this.add("title", title);
    }
}
