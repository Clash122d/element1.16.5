// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultDocument extends InlineQueryResult<InlineQueryResultDocument> implements Serializable
{
    private static final long serialVersionUID = 0L;
    public static final String MIME_APP_PDFL = "application/pdf";
    public static final String MIME_APP_ZIP = "application/zip";
    private String title;
    private String document_url;
    private String mime_type;
    private String caption;
    private String parse_mode;
    private String description;
    private String thumbnail_url;
    private Integer thumbnail_width;
    private Integer thumbnail_height;
    
    public InlineQueryResultDocument(final String id, final String documentUrl, final String title, final String mimeType) {
        super("document", id);
        this.document_url = documentUrl;
        this.title = title;
        this.mime_type = mimeType;
    }
    
    public InlineQueryResultDocument caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultDocument parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
    
    public InlineQueryResultDocument description(final String description) {
        this.description = description;
        return this;
    }
    
    @Deprecated
    public InlineQueryResultDocument thumbUrl(final String thumbUrl) {
        return this.thumbnailUrl(thumbUrl);
    }
    
    @Deprecated
    public InlineQueryResultDocument thumbWidth(final Integer thumbWidth) {
        return this.thumbnailWidth(thumbWidth);
    }
    
    @Deprecated
    public InlineQueryResultDocument thumbHeight(final Integer thumbHeight) {
        return this.thumbnailHeight(thumbHeight);
    }
    
    public InlineQueryResultDocument thumbnailUrl(final String thumbnailUrl) {
        this.thumbnail_url = thumbnailUrl;
        return this;
    }
    
    public InlineQueryResultDocument thumbnailWidth(final Integer thumbnailWidth) {
        this.thumbnail_width = thumbnailWidth;
        return this;
    }
    
    public InlineQueryResultDocument thumbnailHeight(final Integer thumbnailHeight) {
        this.thumbnail_height = thumbnailHeight;
        return this;
    }
}
