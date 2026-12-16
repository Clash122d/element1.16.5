// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import java.io.File;

public class SendPhoto extends AbstractMultipartRequest<SendPhoto>
{
    public SendPhoto(final Object chatId, final String photo) {
        super(chatId, photo);
    }
    
    public SendPhoto(final Object chatId, final File photo) {
        super(chatId, photo);
    }
    
    public SendPhoto(final Object chatId, final byte[] photo) {
        super(chatId, photo);
    }
    
    public SendPhoto caption(final String caption) {
        return ((BaseRequest<SendPhoto, R>)this).add("caption", caption);
    }
    
    public SendPhoto parseMode(final ParseMode parseMode) {
        return ((BaseRequest<SendPhoto, R>)this).add("parse_mode", parseMode.name());
    }
    
    public SendPhoto captionEntities(final MessageEntity... entities) {
        return ((BaseRequest<SendPhoto, R>)this).add("caption_entities", entities);
    }
    
    public SendPhoto hasSpoiler(final boolean has_spoiler) {
        return ((BaseRequest<SendPhoto, R>)this).add("has_spoiler", has_spoiler);
    }
    
    public SendPhoto showCaptionAboveMedia(final Boolean showCaptionAboveMedia) {
        return ((BaseRequest<SendPhoto, R>)this).add("show_caption_above_media", showCaptionAboveMedia);
    }
    
    @Override
    protected String getFileParamName() {
        return "photo";
    }
    
    public String getDefaultFileName() {
        return "file.jpg";
    }
    
    public String getDefaultContentType() {
        return "image/jpeg";
    }
}
