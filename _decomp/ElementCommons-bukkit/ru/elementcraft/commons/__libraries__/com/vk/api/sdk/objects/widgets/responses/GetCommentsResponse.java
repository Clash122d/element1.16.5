// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets.WidgetComment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCommentsResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("posts")
    @Required
    private List<WidgetComment> posts;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetCommentsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<WidgetComment> getPosts() {
        return this.posts;
    }
    
    public GetCommentsResponse setPosts(final List<WidgetComment> posts) {
        this.posts = posts;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.posts);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCommentsResponse getCommentsResponse = (GetCommentsResponse)o;
        return Objects.equals(this.count, getCommentsResponse.count) && Objects.equals(this.posts, getCommentsResponse.posts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCommentsResponse{");
        sb.append("count=").append(this.count);
        sb.append(", posts=").append(this.posts);
        sb.append('}');
        return sb.toString();
    }
}
