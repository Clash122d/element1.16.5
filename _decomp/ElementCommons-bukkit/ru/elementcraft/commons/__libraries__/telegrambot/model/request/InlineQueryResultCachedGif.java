// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultCachedGif extends InlineQueryResult<InlineQueryResultCachedGif> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String gif_file_id;
    private String title;
    private String caption;
    private String parse_mode;
    
    public InlineQueryResultCachedGif(final String id, final String fileId) {
        super("gif", id);
        this.gif_file_id = fileId;
    }
    
    public InlineQueryResultCachedGif title(final String title) {
        this.title = title;
        return this;
    }
    
    public InlineQueryResultCachedGif caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultCachedGif parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
