// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import java.io.File;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetChatPhoto extends BaseRequest<SetChatPhoto, BaseResponse>
{
    public SetChatPhoto(final Object chatId, final byte[] photo) {
        super(BaseResponse.class);
        ((BaseRequest<SetChatPhoto, R>)this).add("chat_id", chatId).add("photo", photo);
    }
    
    public SetChatPhoto(final Object chatId, final File photo) {
        super(BaseResponse.class);
        ((BaseRequest<SetChatPhoto, R>)this).add("chat_id", chatId).add("photo", photo);
    }
    
    @Override
    public boolean isMultipart() {
        return true;
    }
}
