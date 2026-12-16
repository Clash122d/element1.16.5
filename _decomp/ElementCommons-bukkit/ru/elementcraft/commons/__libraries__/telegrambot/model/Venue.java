// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class Venue implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Location location;
    private String title;
    private String address;
    private String foursquare_id;
    private String foursquare_type;
    private String google_place_id;
    private String google_place_type;
    
    public Location location() {
        return this.location;
    }
    
    public String title() {
        return this.title;
    }
    
    public String address() {
        return this.address;
    }
    
    public String foursquareId() {
        return this.foursquare_id;
    }
    
    public String foursquareType() {
        return this.foursquare_type;
    }
    
    public String googlePlaceId() {
        return this.google_place_id;
    }
    
    public String googlePlaceType() {
        return this.google_place_type;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Venue venue = (Venue)o;
        return Objects.equals(this.location, venue.location) && Objects.equals(this.title, venue.title) && Objects.equals(this.address, venue.address) && Objects.equals(this.foursquare_id, venue.foursquare_id) && Objects.equals(this.foursquare_type, venue.foursquare_type) && Objects.equals(this.google_place_id, venue.google_place_id) && Objects.equals(this.google_place_type, venue.google_place_type);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.location, this.title, this.address, this.foursquare_id, this.foursquare_type, this.google_place_id, this.google_place_type);
    }
    
    @Override
    public String toString() {
        return "Venue{location=" + this.location + ", title='" + this.title + '\'' + ", address='" + this.address + '\'' + ", foursquare_id='" + this.foursquare_id + '\'' + ", foursquare_type='" + this.foursquare_type + '\'' + ", google_place_id='" + this.google_place_id + '\'' + ", google_place_type='" + this.google_place_type + '\'' + '}';
    }
}
