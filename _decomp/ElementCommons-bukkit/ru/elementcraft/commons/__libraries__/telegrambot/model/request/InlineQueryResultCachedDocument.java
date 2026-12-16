// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultCachedDocument extends InlineQueryResult<InlineQueryResultCachedDocument> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String document_file_id;
    private String title;
    private String description;
    private String caption;
    private String parse_mode;
    
    public InlineQueryResultCachedDocument(final String id, final String fileId, final String title) {
        super("document", id);
        this.document_file_id = fileId;
        this.title = title;
    }
    
    public InlineQueryResultCachedDocument description(final String description) {
        this.description = description;
        return this;
    }
    
    public InlineQueryResultCachedDocument caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultCachedDocument parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
}
