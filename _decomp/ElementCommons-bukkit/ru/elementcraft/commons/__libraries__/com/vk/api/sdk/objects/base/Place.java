// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Place implements Validable
{
    @SerializedName("address")
    private String address;
    @SerializedName("checkins")
    private Integer checkins;
    @SerializedName("country")
    private String country;
    @SerializedName("created")
    private Integer created;
    @SerializedName("icon")
    private URI icon;
    @SerializedName("id")
    private Integer id;
    @SerializedName("latitude")
    private Number latitude;
    @SerializedName("longitude")
    private Number longitude;
    @SerializedName("title")
    private String title;
    @SerializedName("type")
    private String type;
    
    public String getAddress() {
        return this.address;
    }
    
    public Place setAddress(final String address) {
        this.address = address;
        return this;
    }
    
    public Integer getCheckins() {
        return this.checkins;
    }
    
    public Place setCheckins(final Integer checkins) {
        this.checkins = checkins;
        return this;
    }
    
    public String getCountry() {
        return this.country;
    }
    
    public Place setCountry(final String country) {
        this.country = country;
        return this;
    }
    
    public Integer getCreated() {
        return this.created;
    }
    
    public Place setCreated(final Integer created) {
        this.created = created;
        return this;
    }
    
    public URI getIcon() {
        return this.icon;
    }
    
    public Place setIcon(final URI icon) {
        this.icon = icon;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Place setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Number getLatitude() {
        return this.latitude;
    }
    
    public Place setLatitude(final Number latitude) {
        this.latitude = latitude;
        return this;
    }
    
    public Number getLongitude() {
        return this.longitude;
    }
    
    public Place setLongitude(final Number longitude) {
        this.longitude = longitude;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Place setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public Place setType(final String type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.country, this.address, this.created, this.latitude, this.icon, this.id, this.title, this.type, this.checkins, this.longitude);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Place place = (Place)o;
        return Objects.equals(this.country, place.country) && Objects.equals(this.address, place.address) && Objects.equals(this.created, place.created) && Objects.equals(this.latitude, place.latitude) && Objects.equals(this.icon, place.icon) && Objects.equals(this.id, place.id) && Objects.equals(this.title, place.title) && Objects.equals(this.type, place.type) && Objects.equals(this.checkins, place.checkins) && Objects.equals(this.longitude, place.longitude);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Place{");
        sb.append("country='").append(this.country).append("'");
        sb.append(", address='").append(this.address).append("'");
        sb.append(", created=").append(this.created);
        sb.append(", latitude=").append(this.latitude);
        sb.append(", icon=").append(this.icon);
        sb.append(", id=").append(this.id);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", checkins=").append(this.checkins);
        sb.append(", longitude=").append(this.longitude);
        sb.append('}');
        return sb.toString();
    }
}
