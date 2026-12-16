// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultVenue extends InlineQueryResult<InlineQueryResultVenue> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private float latitude;
    private float longitude;
    private String title;
    private String address;
    private String foursquare_id;
    private String foursquare_type;
    private String google_place_id;
    private String google_place_type;
    private String thumbnail_url;
    private Integer thumbnail_width;
    private Integer thumbnail_height;
    
    public InlineQueryResultVenue(final String id, final float latitude, final float longitude, final String title, final String address) {
        super("venue", id);
        this.latitude = latitude;
        this.longitude = longitude;
        this.title = title;
        this.address = address;
    }
    
    public InlineQueryResultVenue foursquareId(final String foursquareId) {
        this.foursquare_id = foursquareId;
        return this;
    }
    
    public InlineQueryResultVenue foursquareType(final String foursquareType) {
        this.foursquare_type = foursquareType;
        return this;
    }
    
    public InlineQueryResultVenue googlePlaceId(final String googlePlaceId) {
        this.google_place_id = googlePlaceId;
        return this;
    }
    
    public InlineQueryResultVenue googlePlaceType(final String googlePlaceType) {
        this.google_place_type = googlePlaceType;
        return this;
    }
    
    @Deprecated
    public InlineQueryResultVenue thumbUrl(final String thumbUrl) {
        return this.thumbnailUrl(thumbUrl);
    }
    
    @Deprecated
    public InlineQueryResultVenue thumbWidth(final Integer thumbWidth) {
        return this.thumbnailWidth(thumbWidth);
    }
    
    @Deprecated
    public InlineQueryResultVenue thumbHeight(final Integer thumbHeight) {
        return this.thumbnailHeight(thumbHeight);
    }
    
    public InlineQueryResultVenue thumbnailUrl(final String thumbnailUrl) {
        this.thumbnail_url = thumbnailUrl;
        return this;
    }
    
    public InlineQueryResultVenue thumbnailWidth(final Integer thumbnailWidth) {
        this.thumbnail_width = thumbnailWidth;
        return this;
    }
    
    public InlineQueryResultVenue thumbnailHeight(final Integer thumbnailHeight) {
        this.thumbnail_height = thumbnailHeight;
        return this;
    }
}
