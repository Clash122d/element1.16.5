// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import java.io.File;

public class SendSticker extends AbstractMultipartRequest<SendSticker>
{
    public SendSticker(final Object chatId, final String sticker) {
        super(chatId, sticker);
    }
    
    public SendSticker(final Object chatId, final File sticker) {
        super(chatId, sticker);
    }
    
    public SendSticker(final Object chatId, final byte[] sticker) {
        super(chatId, sticker);
    }
    
    public SendSticker emoji(final String emoji) {
        this.add("emoji", emoji);
        return this;
    }
    
    public SendSticker thumbnail(final byte[] thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    public SendSticker thumbnail(final File thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    @Override
    protected String getFileParamName() {
        return "sticker";
    }
    
    public String getDefaultFileName() {
        return "file.jpg";
    }
    
    public String getDefaultContentType() {
        return "image/jpeg";
    }
}
