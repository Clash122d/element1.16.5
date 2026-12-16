// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CommentsItemBase implements Validable
{
    @SerializedName("date")
    private Integer date;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("source_id")
    private Long sourceId;
    @SerializedName("type")
    @Required
    private NewsfeedItemType type;
    
    public Integer getDate() {
        return this.date;
    }
    
    public CommentsItemBase setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public CommentsItemBase setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public Long getSourceId() {
        return this.sourceId;
    }
    
    public CommentsItemBase setSourceId(final Long sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    
    public NewsfeedItemType getType() {
        return this.type;
    }
    
    public CommentsItemBase setType(final NewsfeedItemType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.sourceId, this.postId, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentsItemBase commentsItemBase = (CommentsItemBase)o;
        return Objects.equals(this.date, commentsItemBase.date) && Objects.equals(this.postId, commentsItemBase.postId) && Objects.equals(this.sourceId, commentsItemBase.sourceId) && Objects.equals(this.type, commentsItemBase.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CommentsItemBase{");
        sb.append("date=").append(this.date);
        sb.append(", postId=").append(this.postId);
        sb.append(", sourceId=").append(this.sourceId);
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
