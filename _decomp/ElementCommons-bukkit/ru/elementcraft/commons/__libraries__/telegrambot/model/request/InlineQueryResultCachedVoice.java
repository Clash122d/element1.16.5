// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultCachedVoice extends InlineQueryResult<InlineQueryResultCachedVoice> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String voice_file_id;
    private String title;
    private String caption;
    private String parse_mode;
    
    public InlineQueryResultCachedVoice(final String id, final String fileId, final String title) {
        super("voice", id);
        this.voice_file_id = fileId;
        this.title = title;
    }
    
    public InlineQueryResultCachedVoice caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultCachedVoice parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
