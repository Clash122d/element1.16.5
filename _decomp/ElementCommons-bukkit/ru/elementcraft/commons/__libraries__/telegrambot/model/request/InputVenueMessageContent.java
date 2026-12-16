// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InputVenueMessageContent extends InputMessageContent implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Float latitude;
    private Float longitude;
    private String title;
    private String address;
    private String foursquare_id;
    private String foursquare_type;
    private String google_place_id;
    private String google_place_type;
    
    public InputVenueMessageContent(final Float latitude, final Float longitude, final String title, final String address) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.title = title;
        this.address = address;
    }
    
    public InputVenueMessageContent foursquareId(final String foursquareId) {
        this.foursquare_id = foursquareId;
        return this;
    }
    
    public InputVenueMessageContent foursquareType(final String foursquareType) {
        this.foursquare_type = foursquareType;
        return this;
    }
    
    public InputVenueMessageContent googlePlaceId(final String googlePlaceId) {
        this.google_place_id = googlePlaceId;
        return this;
    }
    
    public InputVenueMessageContent googlePlaceType(final String googlePlaceType) {
        this.google_place_type = googlePlaceType;
        return this;
    }
}
