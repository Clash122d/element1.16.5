// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AppPost implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("name")
    private String name;
    @SerializedName("photo_130")
    private URI photo130;
    @SerializedName("photo_604")
    private URI photo604;
    
    public Integer getId() {
        return this.id;
    }
    
    public AppPost setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public AppPost setName(final String name) {
        this.name = name;
        return this;
    }
    
    public URI getPhoto130() {
        return this.photo130;
    }
    
    public AppPost setPhoto130(final URI photo130) {
        this.photo130 = photo130;
        return this;
    }
    
    public URI getPhoto604() {
        return this.photo604;
    }
    
    public AppPost setPhoto604(final URI photo604) {
        this.photo604 = photo604;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photo604, this.photo130, this.name, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AppPost appPost = (AppPost)o;
        return Objects.equals(this.photo604, appPost.photo604) && Objects.equals(this.name, appPost.name) && Objects.equals(this.photo130, appPost.photo130) && Objects.equals(this.id, appPost.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AppPost{");
        sb.append("photo604=").append(this.photo604);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", photo130=").append(this.photo130);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
