// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultPhoto extends InlineQueryResult<InlineQueryResultPhoto> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String photo_url;
    private String thumbnail_url;
    private Integer photo_width;
    private Integer photo_height;
    private String title;
    private String description;
    private String caption;
    private String parse_mode;
    
    public InlineQueryResultPhoto(final String id, final String photoUrl, final String thumbnailUrl) {
        super("photo", id);
        this.photo_url = photoUrl;
        this.thumbnail_url = thumbnailUrl;
    }
    
    public InlineQueryResultPhoto photoWidth(final Integer photoWidth) {
        this.photo_width = photoWidth;
        return this;
    }
    
    public InlineQueryResultPhoto photoHeight(final Integer photoHeight) {
        this.photo_height = photoHeight;
        return this;
    }
    
    public InlineQueryResultPhoto title(final String title) {
        this.title = title;
        return this;
    }
    
    public InlineQueryResultPhoto description(final String description) {
        this.description = description;
        return this;
    }
    
    public InlineQueryResultPhoto caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultPhoto parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
