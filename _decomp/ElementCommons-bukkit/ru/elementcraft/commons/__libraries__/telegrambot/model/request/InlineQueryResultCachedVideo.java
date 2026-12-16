// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultCachedVideo extends InlineQueryResult<InlineQueryResultCachedVideo> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String video_file_id;
    private String title;
    private String description;
    private String caption;
    private String parse_mode;
    
    public InlineQueryResultCachedVideo(final String id, final String fileId, final String title) {
        super("video", id);
        this.video_file_id = fileId;
        this.title = title;
    }
    
    public InlineQueryResultCachedVideo description(final String description) {
        this.description = description;
        return this;
    }
    
    public InlineQueryResultCachedVideo caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultCachedVideo parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
