// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultAudio extends InlineQueryResult<InlineQueryResultAudio> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String audio_url;
    private String title;
    private String caption;
    private String parse_mode;
    private String performer;
    private Integer audio_duration;
    
    public InlineQueryResultAudio(final String id, final String audioUrl, final String title) {
        super("audio", id);
        this.audio_url = audioUrl;
        this.title = title;
    }
    
    public InlineQueryResultAudio caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultAudio parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
    
    public InlineQueryResultAudio performer(final String performer) {
        this.performer = performer;
        return this;
    }
    
    public InlineQueryResultAudio audioDuration(final Integer audioDuration) {
        this.audio_duration = audioDuration;
        return this;
    }
}
