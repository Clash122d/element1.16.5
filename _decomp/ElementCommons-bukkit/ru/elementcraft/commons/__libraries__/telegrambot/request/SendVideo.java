// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import java.io.File;

public class SendVideo extends AbstractMultipartRequest<SendVideo>
{
    public SendVideo(final Object chatId, final String video) {
        super(chatId, video);
    }
    
    public SendVideo(final Object chatId, final File video) {
        super(chatId, video);
    }
    
    public SendVideo(final Object chatId, final byte[] video) {
        super(chatId, video);
    }
    
    public SendVideo duration(final int duration) {
        return ((BaseRequest<SendVideo, R>)this).add("duration", duration);
    }
    
    public SendVideo width(final int width) {
        return ((BaseRequest<SendVideo, R>)this).add("width", width);
    }
    
    public SendVideo height(final int height) {
        return ((BaseRequest<SendVideo, R>)this).add("height", height);
    }
    
    @Deprecated
    public SendVideo thumb(final byte[] thumb) {
        return this.thumbnail(thumb);
    }
    
    @Deprecated
    public SendVideo thumb(final File thumb) {
        return this.thumbnail(thumb);
    }
    
    public SendVideo thumbnail(final byte[] thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    public SendVideo thumbnail(final File thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    public SendVideo caption(final String caption) {
        return ((BaseRequest<SendVideo, R>)this).add("caption", caption);
    }
    
    public SendVideo parseMode(final ParseMode parseMode) {
        return ((BaseRequest<SendVideo, R>)this).add("parse_mode", parseMode.name());
    }
    
    public SendVideo captionEntities(final MessageEntity... entities) {
        return ((BaseRequest<SendVideo, R>)this).add("caption_entities", entities);
    }
    
    public SendVideo supportsStreaming(final boolean supportsStreaming) {
        return ((BaseRequest<SendVideo, R>)this).add("supports_streaming", supportsStreaming);
    }
    
    public SendVideo hasSpoiler(final boolean has_spoiler) {
        return ((BaseRequest<SendVideo, R>)this).add("has_spoiler", has_spoiler);
    }
    
    public SendVideo showCaptionAboveMedia(final Boolean showCaptionAboveMedia) {
        return ((BaseRequest<SendVideo, R>)this).add("show_caption_above_media", showCaptionAboveMedia);
    }
    
    @Override
    protected String getFileParamName() {
        return "video";
    }
    
    public String getDefaultFileName() {
        return "file.mp4";
    }
    
    public String getDefaultContentType() {
        return "video/mp4";
    }
}
