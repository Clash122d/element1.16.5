// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultGif extends InlineQueryResult<InlineQueryResultGif> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String gif_url;
    private String thumbnail_url;
    private String thumbnail_mime_type;
    private Integer gif_width;
    private Integer gif_height;
    private Integer gif_duration;
    private String title;
    private String caption;
    private String parse_mode;
    
    public InlineQueryResultGif(final String id, final String gifUrl, final String thumbnailUrl) {
        super("gif", id);
        this.gif_url = gifUrl;
        this.thumbnail_url = thumbnailUrl;
    }
    
    public InlineQueryResultGif gifWidth(final Integer gifWidth) {
        this.gif_width = gifWidth;
        return this;
    }
    
    public InlineQueryResultGif gifHeight(final Integer gifHeight) {
        this.gif_height = gifHeight;
        return this;
    }
    
    public InlineQueryResultGif gifDuration(final Integer gifDuration) {
        this.gif_duration = gifDuration;
        return this;
    }
    
    @Deprecated
    public InlineQueryResultGif thumbMimeType(final String thumbMimeType) {
        return this.thumbnailMimeType(thumbMimeType);
    }
    
    public InlineQueryResultGif thumbnailMimeType(final String thumbnailMimeType) {
        this.thumbnail_mime_type = thumbnailMimeType;
        return this;
    }
    
    public InlineQueryResultGif title(final String title) {
        this.title = title;
        return this;
    }
    
    public InlineQueryResultGif caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultGif parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
