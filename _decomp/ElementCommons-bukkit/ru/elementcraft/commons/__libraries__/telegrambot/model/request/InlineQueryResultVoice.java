// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultVoice extends InlineQueryResult<InlineQueryResultVoice> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String voice_url;
    private String title;
    private String caption;
    private String parse_mode;
    private Integer voice_duration;
    
    public InlineQueryResultVoice(final String id, final String voiceUrl, final String title) {
        super("voice", id);
        this.voice_url = voiceUrl;
        this.title = title;
    }
    
    public InlineQueryResultVoice caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultVoice voiceDuration(final Integer voiceDuration) {
        this.voice_duration = voiceDuration;
        return this;
    }
    
    public InlineQueryResultVoice parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
