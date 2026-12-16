// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PostCopyright implements Validable
{
    @SerializedName("id")
    private Long id;
    @SerializedName("link")
    @Required
    private URI link;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("type")
    @Required
    private String type;
    
    public Long getId() {
        return this.id;
    }
    
    public PostCopyright setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public URI getLink() {
        return this.link;
    }
    
    public PostCopyright setLink(final URI link) {
        this.link = link;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public PostCopyright setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public PostCopyright setType(final String type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.link, this.name, this.id, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PostCopyright postCopyright = (PostCopyright)o;
        return Objects.equals(this.link, postCopyright.link) && Objects.equals(this.name, postCopyright.name) && Objects.equals(this.id, postCopyright.id) && Objects.equals(this.type, postCopyright.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PostCopyright{");
        sb.append("link=").append(this.link);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
