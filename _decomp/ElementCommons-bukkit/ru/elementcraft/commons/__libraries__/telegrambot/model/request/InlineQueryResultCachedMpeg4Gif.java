// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultCachedMpeg4Gif extends InlineQueryResult<InlineQueryResultCachedMpeg4Gif> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String mpeg4_file_id;
    private String title;
    private String caption;
    private String parse_mode;
    
    public InlineQueryResultCachedMpeg4Gif(final String id, final String fileId) {
        super("mpeg4_gif", id);
        this.mpeg4_file_id = fileId;
    }
    
    public InlineQueryResultCachedMpeg4Gif title(final String title) {
        this.title = title;
        return this;
    }
    
    public InlineQueryResultCachedMpeg4Gif caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultCachedMpeg4Gif parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
