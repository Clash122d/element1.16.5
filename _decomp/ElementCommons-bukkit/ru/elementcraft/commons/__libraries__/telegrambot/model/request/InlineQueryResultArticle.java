// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultArticle extends InlineQueryResult<InlineQueryResultArticle> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String title;
    private String url;
    private Boolean hide_url;
    private String description;
    private String thumbnail_url;
    private Integer thumbnail_width;
    private Integer thumbnail_height;
    
    public InlineQueryResultArticle(final String id, final String title, final String messageText) {
        this(id, title, new InputTextMessageContent(messageText));
    }
    
    public InlineQueryResultArticle(final String id, final String title, final InputMessageContent inputMessageContent) {
        super("article", id);
        this.title = title;
        this.inputMessageContent(inputMessageContent);
    }
    
    public InlineQueryResultArticle url(final String url) {
        this.url = url;
        return this;
    }
    
    public InlineQueryResultArticle hideUrl(final Boolean hideUrl) {
        this.hide_url = hideUrl;
        return this;
    }
    
    public InlineQueryResultArticle description(final String description) {
        this.description = description;
        return this;
    }
    
    @Deprecated
    public InlineQueryResultArticle thumbUrl(final String thumbUrl) {
        return this.thumbnailUrl(thumbUrl);
    }
    
    @Deprecated
    public InlineQueryResultArticle thumbWidth(final Integer thumbWidth) {
        return this.thumbnailWidth(thumbWidth);
    }
    
    @Deprecated
    public InlineQueryResultArticle thumbHeight(final Integer thumbHeight) {
        return this.thumbnailHeight(thumbHeight);
    }
    
    public InlineQueryResultArticle thumbnailUrl(final String thumbnailUrl) {
        this.thumbnail_url = thumbnailUrl;
        return this;
    }
    
    public InlineQueryResultArticle thumbnailWidth(final Integer thumbnailWidth) {
        this.thumbnail_width = thumbnailWidth;
        return this;
    }
    
    public InlineQueryResultArticle thumbnailHeight(final Integer thumbnailHeight) {
        this.thumbnail_height = thumbnailHeight;
        return this;
    }
}
