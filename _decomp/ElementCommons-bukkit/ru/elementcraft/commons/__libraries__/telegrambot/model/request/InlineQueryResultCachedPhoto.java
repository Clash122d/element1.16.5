// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultCachedPhoto extends InlineQueryResult<InlineQueryResultCachedPhoto> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String photo_file_id;
    private String title;
    private String description;
    private String caption;
    private String parse_mode;
    
    public InlineQueryResultCachedPhoto(final String id, final String fileId) {
        super("photo", id);
        this.photo_file_id = fileId;
    }
    
    public InlineQueryResultCachedPhoto title(final String title) {
        this.title = title;
        return this;
    }
    
    public InlineQueryResultCachedPhoto description(final String description) {
        this.description = description;
        return this;
    }
    
    public InlineQueryResultCachedPhoto caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultCachedPhoto parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
