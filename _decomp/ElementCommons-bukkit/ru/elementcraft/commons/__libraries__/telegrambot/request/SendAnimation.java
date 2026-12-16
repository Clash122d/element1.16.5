// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import java.io.File;

public class SendAnimation extends AbstractMultipartRequest<SendAnimation>
{
    public SendAnimation(final Object chatId, final String animation) {
        super(chatId, animation);
    }
    
    public SendAnimation(final Object chatId, final File animation) {
        super(chatId, animation);
    }
    
    public SendAnimation(final Object chatId, final byte[] animation) {
        super(chatId, animation);
    }
    
    public SendAnimation duration(final int duration) {
        return ((BaseRequest<SendAnimation, R>)this).add("duration", duration);
    }
    
    public SendAnimation width(final int width) {
        return ((BaseRequest<SendAnimation, R>)this).add("width", width);
    }
    
    public SendAnimation height(final int height) {
        return ((BaseRequest<SendAnimation, R>)this).add("height", height);
    }
    
    @Deprecated
    public SendAnimation thumb(final byte[] thumb) {
        return this.thumbnail(thumb);
    }
    
    @Deprecated
    public SendAnimation thumb(final File thumb) {
        return this.thumbnail(thumb);
    }
    
    public SendAnimation thumbnail(final byte[] thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    public SendAnimation thumbnail(final File thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    public SendAnimation caption(final String caption) {
        return ((BaseRequest<SendAnimation, R>)this).add("caption", caption);
    }
    
    public SendAnimation parseMode(final ParseMode parseMode) {
        return ((BaseRequest<SendAnimation, R>)this).add("parse_mode", parseMode.name());
    }
    
    public SendAnimation captionEntities(final MessageEntity... entities) {
        return ((BaseRequest<SendAnimation, R>)this).add("caption_entities", entities);
    }
    
    public SendAnimation hasSpoiler(final boolean has_spoiler) {
        return ((BaseRequest<SendAnimation, R>)this).add("has_spoiler", has_spoiler);
    }
    
    public SendAnimation showCaptionAboveMedia(final Boolean showCaptionAboveMedia) {
        return ((BaseRequest<SendAnimation, R>)this).add("show_caption_above_media", showCaptionAboveMedia);
    }
    
    @Override
    protected String getFileParamName() {
        return "animation";
    }
    
    public String getDefaultFileName() {
        return "file.gif";
    }
    
    public String getDefaultContentType() {
        return "image/gif";
    }
}
