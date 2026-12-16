// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import java.io.File;

public class SendAudio extends AbstractMultipartRequest<SendAudio>
{
    public SendAudio(final Object chatId, final String audio) {
        super(chatId, audio);
    }
    
    public SendAudio(final Object chatId, final File audio) {
        super(chatId, audio);
    }
    
    public SendAudio(final Object chatId, final byte[] audio) {
        super(chatId, audio);
    }
    
    public SendAudio caption(final String caption) {
        return ((BaseRequest<SendAudio, R>)this).add("caption", caption);
    }
    
    public SendAudio parseMode(final ParseMode parseMode) {
        return ((BaseRequest<SendAudio, R>)this).add("parse_mode", parseMode.name());
    }
    
    public SendAudio captionEntities(final MessageEntity... entities) {
        return ((BaseRequest<SendAudio, R>)this).add("caption_entities", entities);
    }
    
    public SendAudio duration(final int duration) {
        return ((BaseRequest<SendAudio, R>)this).add("duration", duration);
    }
    
    public SendAudio performer(final String performer) {
        return ((BaseRequest<SendAudio, R>)this).add("performer", performer);
    }
    
    public SendAudio title(final String title) {
        return ((BaseRequest<SendAudio, R>)this).add("title", title);
    }
    
    @Deprecated
    public SendAudio thumb(final byte[] thumb) {
        return this.thumbnail(thumb);
    }
    
    @Deprecated
    public SendAudio thumb(final File thumb) {
        return this.thumbnail(thumb);
    }
    
    public SendAudio thumbnail(final byte[] thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    public SendAudio thumbnail(final File thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    @Override
    protected String getFileParamName() {
        return "audio";
    }
    
    public String getDefaultFileName() {
        return "file.mp3";
    }
    
    public String getDefaultContentType() {
        return "audio/mpeg";
    }
}
