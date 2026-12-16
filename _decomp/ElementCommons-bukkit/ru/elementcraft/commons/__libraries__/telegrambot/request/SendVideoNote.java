// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import java.io.File;

public class SendVideoNote extends AbstractMultipartRequest<SendVideoNote>
{
    public SendVideoNote(final Object chatId, final String videoNote) {
        super(chatId, videoNote);
    }
    
    public SendVideoNote(final Object chatId, final File videoNote) {
        super(chatId, videoNote);
    }
    
    public SendVideoNote(final Object chatId, final byte[] videoNote) {
        super(chatId, videoNote);
    }
    
    public SendVideoNote duration(final int duration) {
        return ((BaseRequest<SendVideoNote, R>)this).add("duration", duration);
    }
    
    public SendVideoNote length(final int length) {
        return ((BaseRequest<SendVideoNote, R>)this).add("length", length);
    }
    
    @Deprecated
    public SendVideoNote thumb(final byte[] thumb) {
        return this.thumbnail(thumb);
    }
    
    @Deprecated
    public SendVideoNote thumb(final File thumb) {
        return this.thumbnail(thumb);
    }
    
    public SendVideoNote thumbnail(final byte[] thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    public SendVideoNote thumbnail(final File thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    @Override
    protected String getFileParamName() {
        return "video_note";
    }
    
    public String getDefaultContentType() {
        return "video/mp4";
    }
    
    @Override
    protected String getDefaultFileName() {
        return "file.mp4";
    }
}
