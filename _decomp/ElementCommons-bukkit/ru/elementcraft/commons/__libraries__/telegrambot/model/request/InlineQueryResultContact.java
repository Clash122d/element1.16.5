// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultContact extends InlineQueryResult<InlineQueryResultContact> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String phone_number;
    private String first_name;
    private String last_name;
    private String vcard;
    private String thumbnail_url;
    private Integer thumbnail_width;
    private Integer thumbnail_height;
    
    public InlineQueryResultContact(final String id, final String phoneNumber, final String firstName) {
        super("contact", id);
        this.phone_number = phoneNumber;
        this.first_name = firstName;
    }
    
    public InlineQueryResultContact lastName(final String lastName) {
        this.last_name = lastName;
        return this;
    }
    
    public InlineQueryResultContact vcard(final String vcard) {
        this.vcard = vcard;
        return this;
    }
    
    @Deprecated
    public InlineQueryResultContact thumbUrl(final String thumbUrl) {
        return this.thumbnailUrl(thumbUrl);
    }
    
    @Deprecated
    public InlineQueryResultContact thumbWidth(final Integer thumbWidth) {
        return this.thumbnailWidth(thumbWidth);
    }
    
    @Deprecated
    public InlineQueryResultContact thumbHeight(final Integer thumbHeight) {
        return this.thumbnailHeight(thumbHeight);
    }
    
    public InlineQueryResultContact thumbnailUrl(final String thumbnailUrl) {
        this.thumbnail_url = thumbnailUrl;
        return this;
    }
    
    public InlineQueryResultContact thumbnailWidth(final Integer thumbnailWidth) {
        this.thumbnail_width = thumbnailWidth;
        return this;
    }
    
    public InlineQueryResultContact thumbnailHeight(final Integer thumbnailHeight) {
        this.thumbnail_height = thumbnailHeight;
        return this;
    }
}
