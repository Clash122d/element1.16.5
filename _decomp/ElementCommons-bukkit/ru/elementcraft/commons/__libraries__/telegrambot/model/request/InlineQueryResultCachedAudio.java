// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultCachedAudio extends InlineQueryResult<InlineQueryResultCachedAudio> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String audio_file_id;
    private String caption;
    private String parse_mode;
    
    public InlineQueryResultCachedAudio(final String id, final String fileId) {
        super("audio", id);
        this.audio_file_id = fileId;
    }
    
    public InlineQueryResultCachedAudio caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultCachedAudio parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
