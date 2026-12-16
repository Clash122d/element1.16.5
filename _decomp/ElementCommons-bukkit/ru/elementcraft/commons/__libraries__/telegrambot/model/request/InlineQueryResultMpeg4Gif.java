// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultMpeg4Gif extends InlineQueryResult<InlineQueryResultMpeg4Gif> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String mpeg4_url;
    private String thumbnail_url;
    private String thumbnail_mime_type;
    private Integer mpeg4_width;
    private Integer mpeg4_height;
    private Integer mpeg4_duration;
    private String title;
    private String caption;
    private String parse_mode;
    
    public InlineQueryResultMpeg4Gif(final String id, final String mpeg4Url, final String thumbnailUrl) {
        super("mpeg4_gif", id);
        this.mpeg4_url = mpeg4Url;
        this.thumbnail_url = thumbnailUrl;
    }
    
    public InlineQueryResultMpeg4Gif mpeg4Width(final Integer mpeg4Width) {
        this.mpeg4_width = mpeg4Width;
        return this;
    }
    
    public InlineQueryResultMpeg4Gif mpeg4Height(final Integer mpeg4Height) {
        this.mpeg4_height = mpeg4Height;
        return this;
    }
    
    public InlineQueryResultMpeg4Gif mpeg4Duration(final Integer mpeg4Duration) {
        this.mpeg4_duration = mpeg4Duration;
        return this;
    }
    
    @Deprecated
    public InlineQueryResultMpeg4Gif thumbMimeType(final String thumbMimeType) {
        return this.thumbnailMimeType(thumbMimeType);
    }
    
    public InlineQueryResultMpeg4Gif thumbnailMimeType(final String thumbnailMimeType) {
        this.thumbnail_mime_type = thumbnailMimeType;
        return this;
    }
    
    public InlineQueryResultMpeg4Gif title(final String title) {
        this.title = title;
        return this;
    }
    
    public InlineQueryResultMpeg4Gif caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultMpeg4Gif parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
