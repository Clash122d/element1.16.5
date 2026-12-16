// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Graffiti implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("height")
    private Integer height;
    @SerializedName("id")
    private Integer id;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("photo_200")
    private URI photo200;
    @SerializedName("photo_586")
    private URI photo586;
    @SerializedName("url")
    private URI url;
    @SerializedName("width")
    private Integer width;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public Graffiti setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public Integer getHeight() {
        return this.height;
    }
    
    public Graffiti setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Graffiti setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Graffiti setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public URI getPhoto200() {
        return this.photo200;
    }
    
    public Graffiti setPhoto200(final URI photo200) {
        this.photo200 = photo200;
        return this;
    }
    
    public URI getPhoto586() {
        return this.photo586;
    }
    
    public Graffiti setPhoto586(final URI photo586) {
        this.photo586 = photo586;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public Graffiti setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public Graffiti setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.accessKey, this.width, this.photo586, this.id, this.photo200, this.ownerId, this.url, this.height);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Graffiti graffiti = (Graffiti)o;
        return Objects.equals(this.ownerId, graffiti.ownerId) && Objects.equals(this.accessKey, graffiti.accessKey) && Objects.equals(this.width, graffiti.width) && Objects.equals(this.id, graffiti.id) && Objects.equals(this.photo200, graffiti.photo200) && Objects.equals(this.photo586, graffiti.photo586) && Objects.equals(this.url, graffiti.url) && Objects.equals(this.height, graffiti.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Graffiti{");
        sb.append("ownerId=").append(this.ownerId);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", width=").append(this.width);
        sb.append(", id=").append(this.id);
        sb.append(", photo200=").append(this.photo200);
        sb.append(", photo586=").append(this.photo586);
        sb.append(", url=").append(this.url);
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
