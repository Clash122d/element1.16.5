// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PostOwner implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("name")
    private String name;
    @SerializedName("photo")
    private String photo;
    @SerializedName("url")
    private String url;
    
    public Integer getId() {
        return this.id;
    }
    
    public PostOwner setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public PostOwner setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getPhoto() {
        return this.photo;
    }
    
    public PostOwner setPhoto(final String photo) {
        this.photo = photo;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public PostOwner setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.photo, this.id, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PostOwner postOwner = (PostOwner)o;
        return Objects.equals(this.name, postOwner.name) && Objects.equals(this.photo, postOwner.photo) && Objects.equals(this.id, postOwner.id) && Objects.equals(this.url, postOwner.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PostOwner{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", photo='").append(this.photo).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", url='").append(this.url).append("'");
        sb.append('}');
        return sb.toString();
    }
}
