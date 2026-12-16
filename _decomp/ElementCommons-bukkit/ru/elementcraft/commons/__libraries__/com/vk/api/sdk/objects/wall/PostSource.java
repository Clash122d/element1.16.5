// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Link;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PostSource implements Validable
{
    @SerializedName("data")
    private String data;
    @SerializedName("link")
    private Link link;
    @SerializedName("platform")
    private String platform;
    @SerializedName("type")
    private PostSourceType type;
    @SerializedName("url")
    private URI url;
    
    public String getData() {
        return this.data;
    }
    
    public PostSource setData(final String data) {
        this.data = data;
        return this;
    }
    
    public Link getLink() {
        return this.link;
    }
    
    public PostSource setLink(final Link link) {
        this.link = link;
        return this;
    }
    
    public String getPlatform() {
        return this.platform;
    }
    
    public PostSource setPlatform(final String platform) {
        this.platform = platform;
        return this;
    }
    
    public PostSourceType getType() {
        return this.type;
    }
    
    public PostSource setType(final PostSourceType type) {
        this.type = type;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public PostSource setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.data, this.link, this.type, this.platform, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PostSource postSource = (PostSource)o;
        return Objects.equals(this.data, postSource.data) && Objects.equals(this.link, postSource.link) && Objects.equals(this.type, postSource.type) && Objects.equals(this.platform, postSource.platform) && Objects.equals(this.url, postSource.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PostSource{");
        sb.append("data='").append(this.data).append("'");
        sb.append(", link=").append(this.link);
        sb.append(", type=").append(this.type);
        sb.append(", platform='").append(this.platform).append("'");
        sb.append(", url=").append(this.url);
        sb.append('}');
        return sb.toString();
    }
}
